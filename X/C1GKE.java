package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.bytedance.android.live.liveinteract.plantform.permission.model.OperateType;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GKE, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GKE implements InterfaceC315730CJc, C1GKF {
    public final OperateType LIZ;
    public final int LIZIZ;

    @Override // X.C1GKF
    public final OperateType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.C1GKF
    public final int getLinkType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC315730CJc
    public final InterfaceC315720CJb<LinkCheckResult> LIZ(InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        return new InterfaceC315720CJb<LinkCheckResult>(this) { // from class: X.1GKD
            public final C1GKF LIZ;

            {
                Intrinsics.checkNotNullParameter(this, "createConfig");
                this.LIZ = this;
            }

            @Override // X.InterfaceC315720CJb
            public final void LIZIZ(InterfaceC315710CJa<LinkCheckResult> consumer) {
                Intrinsics.checkNotNullParameter(consumer, "consumer");
                if (LiveFlavorUtils.isDylite && !C0Q6Z.LIZIZ()) {
                    ToastUtil.centerToast(R.string.__res_0x7f119fc6);
                    consumer.LIZ(new BaseCheckException(this.LIZ.getLinkType(), this.LIZ.LIZIZ(), BaseCheckException.CheckType.AndroidPermission, "dylite not support link"));
                } else {
                    consumer.onResult(null);
                }
            }
        };
    }

    public C1GKE(OperateType operateType, int i) {
        Intrinsics.checkNotNullParameter(operateType, "operateType");
        this.LIZ = operateType;
        this.LIZIZ = i;
    }
}
