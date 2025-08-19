package X;

import com.bytedance.aweme.smart_client_api.experiment.SmartClientPreInitializationConfig;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0jfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1294070jfe {
    @JvmStatic
    public static final SmartClientPreInitializationConfig.TimeAndPriority LIZ() {
        IABParcelWrapperService.LIZ.getClass();
        IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
        SmartClientPreInitializationConfig.LIZ.getClass();
        SmartClientPreInitializationConfig.TimeAndPriority timeAndPriority = SmartClientPreInitializationConfig.LIZIZ;
        SmartClientPreInitializationConfig.TimeAndPriority timeAndPriority2 = (SmartClientPreInitializationConfig.TimeAndPriority) iABParcelWrapperServiceLIZ.LIZ(SmartClientPreInitializationConfig.class, SmartClientPreInitializationConfig.TimeAndPriority.class, timeAndPriority, false);
        if (timeAndPriority2 == null && (timeAndPriority2 = (SmartClientPreInitializationConfig.TimeAndPriority) ABManager.getInstance().getValueSafely(true, "smart_client_pre_initialization_config", 31744, SmartClientPreInitializationConfig.TimeAndPriority.class, timeAndPriority)) == null) {
            return timeAndPriority;
        }
        return timeAndPriority2;
    }
}
