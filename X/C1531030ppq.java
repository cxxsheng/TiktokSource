package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.pollyfill.ForestNetAPI;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0ppq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531030ppq extends ForestNetAPI.HttpResponse {
    public final Response LJI;
    public final C1530850ppY LJII;

    @Override // com.bytedance.forest.pollyfill.ForestNetAPI.HttpResponse
    public final InputStream LIZ() {
        Integer intOrNull;
        InputStream inputStreamIn;
        TypedInput body;
        String str = this.LIZJ.get("content-length");
        if (str != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        if (intOrNull != null && intOrNull.intValue() == 0) {
            return new ByteArrayInputStream(new byte[0]);
        }
        try {
            Response response = this.LJI;
            if (response != null && (body = response.getBody()) != null) {
                inputStreamIn = body.in();
            } else {
                inputStreamIn = null;
            }
            if (inputStreamIn == null) {
                C1530670ppG.LIZ(this.LJII.LJI, 6, "TTNetDepender", "response in empty when providing input stream", true, null, null, 48);
            }
            return inputStreamIn;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.for2.pollyfill.DefaultForestNetAPI$DefaultResponse", "provideInputStream", "java/lang/Exception", ProfileManager.VERSION);
            C1530670ppG.LIZ(this.LJII.LJI, 6, "TTNetDepender", "error occurs when getting input stream from response", true, e, null, 32);
            return null;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1531030ppq(HttpResponseException httpResponseException, C1531040ppr c1531040ppr, C1530850ppY c1530850ppY) {
        int statusCode = httpResponseException.getStatusCode();
        String message = httpResponseException.getMessage();
        this(statusCode, message == null ? "" : message, new HashMap(), c1531040ppr, c1530850ppY);
    }

    public C1531030ppq(Response response, C1531040ppr c1531040ppr, C1530850ppY c1530850ppY) {
        int status = response.getStatus();
        List<Header> headers = response.getHeaders();
        Intrinsics.checkExpressionValueIsNotNull(headers, "response.headers");
        HashMap map = new HashMap();
        for (Header header : headers) {
            String name = header.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "header.name");
            Locale locale = Locale.ENGLISH;
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.ENGLISH");
            String lowerCase = name.toLowerCase(locale);
            Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
            map.put(lowerCase, header.getValue());
        }
        this(status, "", map, c1531040ppr, c1530850ppY);
        this.LJI = response;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1531030ppq(int i, String str, Map<String, String> map, C1531040ppr c1531040ppr, C1530850ppY c1530850ppY) {
        int iIntValue;
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() != 0) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        super(iIntValue, str, map, c1531040ppr, System.currentTimeMillis());
        this.LJII = c1530850ppY;
    }
}
