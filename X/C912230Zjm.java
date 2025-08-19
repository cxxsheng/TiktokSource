package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import java.util.List;

/* renamed from: X.0Zjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912230Zjm {
    public static boolean LIZ() {
        InterfaceC912590ZkM featureManager;
        List<String> listLJIIJ;
        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
        if (iFeatureService == null || (featureManager = iFeatureService.getFeatureManager()) == null) {
            return false;
        }
        C911930ZjI c911930ZjI = C911930ZjI.LIZ;
        if (!c911930ZjI.getValue().LIZJ() || (listLJIIJ = c911930ZjI.getValue().LJIIJ()) == null || !listLJIIJ.contains(featureManager.getFeature("start_live_mode", ""))) {
            return false;
        }
        return true;
    }
}
