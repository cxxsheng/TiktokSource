package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.EventBusException;

/* renamed from: X.165v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207612165v {
    public static void LIZ(Object obj) {
        if (!EventBus.getDefault().isRegistered(obj)) {
            try {
                EventBus.getDefault().register(obj);
            } catch (EventBusException e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.ev.EventBusWrapper", "reg", "org/greenrobot/eventbus/EventBusException", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZIZ(Object obj) {
        if (EventBus.getDefault().isRegistered(obj)) {
            EventBus.getDefault().unregister(obj);
        }
    }
}
