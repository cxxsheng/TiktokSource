package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyTabMonitorManager;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0c2l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1000880c2l implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public RunnableC1000880c2l(String str, String str2, String str3, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        NearbyTabMonitorManager.LIZJ().LIZIZ("cur_tab_name", this.a, NearbyMonitorParameterType.METRIC);
        NearbyTabMonitorManager.LIZJ().LIZIZ("target_tab_name", this.b, NearbyMonitorParameterType.METRIC);
        NearbyTabMonitorManager.LIZJ().LIZIZ("target_city_code", this.c, NearbyMonitorParameterType.METRIC);
        NearbyTabMonitorManager.LIZJ().LIZIZ("cur_city_code", this.d, NearbyMonitorParameterType.METRIC);
        C978470bSc c978470bScLIZJ = NearbyTabMonitorManager.LIZJ();
        boolean zIsLocationEnabled = SimpleLocationHelper.Companion.isLocationEnabled();
        String str3 = ProfileManager.VERSION;
        if (!zIsLocationEnabled) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        c978470bScLIZJ.LIZIZ("location_permission", str, NearbyMonitorParameterType.METRIC);
        C978470bSc c978470bScLIZJ2 = NearbyTabMonitorManager.LIZJ();
        if (!NearbyTabMonitorManager.LIZJ) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c978470bScLIZJ2.LIZIZ("tab_name_has_request", str2, NearbyMonitorParameterType.METRIC);
        C978470bSc c978470bScLIZJ3 = NearbyTabMonitorManager.LIZJ();
        if (!NearbyTabMonitorManager.LIZLLL) {
            str3 = "0";
        }
        c978470bScLIZJ3.LIZIZ("tab_name_has_cache", str3, NearbyMonitorParameterType.METRIC);
        NearbyTabMonitorManager.LIZJ().LIZIZ("is_reverse", NearbyTabMonitorManager.LJ(), NearbyMonitorParameterType.METRIC);
        NearbyTabMonitorManager.LIZJ().LJ();
    }
}
