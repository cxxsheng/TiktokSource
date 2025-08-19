package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.model.TextPushGuideContent;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImReplyFriendsPushExp;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1704710uLy extends C577040MdP<TextPushGuideContent> {
    @Override // X.C577040MdP, X.C0MXR, X.InterfaceC1702790uIs
    public final boolean LIZIZ() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final int LJIIIIZZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1704710uLy(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if ((C581150Mk2.LIZ || (ImReplyFriendsPushExp.LIZ & 2) == 0) && eachMsg.getMsgType() == 9989) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(100056)) {
            return new C0MXH(injectionAware, this);
        }
        return LJFF(injectionAware);
    }
}
