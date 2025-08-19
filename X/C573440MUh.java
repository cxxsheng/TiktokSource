package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573440MUh extends C577040MdP<ShareFansCouponContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573440MUh(Message msg) {
        super(msg, null);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        ShareFansCouponContent shareFansCouponContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 80 && (shareFansCouponContent = (ShareFansCouponContent) CommonExtKt.LJJJZ(eachMsg, ShareFansCouponContent.class, true)) != null) {
            return shareFansCouponContent.isValidCoupon();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C573450MUi(injectionAware, this);
        }
        return LJFF(injectionAware);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573440MUh(Message msg, ShareFansCouponContent shareFansCouponContent) {
        super(msg, shareFansCouponContent);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }
}
