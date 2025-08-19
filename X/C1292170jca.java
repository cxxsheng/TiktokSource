package X;

import android.text.TextUtils;
import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.ugc.aweme.network.monitor.MonitorTrafficAb;
import com.bytedance.ies.ugc.aweme.network.monitor.MonitorTrafficLimit;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Observable;
import java.util.Observer;
import kotlin.Lazy;

/* renamed from: X.0jca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292170jca implements Observer {
    public String a = "";

    @Override // java.util.Observer
    public final void update(Observable observable, Object obj) {
        boolean z;
        String str;
        if (observable instanceof C20341414bp) {
            HashMap map = (HashMap) obj;
            String str2 = (String) map.get("url");
            long jLongValue = ((Long) map.get("sent_bytes")).longValue();
            long jLongValue2 = ((Long) map.get("received_bytes")).longValue();
            String str3 = (String) map.get("content_type");
            map.get("request_log");
            if (!TextUtils.isEmpty(str3) && str3.startsWith("image/")) {
                z = true;
            } else {
                z = false;
            }
            long j = jLongValue + jLongValue2;
            long jLongValue3 = Long.valueOf(j).longValue();
            String strLIZ = AnonymousClass0295.LIZ(str2);
            if (z) {
                str = "ttnet-stream-image";
            } else {
                str = "ttnet-stream-other";
            }
            ApmAgent.trafficStats(jLongValue3, strLIZ, str, "", null, null);
            Lazy lazy = MonitorTrafficAb.LIZ;
            if (((Boolean) MonitorTrafficAb.LIZ.getValue()).booleanValue()) {
                Lazy lazy2 = MonitorTrafficLimit.LIZ;
                if (j > ((Number) MonitorTrafficLimit.LIZ.getValue()).longValue() && str2 != null && !str2.equals(this.a)) {
                    this.a = str2;
                    HashMap map2 = new HashMap();
                    map2.put("url", str2);
                    map2.put("sent_bytes", String.valueOf(jLongValue));
                    map2.put("received_bytes", String.valueOf(jLongValue2));
                    map2.put("content_type", str3);
                    EnsureManager.ensureNotReachHere(new Throwable(), "big_traffic_log", map2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("big_traffic_log", map2, "com.bytedance.ies.ugc.aweme.network.TrafficStreamTrafficObserver", "com.bytedance.ies.ugc.aweme.network.TrafficStreamTrafficObserver", "update", "(Ljava/util/Observable;Ljava/lang/Object;)V", "0");
                }
            }
        }
    }
}
