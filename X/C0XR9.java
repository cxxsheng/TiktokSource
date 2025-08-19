package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0XR9, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XR9 implements InterfaceC395320FVf {
    public C0XR8 LIZ;

    public final void LIZ() {
        C0XR8 c0xr8 = this.LIZ;
        if (c0xr8 != null) {
            if (c0xr8.LIZIZ > 0) {
                long jUptimeMillis = SystemClock.uptimeMillis() - c0xr8.LIZIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("business_id", c0xr8.LIZ);
                eventMapBuilderNewBuilder.appendParam("duration", jUptimeMillis);
                eventMapBuilderNewBuilder.appendParam("schema", c0xr8.LIZJ);
                eventMapBuilderNewBuilder.appendParam("app_launch_time", C1263420isD.LIZ() - jUptimeMillis);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("sidebar_open_biz_page_cost", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarOpenLandingPagePerfMonitor", "com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarOpenLandingPagePerfMonitor", "onEnd", "()V", "0");
            }
            this.LIZ = null;
        }
    }
}
