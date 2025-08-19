package X;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import com.GlobalProxyLancet;
import java.util.List;

/* renamed from: X.1A21, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A21 {
    public ProviderInfo LIZ(ResolveInfo resolveInfo) {
        throw null;
    }

    public List LIZJ(PackageManager packageManager, Intent intent) {
        throw null;
    }

    public Signature[] LIZIZ(PackageManager packageManager, String str) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 64).signatures;
    }
}
