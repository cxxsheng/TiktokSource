package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FlamePetSynopsisContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uKZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703840uKZ extends C577040MdP<FlamePetSynopsisContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1703840uKZ(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C1703670uKI(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message msg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.getMsgType() != 146 || (baseContent = (BaseContent) C0K4F.LIZIZ(FlamePetSynopsisContent.class, msg.getContent())) == null || baseContent.getType() != 14601) {
            return false;
        }
        return true;
    }
}
