package X;

import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import com.GlobalProxyLancet;

/* renamed from: X.1A23, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A23 {
    public final C1A21 LIZ;

    public C1A23() {
        C1A24 c1a24;
        if (Build.VERSION.SDK_INT >= 28) {
            c1a24 = new C1A24() { // from class: X.1A22
                @Override // X.C1A21
                public final Signature[] LIZIZ(PackageManager packageManager, String str) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 64).signatures;
                }
            };
        } else {
            c1a24 = new C1A24();
        }
        this.LIZ = c1a24;
    }
}
