package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betasignupbutton;

import X.C19638411lj;
import com.bytedance.android.gamecp.base.gamedetail.BetaApplyStage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public /* synthetic */ class NewBetaSignUpWidget$onUpdate$1 extends FunctionReferenceImpl implements Function1<C19638411lj, BetaApplyStage> {
    public static final NewBetaSignUpWidget$onUpdate$1 INSTANCE = new NewBetaSignUpWidget$onUpdate$1();

    public NewBetaSignUpWidget$onUpdate$1() {
        super(1, C19638411lj.class, "getBetaApplyStage", "getBetaApplyStage()Lcom/bytedance/android/gamecp/base/gamedetail/BetaApplyStage;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final BetaApplyStage invoke(C19638411lj p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        if (!p0.LJFF) {
            return BetaApplyStage.UN_SUPPORT;
        }
        if (p0.LIZIZ) {
            return BetaApplyStage.SIGN_UP_FINISH;
        }
        return BetaApplyStage.NOT_SIGNED_UP;
    }
}
