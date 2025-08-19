package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MMg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571350MMg extends C571340MMf {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571350MMg(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C571340MMf, X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 25) {
            return C571340MMf.LJIILJJIL(eachMsg);
        }
        return false;
    }

    @Override // X.C571340MMf, com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C0MMY(injectionAware, this);
        }
        return super.LJI(injectionAware);
    }
}
