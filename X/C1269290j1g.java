package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import leakcanary.internal.InternalAppWatcher;
import leakcanary.internal.InternalLeakCanary;

/* renamed from: X.0j1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269290j1g {
    public static volatile C1269310j1i LIZ;

    static {
        C1269310j1i noInstallConfig;
        C1269190j1W c1269190j1W = C1269200j1X.LIZ;
        InternalAppWatcher.LJII.getClass();
        if (InternalAppWatcher.LIZLLL != null) {
            noInstallConfig = new C1269310j1i(NitaOptAB.OPEN_ALL);
        } else {
            noInstallConfig = InternalLeakCanary.INSTANCE.getNoInstallConfig();
        }
        LIZ = noInstallConfig;
    }
}
