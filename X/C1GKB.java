package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.plantform.permission.model.BaseCheckException;
import com.bytedance.android.live.liveinteract.plantform.permission.model.LinkCheckResult;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GKB, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GKB implements InterfaceC315720CJb<LinkCheckResult>, InterfaceC315710CJa<LinkCheckResult> {
    public final C1GKC LIZ;
    public final InterfaceC315720CJb<LinkCheckResult> LIZIZ;
    public InterfaceC315710CJa<LinkCheckResult> LIZJ;

    @Override // X.InterfaceC315710CJa
    public final void LIZ(BaseCheckException exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = this.LIZJ;
        if (interfaceC315710CJa == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            interfaceC315710CJa = null;
        }
        interfaceC315710CJa.LIZ(exception);
    }

    @Override // X.InterfaceC315720CJb
    public final void LIZIZ(InterfaceC315710CJa<LinkCheckResult> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        this.LIZJ = consumer;
        InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb = this.LIZIZ;
        if (interfaceC315720CJb != null) {
            interfaceC315720CJb.LIZIZ(this);
        } else {
            onResult(null);
        }
    }

    @Override // X.InterfaceC315710CJa
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final void onResult(LinkCheckResult linkCheckResult) {
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa = null;
        if (((Number) C0Q6Z.LJ.getValue(null, C0Q6Z.LIZ[3])).intValue() == 0) {
            InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa2 = this.LIZJ;
            if (interfaceC315710CJa2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("consumer");
                interfaceC315710CJa2 = null;
            }
            interfaceC315710CJa2.onResult(null);
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11ae23);
        InterfaceC315710CJa<LinkCheckResult> interfaceC315710CJa3 = this.LIZJ;
        if (interfaceC315710CJa3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
        } else {
            interfaceC315710CJa = interfaceC315710CJa3;
        }
        C1GKC c1gkc = this.LIZ;
        interfaceC315710CJa.LIZ(new BaseCheckException(c1gkc.LIZIZ, c1gkc.LIZ, BaseCheckException.CheckType.DeviceSupported, "device not support link"));
    }

    public C1GKB(C1GKC createConfig, InterfaceC315720CJb<LinkCheckResult> interfaceC315720CJb) {
        Intrinsics.checkNotNullParameter(createConfig, "createConfig");
        this.LIZ = createConfig;
        this.LIZIZ = interfaceC315720CJb;
    }
}
