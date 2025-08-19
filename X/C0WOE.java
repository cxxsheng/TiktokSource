package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOE, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WOE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String str) {
        try {
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("tag_id", str);
                eventMapBuilderNewBuilder.appendParam("enter_from", UGCMonitor.TYPE_VIDEO);
                iAppLogDepend.onEventV3Map("challenge_video_preloadfail", eventMapBuilderNewBuilder.builder());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ban.ut.com38", "senviprefae", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ(String str, String str2) {
        try {
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("tag_id", str);
                eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                iAppLogDepend.onEventV3Map("challenge_video_click", eventMapBuilderNewBuilder.builder());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ban.ut.com38", "sencltlan1page", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZIZ(long j, String str) {
        try {
            String str2 = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(j / 1000.0d)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
            if (iAppLogDepend != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("tag_id", str);
                eventMapBuilderNewBuilder.appendParam("play_time", str2);
                iAppLogDepend.onEventV3Map("challenge_video_playtime", eventMapBuilderNewBuilder.builder());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ban.ut.com38", "senpltie", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
