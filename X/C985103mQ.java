package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.following.service.FollowRelationServiceImpl;
import com.ss.android.ugc.aweme.profile.IFollowRelationService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C985103mQ {
    public static final IFollowRelationService LIZ;

    static {
        IFollowRelationService iFollowRelationServiceLJJIJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFollowRelationService.class, false);
        if (serviceFromMap != null) {
            iFollowRelationServiceLJJIJ = (IFollowRelationService) serviceFromMap;
        } else {
            iFollowRelationServiceLJJIJ = FollowRelationServiceImpl.LJJIJ();
        }
        Intrinsics.checkNotNullExpressionValue(iFollowRelationServiceLJJIJ, "getService(...)");
        LIZ = iFollowRelationServiceLJJIJ;
    }
}
