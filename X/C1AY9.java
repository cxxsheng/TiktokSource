package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AY9, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AY9 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public C1AY9(String orderNo, String bindCardBizNo, String activityId, String promotionBizCode, String groupNo) {
        Intrinsics.checkNotNullParameter(orderNo, "orderNo");
        Intrinsics.checkNotNullParameter(bindCardBizNo, "bindCardBizNo");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(promotionBizCode, "promotionBizCode");
        Intrinsics.checkNotNullParameter(groupNo, "groupNo");
        this.LIZ = orderNo;
        this.LIZIZ = bindCardBizNo;
        this.LIZJ = activityId;
        this.LIZLLL = promotionBizCode;
        this.LJ = groupNo;
    }
}
