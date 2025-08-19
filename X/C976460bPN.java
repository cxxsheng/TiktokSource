package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basic.monitor.NearbyBaseMonitorType;
import com.ss.android.ugc.aweme.basic.monitor.NearbyMonitorParameterType;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bPN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976460bPN extends C465480I7b<C976460bPN> {
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;

    public C976460bPN() {
        this(0);
    }

    @Override // X.C465480I7b, X.InterfaceC976370bPE
    public final void report() {
        LIZIZ("total_request_time", String.valueOf(this.LJI - this.LJFF), NearbyMonitorParameterType.METRIC);
        LIZIZ("dito_parse_time", String.valueOf(this.LJIIIIZZ - this.LJII), NearbyMonitorParameterType.METRIC);
        LIZIZ("life_extra_info", C987290bgq.LIZIZ(NearbyPageType.TAB_GROUP_BUY), NearbyMonitorParameterType.METRIC);
        super.report();
    }

    public C976460bPN(int i) {
        super("nearby_homepage_request_monitor", NearbyBaseMonitorType.REPORT_TEA);
    }

    public final void LJ(String str) {
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            try {
                HashMap map = (HashMap) C021T.LIZ(str, new HashMap().getClass());
                Intrinsics.checkNotNull(map);
                for (Map.Entry entry : map.entrySet()) {
                    LIZIZ((String) entry.getKey(), (String) entry.getValue(), NearbyMonitorParameterType.METRIC);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.con.im.mon.nea73", "seser1lat3", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
