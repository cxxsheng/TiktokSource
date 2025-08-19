package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.power.frame.PowerFeedManager;

/* renamed from: X.13LT, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13LT extends C13LR implements InterfaceC20154813mp {
    public boolean j;

    @Override // X.InterfaceC20154813mp
    public final void LIZIZ(int i) {
    }

    @Override // X.InterfaceC20154813mp
    public final void LIZJ(boolean z) {
    }

    public C13LT() {
        boolean z;
        if (C13LX.LJIIJ == -2) {
            C13LX.LJIIJ = ABManager.getInstance().getIntValue(true, "power_alien_degrade_with_first_video", 31744, 0);
        }
        if (C13LX.LJIIJ == 1) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.a = 8;
        this.b = "alien_card";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
        PowerFeedManager.LIZJ().LJ(this);
    }

    @Override // X.InterfaceC20154813mp
    public final void LIZ(C20154213mj c20154213mj) {
        if (!this.j) {
            this.j = true;
            Object obj = this.h;
            if (obj != null) {
                try {
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    if (!LocalTest.get().isCloseAlienCardControl()) {
                        C1011320cJb.LIZ = zBooleanValue;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg8", "oviicha1", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // X.C13LJ
    public final void LJ(Object obj, boolean z) {
        this.h = obj;
        if (this.j && !LocalTest.get().isCloseAlienCardControl()) {
            C1011320cJb.LIZ = z;
        }
    }
}
