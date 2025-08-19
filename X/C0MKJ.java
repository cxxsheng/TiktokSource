package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKJ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MKJ extends C0MK8 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKJ(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MK8, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 20) {
            return C0MK8.LJIILJJIL(eachMsg);
        }
        return false;
    }

    @Override // X.C0MK8, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100041)) {
            return new C570600MJj(injectionAware, this);
        }
        return super.LJI(injectionAware);
    }
}
