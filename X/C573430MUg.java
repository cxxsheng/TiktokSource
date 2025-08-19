package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.coupon.model.ShareEnterPriseCouponContent;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C573430MUg extends C577040MdP<ShareEnterPriseCouponContent> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C573430MUg(Message msg) {
        super(msg);
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.C0MXR, X.InterfaceC573180MTh
    public final boolean LIZ(Message eachMsg) {
        ShareFansCouponContent shareFansCouponContent;
        Intrinsics.checkNotNullParameter(eachMsg, "eachMsg");
        if (eachMsg.getMsgType() == 94 && (shareFansCouponContent = (ShareFansCouponContent) CommonExtKt.LJJJZ(eachMsg, ShareEnterPriseCouponContent.class, true)) != null) {
            return shareFansCouponContent.isValidCoupon();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx
    public final CellInteract LJI(InjectionAware injectionAware) {
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        if (C1731250v2m.LIZIZ(this.LIZ.getMsgType())) {
            return new C573450MUi(injectionAware, new C573440MUh(this.LIZ, (ShareFansCouponContent) this.LIZIZ));
        }
        return LJFF(injectionAware);
    }
}
