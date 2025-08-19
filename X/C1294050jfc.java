package X;

import com.bytedance.aweme.smart_client_api.experiment.SmartClientFeInitializationConfig;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0jfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294050jfc {
    public static volatile SmartClientFeInitializationConfig.TimeAndPriority LIZ;

    @JvmStatic
    public static final SmartClientFeInitializationConfig.TimeAndPriority LIZ() {
        SmartClientFeInitializationConfig.TimeAndPriority timeAndPriority = LIZ;
        if (timeAndPriority != null) {
            return timeAndPriority;
        }
        IABParcelWrapperService.LIZ.getClass();
        IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
        SmartClientFeInitializationConfig.LIZ.getClass();
        SmartClientFeInitializationConfig.TimeAndPriority timeAndPriority2 = SmartClientFeInitializationConfig.LIZIZ;
        SmartClientFeInitializationConfig.TimeAndPriority timeAndPriority3 = (SmartClientFeInitializationConfig.TimeAndPriority) iABParcelWrapperServiceLIZ.LIZ(SmartClientFeInitializationConfig.class, SmartClientFeInitializationConfig.TimeAndPriority.class, timeAndPriority2, false);
        if (timeAndPriority3 != null || (timeAndPriority3 = (SmartClientFeInitializationConfig.TimeAndPriority) ABManager.getInstance().getValueSafely(true, "smart_client_fe_initialization_config", 31744, SmartClientFeInitializationConfig.TimeAndPriority.class, timeAndPriority2)) != null) {
            timeAndPriority2 = timeAndPriority3;
        }
        LIZ = timeAndPriority2;
        return timeAndPriority2;
    }
}
