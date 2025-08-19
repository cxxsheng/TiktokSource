package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.live.profit.privilege.model.paygrade.PayGrade;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PayGradeChange extends GiftRepoAction {
    public final PayGrade payGrade;

    public final PayGrade getPayGrade() {
        return this.payGrade;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayGradeChange(PayGrade payGrade) {
        super("PayGradeChange");
        Intrinsics.checkNotNullParameter(payGrade, "payGrade");
        this.payGrade = payGrade;
    }
}
