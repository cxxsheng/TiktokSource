package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.experiment.EnablePerformanceAdInfoAb;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.impl.CommercializeOptImpl;
import com.ss.android.ugc.aweme.interfaces.ICommercializeOptService;
import org.json.JSONObject;

/* renamed from: X.0jYT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289620jYT {
    public static JSONObject LIZ(Aweme aweme) {
        ICommercializeOptService iCommercializeOptServiceLIZ;
        if (((Number) EnablePerformanceAdInfoAb.LIZ.getValue()).intValue() == 1) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeOptService.class, false);
            if (serviceFromMap != null) {
                iCommercializeOptServiceLIZ = (ICommercializeOptService) serviceFromMap;
            } else {
                iCommercializeOptServiceLIZ = CommercializeOptImpl.LIZ();
            }
            return iCommercializeOptServiceLIZ.getAdFpsMonitorInfo(aweme);
        }
        return null;
    }
}
