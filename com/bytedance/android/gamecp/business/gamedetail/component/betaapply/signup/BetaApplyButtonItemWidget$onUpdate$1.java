package com.bytedance.android.gamecp.business.gamedetail.component.betaapply.signup;

import X.C19638311li;
import com.bytedance.android.gamecp.base.gamedetail.BetaApplyStage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public /* synthetic */ class BetaApplyButtonItemWidget$onUpdate$1 extends FunctionReferenceImpl implements Function1<C19638311li, BetaApplyStage> {
    public static final BetaApplyButtonItemWidget$onUpdate$1 INSTANCE = new BetaApplyButtonItemWidget$onUpdate$1();

    public BetaApplyButtonItemWidget$onUpdate$1() {
        super(1, C19638311li.class, "getBetaApplyStage", "getBetaApplyStage()Lcom/bytedance/android/gamecp/base/gamedetail/BetaApplyStage;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final BetaApplyStage invoke(C19638311li p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (!p0.LJ) {
            return BetaApplyStage.UN_SUPPORT;
        }
        if (p0.LIZIZ) {
            return BetaApplyStage.SIGN_UP_FINISH;
        }
        return BetaApplyStage.NOT_SIGNED_UP;
    }
}
