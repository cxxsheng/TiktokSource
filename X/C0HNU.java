package X;

import com.bytedance.android.livesdkapi.model.PlayerNameValuePair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedInput;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HNU, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HNU {
    public final Call<TypedInput> LIZ;
    public final boolean LIZIZ;

    public final C437180GyP LIZ() throws IOException {
        byte[] byteArray;
        InputStream inputStreamIn;
        try {
            SsResponse<TypedInput> ssResponseExecute = this.LIZ.execute();
            Intrinsics.checkNotNullExpressionValue(ssResponseExecute, "execute(...)");
            TypedInput typedInputBody = ssResponseExecute.body();
            if (typedInputBody != null) {
                if (this.LIZIZ) {
                    inputStreamIn = typedInputBody.in();
                    byteArray = null;
                } else {
                    if (typedInputBody instanceof TypedByteArray) {
                        byteArray = ((TypedByteArray) typedInputBody).getBytes();
                    } else {
                        InputStream inputStreamIn2 = typedInputBody.in();
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        if (inputStreamIn2 != null) {
                            byte[] bArr = new byte[4096];
                            while (true) {
                                int i = inputStreamIn2.read(bArr);
                                if (i == -1) {
                                    break;
                                }
                                byteArrayOutputStream.write(bArr, 0, i);
                            }
                        }
                        byteArray = byteArrayOutputStream.toByteArray();
                    }
                    inputStreamIn = null;
                }
            } else {
                byteArray = null;
                inputStreamIn = null;
            }
            if (ssResponseExecute.raw() != null) {
                Intrinsics.checkNotNullExpressionValue(ssResponseExecute.raw().getReason(), "getReason(...)");
                ssResponseExecute.raw().getUrl();
            }
            List<Header> listHeaders = ssResponseExecute.headers();
            ArrayList arrayList = new ArrayList();
            for (Header header : listHeaders) {
                arrayList.add(new PlayerNameValuePair(header.getName(), header.getValue()));
            }
            C437180GyP c437180GyP = new C437180GyP();
            ssResponseExecute.code();
            c437180GyP.LIZ = arrayList;
            c437180GyP.LIZIZ = byteArray;
            c437180GyP.LIZJ = inputStreamIn;
            if (typedInputBody != null) {
                typedInputBody.mimeType();
            }
            return c437180GyP;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pl.ut.pla135", "exe", "java/lang/Exception", ProfileManager.VERSION);
            C0ZZ2.LIZIZ(e.toString());
            return null;
        }
    }

    public C0HNU(Call call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.LIZ = call;
        this.LIZIZ = false;
    }
}
