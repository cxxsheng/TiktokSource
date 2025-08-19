package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCommentShareSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MNa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C571550MNa extends C577040MdP<CommentShareContent> {
    @Override // X.C577040MdP
    public final int LJIIIZ() {
        if (C0MNZ.LIZ(this.LIZ)) {
            return 1;
        }
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C571550MNa(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 105) {
            return ((Boolean) ImCommentShareSetting.LIZIZ.getValue()).booleanValue();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C0MNW(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C577040MdP
    public final List LJIIJ(BaseContent baseContent) {
        IMUrlModel coverUrl;
        CommentShareContent commentShareContent = (CommentShareContent) baseContent;
        if (commentShareContent != null && (coverUrl = commentShareContent.getCoverUrl()) != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(new C1746200vQt(coverUrl, null, null, null, null, false, false, null, null, false, null, null, 8190));
        }
        return null;
    }
}
