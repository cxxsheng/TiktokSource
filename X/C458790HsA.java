package X;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.Mira;
import com.bytedance.mira.log.MiraLogger;
import com.bytedance.mira.signature.SigningDetails;
import com.bytedance.mira.signature.VerifyException;
import java.lang.ref.WeakReference;
import java.security.cert.CertificateException;

/* renamed from: X.0HsA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C458790HsA {
    public static WeakReference<Signature[]> LIZ;

    public static boolean LIZ(String str) {
        Signature[] signatureArr;
        boolean zLIZ = false;
        if (TextUtils.isEmpty(str)) {
            RunnableC458730Hs4.LIZIZ("3_fail_1");
            return false;
        }
        try {
            Signature[] signatureArr2 = C459100Hsf.LIZIZ(str).LIZ;
            WeakReference<Signature[]> weakReference = LIZ;
            if (weakReference == null || (signatureArr = weakReference.get()) == null || signatureArr.length == 0) {
                C457700HqP.LIZ();
                try {
                    signatureArr = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(Mira.LIZ.getPackageManager(), Mira.LIZ.getPackageName(), 64).signatures;
                    LIZ = new WeakReference<>(signatureArr);
                } catch (PackageManager.NameNotFoundException e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ApkSignatureVerify get host signature error : ");
                    sb.append(str);
                    MiraLogger.LJ("mira/install", StringBuilderCache.release(sb));
                    RunnableC458730Hs4.LIZJ("3_fail_2", null, e);
                    return false;
                }
            }
            try {
                zLIZ = SigningDetails.LIZ(signatureArr, signatureArr2);
                return zLIZ;
            } catch (CertificateException e2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ApkSignatureVerify host-plugin signature are effective match : ");
                sb2.append(str);
                MiraLogger.LJ("mira/install", StringBuilderCache.release(sb2));
                RunnableC458730Hs4.LIZJ("3_fail_3", null, e2);
                return zLIZ;
            }
        } catch (VerifyException unused) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("ApkSignatureVerify verify plugin signature error : ");
            sb3.append(str);
            MiraLogger.LJ("mira/install", StringBuilderCache.release(sb3));
            return false;
        }
    }
}
