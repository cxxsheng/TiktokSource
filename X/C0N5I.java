package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ECCommonCard;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import defpackage.v2;
import java.util.Timer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N5I, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N5I extends FrameLayout {
    public final SimpleDraweeView a;
    public final C0DYE b;
    public final C1109504Fm c;
    public final LinearLayout d;
    public Timer e;
    public Timer f;
    public ECCommonCard g;
    public int h;

    public C0N5I() {
        throw null;
    }

    public final Timer getDelayHandle() {
        return this.e;
    }

    public final Timer getIntervalHandle() {
        return this.f;
    }

    public final ECCommonCard getItem() {
        return this.g;
    }

    public final int getItemLoopTimes() {
        return this.h;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LIZ();
    }

    public final void LIZ() {
        Timer timer = this.e;
        if (timer != null) {
            timer.cancel();
        }
        Timer timer2 = this.f;
        if (timer2 != null) {
            timer2.cancel();
        }
        this.e = null;
        this.f = null;
        this.d.setVisibility(0);
        this.c.setVisibility(8);
        LinearLayout view = this.d;
        Intrinsics.checkNotNullParameter(view, "view");
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        C1109504Fm view2 = this.c;
        Intrinsics.checkNotNullParameter(view2, "view");
        view2.setScaleX(1.0f);
        view2.setScaleY(1.0f);
    }

    public final void setDelayHandle(Timer timer) {
        this.e = timer;
    }

    public final void setIntervalHandle(Timer timer) {
        this.f = timer;
    }

    public final void setItem(ECCommonCard eCCommonCard) {
        this.g = eCCommonCard;
    }

    public final void setItemLoopTimes(int i) {
        this.h = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.cha1.cardview.leg8.pits41.ChannelCardViewNew41$ContentContainer", "com_bytedance_android_shopping_mall_homepage_card_headercard_channel_cardview_legou_pits41_ChannelCardViewNew41$ContentContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N5I(C0N5H c0n5h, Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.a = simpleDraweeView;
        C0DYE c0dye = new C0DYE(context);
        this.b = c0dye;
        C1109504Fm c1109504Fm = new C1109504Fm(context);
        this.c = c1109504Fm;
        LinearLayout linearLayout = new LinearLayout(context);
        this.d = linearLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-2, -2));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        linearLayout.addView(simpleDraweeView, new FrameLayout.LayoutParams(c0n5h.c, c0n5h.d));
        ECDensityUtil.INSTANCE.getClass();
        linearLayout.addView(c0dye, new FrameLayout.LayoutParams(-2, ECDensityUtil.LIZJ(18, context, true)));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        addView(linearLayout, layoutParams);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        addView(c1109504Fm, layoutParams2);
    }
}
