package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;

/* renamed from: X.01ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC402401ad implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ int b;

    public RunnableC402401ad(boolean z, int i) {
        this.a = z;
        this.b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        HashMap map = new HashMap();
        boolean z = this.a;
        int i = this.b;
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("status", str);
        map.put("error_code", String.valueOf(i));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("interstitial_ad_startup_status", map, "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MLVideoMidAdMonitor", "com.ss.android.ugc.aweme.longvideoplus.ad.monitor.MLVideoMidAdMonitor$mobMidAdStartupStatus$1", "run", "()V", "0");
    }
}
