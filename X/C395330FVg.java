package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0FVg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395330FVg implements InterfaceC395320FVf {
    public final Map<String, Long> LIZ = new LinkedHashMap();
    public final Map<String, Long> LIZIZ = new LinkedHashMap();
    public boolean LIZJ;

    public final void LIZ() {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCurrentShowTab;
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (this.LIZIZ.isEmpty()) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "null";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(this.LIZIZ));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        }
        eventMapBuilderNewBuilder.appendParam("cost_infos", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "unknown";
        }
        eventMapBuilderNewBuilder.appendParam("show_page", strCurrentShowTab);
        eventMapBuilderNewBuilder.appendParam("app_launch_time", C1263420isD.LIZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("sidebar_container_dispatch_cost", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarContainerDispatchPerfMonitor", "com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarContainerDispatchPerfMonitor", "onFinish", "()V", "0");
        ((LinkedHashMap) this.LIZIZ).clear();
        ((LinkedHashMap) this.LIZ).clear();
    }

    public final void LIZJ(String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.LIZ.put(stage, Long.valueOf(System.currentTimeMillis()));
    }

    public final void LIZIZ(String stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Long l = (Long) ((LinkedHashMap) this.LIZ).get(stage);
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue > 0) {
                this.LIZIZ.put(stage, Long.valueOf(System.currentTimeMillis() - jLongValue));
            }
        }
    }
}
