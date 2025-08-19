package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CollectCardContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUO, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MUO extends C577040MdP<CollectCardContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MUO(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100031)) {
            return new C0MVL(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        BaseContent baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, CollectCardContent.class, false);
        if (eachMsg.getMsgType() != 142 || baseContent == null || baseContent.getType() != 14202) {
            return false;
        }
        return true;
    }
}
