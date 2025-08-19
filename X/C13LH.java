package X;

import X.C13LH;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.SmartClientManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pitaya.api.mutilinstance.HostSetupListener;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.13LH, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13LH extends C13LN {
    public boolean j;

    public C13LH() {
        this.a = 14;
        this.b = "pitaya";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 2, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 3, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 4, 1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 5, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 7, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(this.c, 8, 0);
        HostSetupWatcher.INSTANCE.registerHostSetupListener(new HostSetupListener() { // from class: com.ss.android.ugc.aweme.power.degrade.DegradeManager$PitayaDegrade$1
            @Override // com.bytedance.pitaya.api.mutilinstance.HostSetupListener
            public void onHostSetup(boolean z) {
                C13LH c13lh = this.this$0;
                c13lh.j = true;
                Object obj = c13lh.h;
                if (obj != null) {
                    SmartClientManager.INSTANCE.notifyPitayaDeviceStatus(((Integer) obj).intValue());
                }
            }
        });
    }

    @Override // X.C13LN, X.C13LJ
    public final boolean LJIIIIZZ(Object obj) {
        if (obj instanceof Integer) {
            Integer num = (Integer) obj;
            if (num.intValue() >= 0 && num.intValue() <= 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C13LN, X.C13LJ
    public final int LIZLLL(Object obj, Object obj2) {
        try {
            return Integer.compare(((Integer) obj2).intValue(), ((Integer) obj).intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.deg.deg11", "com13", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    @Override // X.C13LJ
    public final void LJ(Object obj, boolean z) {
        this.h = obj;
        if (!this.j) {
            return;
        }
        if (z) {
            SmartClientManager.INSTANCE.notifyPitayaDeviceStatus(((Integer) obj).intValue());
        } else {
            SmartClientManager.INSTANCE.notifyPitayaDeviceStatus(0);
        }
    }
}
