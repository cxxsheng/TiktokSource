package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.ImXplanInteractiveStyleSetting;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.xplan.model.XPlanHandContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573640MVb extends C577040MdP<XPlanHandContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573640MVb(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100059)) {
            return new C573650MVc(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (C1736770vBg.LJIIJJI(eachMsg) && eachMsg.getMsgType() == 503) {
            return ((Boolean) ImXplanInteractiveStyleSetting.LIZ.getValue()).booleanValue();
        }
        return false;
    }
}
