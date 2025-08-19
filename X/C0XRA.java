package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XRA, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XRA implements InterfaceC395320FVf {
    public long LIZ = -1;
    public String LIZIZ = "";
    public String LIZJ = "unknown";
    public int LIZLLL = -1;

    public final void LIZIZ() {
        if (this.LIZ > 0 && this.LIZLLL >= 1 && this.LIZIZ.length() > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.LIZ;
            String str = this.LIZIZ;
            long jLIZ = C1263420isD.LIZ() - jUptimeMillis;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jUptimeMillis);
            eventMapBuilderNewBuilder.appendParam("enter_way", str);
            eventMapBuilderNewBuilder.appendParam("show_page", this.LIZJ);
            eventMapBuilderNewBuilder.appendParam("app_launch_time", jLIZ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("sidebar_page_load_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarPageLoadPerfMonitor", "com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarPageLoadPerfMonitor", "stopMonitor", "()V", "0");
            this.LIZLLL = -1;
            this.LIZIZ = "";
            this.LIZ = -1L;
            this.LIZJ = "unknown";
        }
    }

    public final void LIZ(String enterWay) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(enterWay, "enterWay");
        this.LIZLLL = 1;
        this.LIZ = SystemClock.uptimeMillis();
        this.LIZIZ = enterWay;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
            strCurrentShowTab = "unknown";
        }
        this.LIZJ = strCurrentShowTab;
    }
}
