package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.dynamic.model.IMDynamicCardContent;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.dynamic.model.IMDynamicContainerType;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703790uKU extends C577040MdP<IMDynamicCardContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703790uKU(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C1703520uK3(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        IMDynamicCardContent iMDynamicCardContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 100 && (iMDynamicCardContent = (IMDynamicCardContent) CommonExtKt.LJJJZ(eachMsg, IMDynamicCardContent.class, true)) != null && IMDynamicContainerType.INSTANCE.isLive(iMDynamicCardContent.getContainerType())) {
            return true;
        }
        return false;
    }
}
