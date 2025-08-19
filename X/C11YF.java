package X;

import android.os.Build;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11YF, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C11XA a;
    public final /* synthetic */ C11Y4 b;

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        if (C11YK.LIZ(this.a)) {
            ((C11XJ) this.b).LIZ(AppStatusManager.getInstance().isAppFocus());
            return;
        }
        C11XA c11xa = this.a;
        int i = C19530111Mi.LIZ;
        boolean z2 = false;
        if (C11X4.LJIILIIL(c11xa).optInt("app_link_opt_switch") != 1) {
            ((C11XJ) this.b).LIZ(AppStatusManager.getInstance().isAppFocus());
            return;
        }
        C11XA c11xa2 = this.a;
        C11YO c11yo = new C11YO(this);
        boolean zIsAppForeground = AppStatusManager.getInstance().isAppForeground();
        if (!zIsAppForeground && Build.VERSION.SDK_INT >= 29) {
            C11ZL.LJJIIJZLJL();
        }
        boolean zIsAppForeground2 = AppStatusManager.getInstance().isAppForeground();
        if (!zIsAppForeground && zIsAppForeground2) {
            z = true;
        } else {
            z = false;
        }
        if (c11xa2 != null) {
            c11xa2.LJJJLIIL = z;
        }
        if (z || zIsAppForeground) {
            z2 = true;
        }
        ((C11XJ) this.b).LIZ(z2);
        if (c11xa2 == null) {
            return;
        }
        C19530111Mi.LIZ(c11xa2, C11X4.LJIILIIL(c11xa2).optInt("app_link_check_count", 10));
        if (zIsAppForeground2) {
            return;
        }
        AppStatusManager.getInstance().registerAppSwitchListener(new C11YJ(c11xa2, System.currentTimeMillis(), c11yo));
    }

    public C11YF(C11XA c11xa, C11XJ c11xj) {
        this.a = c11xa;
        this.b = c11xj;
    }
}
