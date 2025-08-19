package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.msg.network.HttpMethod;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Z6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12Z6 {
    public HttpMethod LIZ = HttpMethod.POST;
    public String LIZIZ;
    public Map<String, String> LIZJ;
    public Map<String, String> LIZLLL;
    public byte[] LJ;
    public C12Z8 LJFF;
    public String LJI;
    public Map<String, String> LJII;
    public long LJIIIIZZ;
    public InterfaceC1430330nDQ LJIIIZ;
    public InterfaceC19867312hY LJIIJ;
    public boolean LJIIJJI;

    public final byte[] LIZ() throws IOException {
        boolean z;
        Map<String, String> map;
        Intrinsics.checkNotNullParameter(this, "httpRequest");
        byte[] byteArray = this.LJ;
        if (byteArray == null) {
            C12Z8 c12z8 = this.LJFF;
            if (c12z8 != null) {
                byteArray = c12z8.encode();
            } else {
                Map<String, String> map2 = this.LJII;
                if (map2 != null && !map2.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z && (map = this.LJII) != null && !map.isEmpty()) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    for (String str : map.keySet()) {
                        String str2 = map.get(str);
                        if (str != null && str2 != null) {
                            if (byteArrayOutputStream.size() > 0) {
                                byteArrayOutputStream.write(38);
                            }
                            try {
                                String strEncode = URLEncoder.encode(str, "UTF-8");
                                String strEncode2 = URLEncoder.encode(str2, "UTF-8");
                                byteArrayOutputStream.write(strEncode.getBytes("UTF-8"));
                                byteArrayOutputStream.write(61);
                                byteArrayOutputStream.write(strEncode2.getBytes("UTF-8"));
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.s.u.l.sd.ms.ut.FormUrlEncoded", "afie", "java/io/IOException", ProfileManager.VERSION);
                                throw new RuntimeException(e);
                            }
                        }
                    }
                    byteArray = byteArrayOutputStream.toByteArray();
                } else {
                    byteArray = new byte[0];
                }
            }
            Intrinsics.checkNotNullExpressionValue(byteArray, "if (httpRequest.encodeBo…   ByteArray(0)\n        }");
        }
        return byteArray;
    }
}
