package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571470MMs extends C571480MMt {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571470MMs(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C571480MMt, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 86) {
            return C571480MMt.LJIILJJIL(eachMsg);
        }
        return false;
    }

    @Override // X.C571480MMt, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100036)) {
            return new C571410MMm(injectionAware, this);
        }
        return super.LJI(injectionAware);
    }
}
