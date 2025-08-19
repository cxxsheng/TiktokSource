package X;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eQQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092430eQQ {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        ILiveOuterService iLiveOuterService;
        Integer numLIZLLL;
        ServiceManager serviceManager = ServiceManager.get();
        if (serviceManager != null && (iLiveOuterService = (ILiveOuterService) serviceManager.getService(ILiveOuterService.class)) != null && (numLIZLLL = iLiveOuterService.LIZLLL()) != null) {
            return numLIZLLL.intValue();
        }
        return 0;
    }

    public static boolean LIZIZ(String str) {
        if (!Intrinsics.areEqual(str, "homepage_hot") && !Intrinsics.areEqual(str, "homepage_follow") && !Intrinsics.areEqual(str, "homepage_fresh")) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ(String enterFrom, boolean z) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZ() == 1 && LIZIZ(enterFrom) && z) {
            return true;
        }
        return false;
    }
}
