package X;

import com.ss.android.ugc.aweme.main.experiment.ExitBackTimeThreshold;
import com.ss.android.ugc.aweme.main.experiment.SmartExitBackTimeThreshold;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.Lazy;

/* renamed from: X.12t6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19938912t6 {
    public static final int LIZ() {
        SmartService service;
        SmartOutputData smartOutputDataLJII;
        Object extData;
        Long l;
        Lazy lazy = ExitBackTimeThreshold.LIZ;
        int iIntValue = ((Number) ExitBackTimeThreshold.LIZ.getValue()).intValue();
        Lazy lazy2 = SmartExitBackTimeThreshold.LIZ;
        if (((Boolean) SmartExitBackTimeThreshold.LIZ.getValue()).booleanValue() && (service = SmartServiceManager.Companion.instance().getService("smart_back_exit_service")) != null && service.enable() && (smartOutputDataLJII = service.LJII()) != null && (extData = smartOutputDataLJII.getExtData("final_gap_time")) != null && (extData instanceof Long) && (l = (Long) extData) != null) {
            return (int) l.longValue();
        }
        return iIntValue;
    }
}
