package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEY, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DEY {
    public long LIZ;
    public long LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public final C438340H0r LJFF;
    public final IAccountService LJI;
    public final C2256621DEb LJII;
    public final C2256631DEc LJIIIIZZ;

    public final C20301014Ov LIZ() {
        this.LIZIZ = System.currentTimeMillis();
        this.LJ = C1BUY.LIZ;
        C438340H0r c438340H0r = this.LJFF;
        if (c438340H0r.LIZIZ.compareAndSet(true, false)) {
            GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c438340H0r.LIZ, c438340H0r);
        }
        ActivityStack.removeAppBackGroundListener(this.LJII);
        return new C20301014Ov(this.LIZLLL, this.LIZJ, this.LJ, this.LIZIZ - this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1DEb] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1DEc] */
    public C1DEY(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJFF = new C438340H0r(activity);
        this.LJI = AccountProxyService.get();
        this.LJII = new ActivityStack.OnAppBackGroundListener() { // from class: X.1DEb
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
                this.a.getClass();
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                this.a.LIZJ++;
            }
        };
        this.LJIIIIZZ = new InterfaceC438350H0s() { // from class: X.1DEc
            @Override // X.InterfaceC438350H0s
            public final void onScreenOff() {
            }

            @Override // X.InterfaceC438350H0s
            public final void onScreenOn() {
                this.LIZ.LIZLLL++;
            }
        };
    }
}
