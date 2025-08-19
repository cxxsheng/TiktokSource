package X;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.security.Sword.Sword;
import java.io.UnsupportedEncodingException;
import org.json.JSONObject;

/* renamed from: X.0I4V, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I4V {
    public static String LIZ(JSONObject jSONObject) throws UnsupportedEncodingException {
        try {
            byte[] bytes = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes("UTF-8");
            if (bytes.length == 0) {
                return "";
            }
            return Sword.clientPackedBase64(bytes, bytes.length);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.uti.EncryptUtil", "encryptByBDSword", "java/lang/Exception", ProfileManager.VERSION);
            C0HQY.LIZIZ("[encrypt] ", O.C("parseEncrypt#parse error: ", e.getMessage()));
            return "";
        }
    }

    public static String LIZIZ(byte[] bArr) {
        try {
            if (bArr.length == 0) {
                return "";
            }
            return Sword.clientPackedBase64(bArr, bArr.length);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.uti.EncryptUtil", "encryptByBDSword", "java/lang/Exception", ProfileManager.VERSION);
            C0HQY.LIZIZ("[encrypt] ", O.C("parseEncrypt#parse error: ", e.getMessage()));
            return "";
        }
    }
}
