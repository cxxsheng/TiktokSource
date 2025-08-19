package X;

import android.util.Base64;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0pgf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1525340pgf extends AbstractC1465370o7w {
    public String a;
    public String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1525340pgf(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = "";
        this.b = "";
    }

    public final boolean LJI(int i, String appId, long j, String sign, long j2) throws InvalidKeySpecException, NoSuchAlgorithmException, SignatureException, InvalidKeyException {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(sign, "sign");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(appId);
        sb.append(i);
        byte[] bArrDecode = Base64.decode("MWVlMTExZmVjZmZjMTJkMTcxOWE5NzBkZDE3N2UxZGE=", 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        Charset charset = Charsets.UTF_8;
        sb.append(new String(bArrDecode, charset));
        String data = StringBuilderCache.release(sb);
        if (j2 == 8) {
            byte[] bArrDecode2 = Base64.decode("TUlJQklqQU5CZ2txaGtpRzl3MEJBUUVGQUFPQ0FROEFNSUlCQ2dLQ0FRRUFzY1BaL08vek00MjV3N1BLYXU5cHYzVUtZL0I2VmtzaHhjMlpodW02Vm12Q082dTVHeXl2R0dWUHlsWWF6Wi9lNFQ2a1orOVBEc0V6UHZUbzVRb0ZDaTdkZTZlcktEa0o5VW4wY3NwbWFKKzlnT0JiaHZodEw4d2xYREVVUDBlMzRpdmJXMWw3NGNFelJjT1hNTUJIYVNWNlZWZEJteVZhemdVYzFtZmFKK09rT3BLRFdveDFwOXUvU3BlVXJEQ2pzZXJvajJ1aldwYjArYW92bnd4M2VOSVR5ZnJuN2NkNFlSYnFTMXkwalk3U3BhMTVJaFVWTkdlU1VabGFkbkZmbUZZaXRhb2JEdGttQ2h4UWo1OG5BZ1ZrTnBwZHF1VXBza1g5Zk1tNURINUI4QUppSzJTaGhQNUJQa2FjYUVERllHdkNhdzBQMWVsdkNjbmZnbHlDSHdJREFRQUI=", 0);
            Intrinsics.checkNotNullExpressionValue(bArrDecode2, "decode(...)");
            String str = new String(bArrDecode2, charset);
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                byte[] bArrDecode3 = Base64.decode(str, 0);
                KeyFactory keyFactory = KeyFactory.getInstance("RSA");
                if (keyFactory != null) {
                    PublicKey publicKeyGeneratePublic = keyFactory.generatePublic(new X509EncodedKeySpec(bArrDecode3));
                    Intrinsics.checkNotNull(publicKeyGeneratePublic, "null cannot be cast to non-null type java.security.interfaces.RSAPublicKey");
                    if (publicKeyGeneratePublic != null) {
                        Signature signature = Signature.getInstance("SHA256withRSA");
                        signature.initVerify(publicKeyGeneratePublic);
                        byte[] bytes = data.getBytes(Charsets.UTF_8);
                        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                        signature.update(bytes);
                        if (signature.verify(Base64.decode(sign, 0))) {
                            return true;
                        }
                    }
                }
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.ut.ope28", "gpub1k", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            } catch (NoSuchAlgorithmException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.o.im.ba.ut.ope28", "gpub1k", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                return false;
            } catch (InvalidKeySpecException e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.l.o.im.ba.ut.ope28", "gpub1k", "java/security/spec/InvalidKeySpecException", ProfileManager.VERSION);
                return false;
            }
        }
        return false;
    }
}
