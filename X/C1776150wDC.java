package X;

import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wDC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1776150wDC {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(final boolean z) {
        try {
            if (!C0TRM.LJII()) {
                if (System.currentTimeMillis() - CreativeSecurityMonitorUtils.LIZ >= 2000) {
                    final String stackTraceString = Log.getStackTraceString(new Throwable());
                    Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
                    CreativeMonitorExperiment.LJII("av_extra_media_meta", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.utils.CreativeSecurityMonitorUtils$monitorQueryMediaLocationInfo$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                            String str;
                            EventMapBuilder creativeMobEvent = eventMapBuilder;
                            Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                            creativeMobEvent.appendParam("tag", "location");
                            if (z) {
                                str = UGCMonitor.TYPE_VIDEO;
                            } else {
                                str = "image";
                            }
                            creativeMobEvent.appendParam("type", str);
                            creativeMobEvent.appendParam("stack", stackTraceString);
                            return Unit.INSTANCE;
                        }
                    });
                    CreativeSecurityMonitorUtils.LIZ = System.currentTimeMillis();
                    return true;
                }
                return true;
            }
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.exi2", "exi3int10loc1la", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
