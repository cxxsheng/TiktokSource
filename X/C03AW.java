package X;

import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;

/* renamed from: X.03AW, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AW {
    public static boolean LIZ() {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        if (!C03AU.LIZ() || C855730Xaq.LIZJ.LIZ(1, "homepage_big_inbox") != 1 || ((iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && iIMServiceCreateIIMServicebyMonsterPlugin.getImGlobalPlaneService() != null && ABImGlobalPlaneExp.LIZ())) {
            return false;
        }
        return true;
    }
}
