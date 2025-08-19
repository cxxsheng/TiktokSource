package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.utils.MsgExtKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C579170Mgq extends C577040MdP<TextContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C579170Mgq(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(775)) {
            return new C579180Mgr(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (MsgExtKt.LIZIZ(eachMsg) || (baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, TextContent.class, true)) == null || baseContent.getType() != 775) {
            return false;
        }
        return true;
    }
}
