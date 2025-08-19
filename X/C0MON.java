package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator.OfficialIdentityInfoContent;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MON, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MON extends C577040MdP<OfficialIdentityInfoContent> {
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final int LJIIIIZZ() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0MON(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() != 103 || (baseContent = (BaseContent) CommonExtKt.LJJJZ(eachMsg, OfficialIdentityInfoContent.class, true)) == null || baseContent.getType() != 10303) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        OfficialIdentityInfoContent officialIdentityInfoContent = (OfficialIdentityInfoContent) CommonExtKt.LJJJZ(this.LIZ, OfficialIdentityInfoContent.class, true);
        if (officialIdentityInfoContent != null && Intrinsics.areEqual(officialIdentityInfoContent.getHighMerchant(), Boolean.TRUE)) {
            return new C0MOO(injectionAware, this);
        }
        if (C1731250v2m.LIZIZ(100006)) {
            return new C0MOM(injectionAware, this);
        }
        return LJFF(injectionAware);
    }
}
