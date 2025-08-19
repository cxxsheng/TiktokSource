package X;

import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.retrofit2.mime.TypedString;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.12Kb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19779012Kb implements InterfaceC1430280nDL<HttpResponse> {
    public final Call<?> LIZ;

    @Override // X.InterfaceC1430280nDL
    public final void cancel() {
        this.LIZ.cancel();
    }

    @Override // X.InterfaceC1430280nDL
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final HttpResponse LIZ() throws Exception {
        Object typedString;
        byte[] bytes;
        String reason;
        String url;
        String strMimeType;
        try {
            SsResponse<?> ssResponseExecute = this.LIZ.execute();
            if (ssResponseExecute.body() != null) {
                typedString = ssResponseExecute.body();
            } else if (ssResponseExecute.errorBody() != null) {
                typedString = ssResponseExecute.errorBody();
            } else {
                typedString = new TypedString("empty");
            }
            String str = "";
            if (typedString instanceof TypedByteArray) {
                bytes = ((TypedByteArray) typedString).getBytes();
                Intrinsics.checkNotNull(bytes);
            } else if (!(typedString instanceof TypedInput)) {
                bytes = "".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                InputStream inputStreamIn = ((TypedInput) typedString).in();
                if (inputStreamIn == null || (bytes = C1259750imI.LIZ(inputStreamIn)) == null) {
                    bytes = "".getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                }
            }
            Response responseRaw = ssResponseExecute.raw();
            if (responseRaw == null || (reason = responseRaw.getReason()) == null) {
                reason = "";
            }
            Response responseRaw2 = ssResponseExecute.raw();
            if (responseRaw2 == null || (url = responseRaw2.getUrl()) == null) {
                url = "";
            }
            List<Header> listHeaders = ssResponseExecute.headers();
            ArrayList arrayList = new ArrayList();
            for (Header header : listHeaders) {
                arrayList.add(new NameValuePair(header.getName(), header.getValue()));
            }
            HttpResponse httpResponse = new HttpResponse();
            httpResponse.setUrl(url);
            httpResponse.setReason(reason);
            httpResponse.setStatusCode(ssResponseExecute.code());
            httpResponse.setHeaders(arrayList);
            httpResponse.setBody(bytes);
            if ((typedString instanceof TypedInput) && (strMimeType = ((TypedInput) typedString).mimeType()) != null) {
                str = strMimeType;
            }
            httpResponse.setMimeType(str);
            return httpResponse;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.n.ou.ope66", "exe", "java/lang/Exception", ProfileManager.VERSION);
            throw e;
        }
    }

    public C19779012Kb(Call<?> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.LIZ = call;
    }
}
