package X;

import com.bytedance.classroom.hostapi.dependency.network.ClassroomHttpCall;
import com.bytedance.classroom.hostapi.dependency.network.HttpResponse;
import com.bytedance.classroom.hostapi.dependency.network.NameValuePair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.ByteStreamsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zET, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1892260zET implements ClassroomHttpCall<HttpResponse> {
    public final Call<TypedInput> LIZ;
    public final boolean LIZIZ;

    @Override // com.bytedance.classroom.hostapi.dependency.network.ClassroomHttpCall
    public final void cancel() {
        this.LIZ.cancel();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.network.ClassroomHttpCall
    public final HttpResponse execute() throws IOException {
        byte[] bytes;
        InputStream inputStreamIn;
        Pair pair;
        try {
            SsResponse<TypedInput> ssResponseExecute = this.LIZ.execute();
            TypedInput typedInputBody = ssResponseExecute.body();
            String strMimeType = null;
            if (typedInputBody != null) {
                if (this.LIZIZ) {
                    inputStreamIn = typedInputBody.in();
                    bytes = null;
                } else {
                    if (typedInputBody instanceof TypedByteArray) {
                        bytes = ((TypedByteArray) typedInputBody).getBytes();
                    } else {
                        InputStream inputStreamIn2 = typedInputBody.in();
                        if (inputStreamIn2 != null) {
                            bytes = ByteStreamsKt.readBytes(inputStreamIn2);
                        } else {
                            bytes = null;
                        }
                    }
                    inputStreamIn = null;
                }
            } else {
                bytes = null;
                inputStreamIn = null;
            }
            Response responseRaw = ssResponseExecute.raw();
            if (responseRaw == null || (pair = TuplesKt.to(responseRaw.getReason(), responseRaw.getUrl())) == null) {
                pair = TuplesKt.to("no reason", "");
            }
            String str = (String) pair.getFirst();
            String str2 = (String) pair.getSecond();
            List<Header> listHeaders = ssResponseExecute.headers();
            if (listHeaders == null) {
                listHeaders = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listHeaders, 10));
            for (Header header : listHeaders) {
                String name = header.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                arrayList.add(new NameValuePair(name, header.getValue()));
            }
            Integer numValueOf = Integer.valueOf(ssResponseExecute.code());
            if (typedInputBody != null) {
                strMimeType = typedInputBody.mimeType();
            }
            return new HttpResponse(str2, numValueOf, arrayList, strMimeType, bytes, inputStreamIn, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.cla3.fou.n.cla14", "exe", "java/lang/Throwable", ProfileManager.VERSION);
            throw new IOException(th);
        }
    }

    public C1892260zET(Call originCall) {
        Intrinsics.checkNotNullParameter(originCall, "originCall");
        this.LIZ = originCall;
        this.LIZIZ = false;
    }
}
