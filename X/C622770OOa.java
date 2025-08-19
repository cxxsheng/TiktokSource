package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionCardTickManager;
import com.bytedance.android.livesdk.livecommerce.promotion.card.view.CountDownView;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.common.TickListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OOa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622770OOa extends FrameLayout implements C0OQD {
    public final InterfaceC622650ONo a;
    public final LivePromotionCardArgsV2 b;
    public C622960OOt c;
    public final C622820OOf d;

    @Override // X.C0OQD
    public String getCurrentContentDescription() {
        return "";
    }

    public String getType() {
        return "seckill_bar_widget";
    }

    @Override // X.C0OQD
    public final void release() {
        IPromotionCardTickManager iPromotionCardTickManagerTickManager = this.b.getContainerHandler().tickManager();
        if (iPromotionCardTickManagerTickManager == null) {
            iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
        }
        iPromotionCardTickManagerTickManager.unRegisterTickListener(this.d);
        this.c = null;
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        super.onViewRemoved(view);
        release();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro17.car6.inf7.w.ECSeckillBarWidget", "com_bytedance_android_livesdk_livecommerce_promotion_cardV2_info_widget_ECSeckillBarWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0OOf] */
    public C622770OOa(Context context, InterfaceC622650ONo interfaceC622650ONo, LivePromotionCardArgsV2 argument) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(argument, "argument");
        this.a = interfaceC622650ONo;
        this.b = argument;
        addView(ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d3493, this, false));
        this.d = new TickListener() { // from class: X.0OOf
            @Override // com.bytedance.android.shopping.api.common.TickListener
            public final boolean onTick(long j) {
                C0OK8 c0ok8LIZ;
                long jLongValue;
                Long lLJ;
                C622960OOt c622960OOt = this.a.c;
                if (c622960OOt == null || (c0ok8LIZ = c622960OOt.LIZ()) == null) {
                    return false;
                }
                C622770OOa c622770OOa = this.a;
                InterfaceC622650ONo interfaceC622650ONo2 = c622770OOa.a;
                if (interfaceC622650ONo2 != null && (lLJ = interfaceC622650ONo2.LJ(c0ok8LIZ.LIZJ(), c0ok8LIZ.LIZ(), false, false)) != null) {
                    jLongValue = lLJ.longValue();
                } else {
                    jLongValue = 0;
                }
                long j2 = jLongValue - j;
                CountDownView countDownView = (CountDownView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c622770OOa, R.id.dpi);
                if (j2 > 0) {
                    Intrinsics.checkNotNull(countDownView);
                    countDownView.setVisibility(0);
                    countDownView.LIZ(j2);
                    return true;
                }
                Intrinsics.checkNotNull(countDownView);
                countDownView.setVisibility(4);
                IPromotionCardTickManager iPromotionCardTickManagerTickManager = c622770OOa.b.getContainerHandler().tickManager();
                if (iPromotionCardTickManagerTickManager == null) {
                    iPromotionCardTickManagerTickManager = C622590ONi.LIZ;
                }
                iPromotionCardTickManagerTickManager.unRegisterTickListener(c622770OOa.d);
                return true;
            }
        };
    }
}
