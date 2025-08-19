package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveMatrixInvitationContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MKA, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MKA extends C577040MdP<LiveMatrixInvitationContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MKA(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C570610MJk(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 119 && (baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, LiveMatrixInvitationContent.class, true)) != null && baseContent.getType() == 11900) {
            return true;
        }
        return false;
    }
}
