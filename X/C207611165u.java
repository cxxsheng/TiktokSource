package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.EventBusException;

/* renamed from: X.165u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207611165u {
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
                CatcherTrace.reportThrowable(e, "c.b.lo.biz.eventbus.EventBusWrapper", "reg", "org/greenrobot/eventbus/EventBusException", ProfileManager.VERSION);
                HostServiceUtilsKt.LJIIZILJ().LJII();
                InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register error:");
                sb.append(e);
                interfaceC1918020zu1LIZ.log(6, "EventBus", StringBuilderCache.release(sb));
            }
        }
    }
}
