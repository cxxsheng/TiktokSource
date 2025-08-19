package X;

import X.C355810DqS;
import X.InterfaceC355000Dp9;
import X.InterfaceC355460Dpt;
import X.InterfaceC355890Dqa;
import X.InterfaceC356160Dr1;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.CheckOrderTriggerOrigin;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.CheckStatus;
import com.bytedance.android.shopping.abscontainer.commonbiz.constant.track.TradeCheckPoint$Node;
import com.bytedance.android.shopping.abscontainer.commonbiz.helper.OrderLoadingHelper;
import com.bytedance.android.shopping.abscontainer.commonbiz.module.CheckPayStatusModule$check$1;
import com.bytedance.android.shopping.skubuy.constant.PayType;
import com.bytedance.android.shopping.skubuy.constant.TTPayCode;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C355020DpB<STATE extends InterfaceC355460Dpt & InterfaceC355000Dp9 & InterfaceC355890Dqa, PROPS extends C355810DqS & InterfaceC356160Dr1> extends AbstractC356710Dru<STATE, PROPS> {
    public final String LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public final List<String> LJ;
    public final List<Integer> LJFF;

    @Override // X.AbstractC356710Dru
    public final String LJII() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC356710Dru
    public final void LJIJ() {
        ((InterfaceC355460Dpt) this.LIZ.LIZ).LJIJI().LIZ(new InterfaceC356900DsD(this) { // from class: X.0DqI
            public final /* synthetic */ C355020DpB<STATE, PROPS> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC356900DsD
            public final void onChanged(Object obj) {
                Object obj2;
                C356040Dqp c356040Dqp = (C356040Dqp) obj;
                if (c356040Dqp != null) {
                    if (c356040Dqp.LIZIZ) {
                        obj2 = null;
                    } else {
                        c356040Dqp.LIZIZ = true;
                        obj2 = c356040Dqp.LIZ;
                    }
                    CheckOrderTriggerOrigin checkOrderTriggerOrigin = (CheckOrderTriggerOrigin) obj2;
                    if (checkOrderTriggerOrigin != null) {
                        this.LIZ.LJIJJLI(checkOrderTriggerOrigin);
                    }
                }
            }
        });
    }

    @Override // X.AbstractC356710Dru
    public final void LJIIZILJ() {
        C355440Dpr c355440DprLJJI = ((InterfaceC355460Dpt) this.LIZ.LIZ).LJJI();
        boolean z = false;
        if (!this.LIZJ && c355440DprLJJI != null && c355440DprLJJI.LJFF) {
            Integer num = c355440DprLJJI.LIZJ;
            int rawValue = PayType.ALIPAY.getRawValue();
            if (num != null && num.intValue() == rawValue) {
                this.LIZJ = true;
                return;
            }
        }
        C355440Dpr c355440DprLJJI2 = ((InterfaceC355460Dpt) this.LIZ.LIZ).LJJI();
        if (c355440DprLJJI2 != null) {
            z = c355440DprLJJI2.LJ;
        }
        if (((InterfaceC355460Dpt) this.LIZ.LIZ).LIZJ() == CheckStatus.TTPAY && z) {
            LJIJJLI(CheckOrderTriggerOrigin.PAGE_VISIBLE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C355020DpB(C355550Dq2<STATE, PROPS> containerContext) {
        super(containerContext);
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        this.LIZIZ = "CheckPayStatusModule";
        this.LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"a1.b2298.c0.d0", "a1.b4943.c0.d0", "a1.b31.c0.d0", "a1.b32.c0.d0", "a1.b6871.c0.d0"});
        this.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(TTPayCode.TT_CJ_PAY_ANTI_FRAUD_CANCELED.getRawValue()), Integer.valueOf(TTPayCode.NEW_BANK_CARD_SHARE_SUCCESS.getRawValue())});
    }

    public final void LJIJJLI(CheckOrderTriggerOrigin checkOrderTriggerOrigin) {
        ((InterfaceC355460Dpt) this.LIZ.LIZ).LJJ(CheckStatus.CHECKING);
        this.LIZ.LIZLLL.LIZ().LIZ("trade_checkpoint", MapsKt__MapsKt.mapOf(TuplesKt.to("type", TradeCheckPoint$Node.CHECK_ORDER_START.getRawValue()), TuplesKt.to("trigger_origin", checkOrderTriggerOrigin.getValue())));
        if (((InterfaceC355460Dpt) this.LIZ.LIZ).LJIJJ()) {
            C355550Dq2<STATE, PROPS> c355550Dq2 = this.LIZ;
            OrderLoadingHelper.LIZ(c355550Dq2.LJFF, Boolean.valueOf(((InterfaceC355460Dpt) c355550Dq2.LIZ).LJIJJ()), false, ((InterfaceC355460Dpt) this.LIZ.LIZ).LJIIJJI(), ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL());
        }
        ((InterfaceC355890Dqa) this.LIZ.LIZ).LJIIL().LIZJ(new C354970Dp6(true, false, true, true));
        ((InterfaceC355460Dpt) this.LIZ.LIZ).LJI().LIZJ(new AbstractC354730Doi() { // from class: X.0Don
        });
        this.LIZ.LIZLLL.LJI().LIZIZ(new CheckPayStatusModule$check$1(this, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(X.C355790DqQ r10) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C355020DpB.LJIL(X.0DqQ):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(boolean r9, X.C355790DqQ r10) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C355020DpB.LJJ(boolean, X.0DqQ):void");
    }
}
