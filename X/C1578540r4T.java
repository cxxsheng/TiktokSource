package X;

import com.bytedance.android.livesdk.revenue.condition.RevConditionType;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.condition.base.ConditionConstant$ConditionType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578540r4T implements InterfaceC1605860rmX, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1605860rmX
    public final void bA0(RevConditionType condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        RxBus rxBusLIZJ = RxBus.LIZJ();
        if (C0UIH.LIZ[condition.ordinal()] == 1) {
            rxBusLIZJ.LIZ(new C1683206bj(ConditionConstant$ConditionType.SHOW_GIFT_EFFECT));
            return;
        }
        throw new NoWhenBranchMatchedException();
    }
}
