package X;

import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* renamed from: X.0HRF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRF {
    public static boolean LIZ(String str, String str2) {
        C0HTH.LIZ("BDAlliance", "verifySign content=" + str + ", key=MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAECn7a8Sttfq7h5XCmi96s6Y3ZRfMk\n+xYFAb6woYQGAkuT4oARoYlvKduyg+QjgfNMjsTmsUmBurteLS8zr/NMow==,sig=" + str2);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("EC").generatePublic(new X509EncodedKeySpec(Base64.decode("MFkwEwYHKoZIzj0CAQYIKoZIzj0DAQcDQgAECn7a8Sttfq7h5XCmi96s6Y3ZRfMk\n+xYFAb6woYQGAkuT4oARoYlvKduyg+QjgfNMjsTmsUmBurteLS8zr/NMow==", 0)));
                byte[] bytes = str.getBytes("UTF-8");
                byte[] bArrDecode = Base64.decode(str2, 8);
                Signature signature = Signature.getInstance("SHA256withECDSA");
                signature.initVerify(publicKeyGeneratePublic);
                signature.update(bytes);
                boolean zVerify = signature.verify(bArrDecode);
                C0HTH.LIZ("BDAlliance", "verifySign verify result is =" + zVerify);
                return zVerify;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.all.ut.SignUtil", "versig2", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }
}
