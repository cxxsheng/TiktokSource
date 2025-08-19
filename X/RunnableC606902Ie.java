package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* renamed from: X.02Ie, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC606902Ie implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;

    public RunnableC606902Ie(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        HashMap map = new HashMap();
        boolean z = this.a;
        boolean z2 = this.b;
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_hit", obj);
        if (!z2) {
            str = "0";
        }
        map.put("is_expired", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("interstitial_ad_preload_data_use_monitor", map, "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MLVideoMidAdMonitor", "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MLVideoMidAdMonitor$midAdPreloadDataUseMonitor$1", "run", "()V", "0");
    }
}
