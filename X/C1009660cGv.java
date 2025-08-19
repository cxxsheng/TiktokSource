package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.EventBusException;

/* renamed from: X.0cGv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009660cGv {
    public static void LIZ(Object obj) {
        EventBus.getDefault().post(obj);
    }

    public static void LIZJ(Object obj) {
        if (EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().unregister(obj);
        }
    }

    public static void LIZIZ(Object obj) {
        if (!EventBus.getDefault().isRegistered(obj)) {
            try {
                EventBus.getDefault().register(obj);
            } catch (EventBusException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.aw.groupon.bas1.ut.EventBusWrapper", "reg", "org/greenrobot/eventbus/EventBusException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register error:");
                sb.append(e);
                CrashlyticsWrapper.log(6, "EventBus", StringBuilderCache.release(sb));
            }
        }
    }
}
