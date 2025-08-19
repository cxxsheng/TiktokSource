package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0IAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C466280IAd {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final Context LJFF;
    public final C0HM4 LJI = new AbstractC442510HGs<PackageInfo>() { // from class: X.0HM4
        @Override // X.AbstractC442510HGs
        public final PackageInfo LIZ(Object[] objArr) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(this.LIZJ.LJFF.getPackageManager(), this.LIZJ.LJFF.getPackageName(), 0);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bdinstall.AppVersionCompat$1", "c", "java/lang/Throwable", ProfileManager.VERSION);
                C0I9Q.LIZJ("AppVersionCompat#getPackageInfo error", th);
                return null;
            }
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0HM4] */
    public C466280IAd(C466060I9h c466060I9h) {
        String str;
        this.LJFF = c466060I9h.LJIIL;
        this.LIZ = c466060I9h.LJIILL;
        if (TextUtils.isEmpty(c466060I9h.LJIILLIIL)) {
            str = "";
        } else {
            str = c466060I9h.LJIILLIIL;
        }
        this.LIZIZ = str;
        this.LIZJ = c466060I9h.LJIIZILJ;
        this.LIZLLL = c466060I9h.LJIJ;
        this.LJ = c466060I9h.LJIJI;
    }
}
