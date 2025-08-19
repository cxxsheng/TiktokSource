package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.DefaultNoticeCommonFlavorService;
import com.ss.android.ugc.aweme.awemepaas_adapt.INoticeCommonFlavorService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;

/* renamed from: X.0356, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0356 {
    public static final int LIZ;
    public static final int LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Integer] */
    static {
        INoticeCommonFlavorService iNoticeCommonFlavorServiceLIZIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 600;
        }
        LIZ = ((Number) callScope.getCallResult().value).intValue();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INoticeCommonFlavorService.class, false);
        if (serviceFromMap != null) {
            iNoticeCommonFlavorServiceLIZIZ = (INoticeCommonFlavorService) serviceFromMap;
        } else {
            iNoticeCommonFlavorServiceLIZIZ = DefaultNoticeCommonFlavorService.LIZIZ();
        }
        iNoticeCommonFlavorServiceLIZIZ.LIZ();
        LIZIZ = 800;
    }
}
