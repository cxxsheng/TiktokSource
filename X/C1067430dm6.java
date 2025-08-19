package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.api.ISmartCommentPreloadService;
import com.ss.android.ugc.aweme.ml.impl.comment.SmartCommentPreloadServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dm6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067430dm6 {
    public static final ISmartCommentPreloadService LIZ;

    static {
        ISmartCommentPreloadService iSmartCommentPreloadServiceLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISmartCommentPreloadService.class, false);
        if (serviceFromMap != null) {
            iSmartCommentPreloadServiceLIZIZ = (ISmartCommentPreloadService) serviceFromMap;
        } else {
            iSmartCommentPreloadServiceLIZIZ = SmartCommentPreloadServiceImpl.LIZIZ();
        }
        Intrinsics.checkNotNullExpressionValue(iSmartCommentPreloadServiceLIZIZ, "getService(...)");
        LIZ = iSmartCommentPreloadServiceLIZIZ;
    }
}
