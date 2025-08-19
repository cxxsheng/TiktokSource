package X;

import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0D6g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337870D6g {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final long LIZ() {
        try {
            Long l = 5L;
            Object liveSettingsValue = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getLiveSettingsValue("flicker_icon_duration", l);
            if (liveSettingsValue != 0) {
                l = liveSettingsValue;
            }
            return l.longValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.ut.ABUtils", "getFlickerIconDuration", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return 5L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @JvmStatic
    public static final boolean LIZIZ() {
        try {
            Boolean bool = Boolean.TRUE;
            Object liveSettingsValue = ((IAdapterService) ECServiceManager.INSTANCE.getService(IAdapterService.class)).getLiveSettingsValue("ec_live_limit_quantity_or_time_enable", bool);
            if (liveSettingsValue != 0) {
                bool = liveSettingsValue;
            }
            return bool.booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car.ut.ABUtils", "isLimitQuantityOrTimeEnable", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return true;
        }
    }
}
