package X;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import java.util.List;

/* renamed from: X.1A24, reason: invalid class name */
/* loaded from: classes41.dex */
public class C1A24 extends C1A21 {
    @Override // X.C1A21
    public final ProviderInfo LIZ(ResolveInfo resolveInfo) {
        return resolveInfo.providerInfo;
    }

    @Override // X.C1A21
    public final List LIZJ(PackageManager packageManager, Intent intent) {
        return packageManager.queryIntentContentProviders(intent, 0);
    }
}
