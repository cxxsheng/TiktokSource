package X;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.PrintStream;
import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.Signature;
import java.security.spec.X509EncodedKeySpec;

/* renamed from: X.0HPF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HPF {
    public static boolean LIZ(String str, String str2) {
        boolean zVerify;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode("MFwwDQYJKoZIhvcNAQEBBQADSwAwSAJBAJ9Z9a6Yn/vYSp7bytaE0ILOke8/0czT69fnKC5hmTQ5P3SLYRqdhC0Lvv6Jt2UHzw6MQsSI7Zqp59gpFK4GDiMCAwEAAQ==", 0)));
            PrintStream printStream = System.out;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CheckWithRsa = ");
            sb.append(str2);
            printStream.println(StringBuilderCache.release(sb));
            byte[] bArrDecode = Base64.decode(str2, 0);
            Signature signature = Signature.getInstance("SHA1withRSA");
            signature.initVerify(publicKeyGeneratePublic);
            signature.update(str.getBytes());
            zVerify = signature.verify(bArrDecode);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.we.in.RsaVerify", "CheckWithRsa", "java/lang/Throwable", ProfileManager.VERSION);
            C21704119q8.LIZIZ("CheckWithRsa", th.toString());
            zVerify = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("CheckWithRsa ret is = ");
        sb2.append(zVerify);
        C21704119q8.LIZLLL(StringBuilderCache.release(sb2));
        return zVerify;
    }
}
