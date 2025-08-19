package X;

import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.ABImGlobalPlaneExp;
import kotlin.jvm.JvmStatic;

/* renamed from: X.03AV, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AV {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin;
        if (!C03AU.LIZ() || C855730Xaq.LIZJ.LIZ(1, "homepage_big_inbox") != 1 || ((iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false)) != null && iIMServiceCreateIIMServicebyMonsterPlugin.getImGlobalPlaneService() != null && ABImGlobalPlaneExp.LIZ())) {
            return false;
        }
        return true;
    }
}
