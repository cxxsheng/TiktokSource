package X;

import O.O;
import android.util.Base64;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* renamed from: X.0HRG, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRG {
    public static C0HRH LIZ(String str, String str2) {
        C0HRH c0hrh = new C0HRH();
        try {
            C0HZA.LJIIIIZZ("Sign", O.C("c = ", str, ", key = MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEul5lp8sfpVIXgDHaLBjSYt4h0vSF\nSxh0kbpM5nXdkrz8UxQuIOYKO2PzySqmzxL5Ts3rHbMzG8wV+QzS0DVKBQ==, sig = ", str2));
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAEul5lp8sfpVIXgDHaLBjSYt4h0vSF\nSxh0kbpM5nXdkrz8UxQuIOYKO2PzySqmzxL5Ts3rHbMzG8wV+QzS0DVKBQ==", 0)));
            byte[] bytes = str.getBytes("UTF-8");
            byte[] bArrDecode = Base64.decode(str2, 8);
            Signature signature = Signature.getInstance("SHA256withECDSA");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(bytes);
            boolean zVerify = signature.verify(bArrDecode);
            c0hrh.LIZ = zVerify;
            if (zVerify) {
                c0hrh.LIZIZ = "success";
                return c0hrh;
            }
            c0hrh.LIZIZ = "verify failed when call verify method";
            return c0hrh;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pus.ut.SignUtils", "versig2", "java/lang/Throwable", ProfileManager.VERSION);
            ((C0HRI) C0HKM.LIZ(C0HRI.class)).ensureNotReachHere();
            c0hrh.LIZIZ = O.C("exception : ", Log.getStackTraceString(th));
            c0hrh.LIZ = false;
            return c0hrh;
        }
    }
}
