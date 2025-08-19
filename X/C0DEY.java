package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.ViewFlipper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.widget.RoundedLinearLayout;
import com.bytedance.android.ec.model.response.anchorv3.PromotionLampStruct;
import com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.IInflowFeedCouponUrgeView;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DEY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DEY extends AbstractC339970DEi implements ICachedAsyncInflater.RecycledView {
    public final View A;
    public final ECViewFlipper B;
    public final ViewGroup C;
    public IInflowFeedCouponUrgeView D;
    public final int E;
    public ViewFlipper n;
    public ECViewFlipper o;
    public final FrameLayout p;
    public List<? extends View> q;
    public List<PromotionLampStruct> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1482t;
    public final View u;
    public final View v;
    public boolean w;
    public final RoundedLinearLayout x;
    public final TextView y;
    public int z;

    @Override // X.AbstractC339970DEi
    public int getLayoutResId() {
        return R.layout.__res_0x7f0d34ee;
    }

    public final boolean getNeedShowProductAttention() {
        return this.w;
    }

    @Override // com.bytedance.android.ec.opt.asyncInflate.ICachedAsyncInflater.RecycledView
    public final void recycle() {
        ICachedAsyncInflater.RecycledView.DefaultImpls.recycle(this);
        this.f1482t = true;
    }

    @Override // X.AbstractC339970DEi
    public final void LIZJ() {
        FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
        Context context = getContext();
        feedProductEventTracker.getClass();
        FeedProductEventTracker.LJJIIJ(context, "click_inflow_similar_tab", "product_image", false);
    }

    public final void LIZLLL() {
        ViewGroup.LayoutParams layoutParams;
        ViewFlipper viewFlipper;
        ViewFlipper viewFlipper2 = this.n;
        if (viewFlipper2 != null && viewFlipper2.getVisibility() == 0 && (viewFlipper = this.n) != null) {
            viewFlipper.stopFlipping();
        }
        if (this.E != 0) {
            ECViewFlipper eCViewFlipper = this.B;
            if (eCViewFlipper != null) {
                eCViewFlipper.stopFlipping();
            }
            ECViewFlipper eCViewFlipper2 = this.B;
            if (eCViewFlipper2 != null) {
                eCViewFlipper2.setVisibility(8);
            }
            View view = this.A;
            if (view != null) {
                view.setVisibility(8);
            }
            RoundedLinearLayout roundedLinearLayout = this.x;
            if (roundedLinearLayout != null && (layoutParams = roundedLinearLayout.getLayoutParams()) != null) {
                layoutParams.width = -2;
                return;
            }
            return;
        }
        ECViewFlipper eCViewFlipper3 = this.o;
        if (eCViewFlipper3 == null) {
            return;
        }
        eCViewFlipper3.stopFlipping();
    }

    public final void setNeedShowProductAttention(boolean z) {
        this.w = z;
    }

    public final void setProductAttentionVisible(boolean z) {
        this.w = z;
        if (z) {
            this.p.setVisibility(8);
        }
    }

    @Override // X.AbstractC339970DEi, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.MainProductCardHeaderView", "com_bytedance_android_shopping_feed_widget_MainProductCardHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setInfoViewTransitionAlpha(float f) {
        if (f >= 0.0f && f <= 1.0f) {
            float f2 = 1 - f;
            this.p.setAlpha(f2);
            this.C.setAlpha(f2);
            if (!this.w) {
                View view = this.u;
                if (view != null) {
                    view.setAlpha(f2);
                }
                RoundedLinearLayout roundedLinearLayout = this.x;
                if (roundedLinearLayout != null) {
                    roundedLinearLayout.setAlpha(f2);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DEY(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        final AttributeSet attributeSet = null;
        final int i = 0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4n8_res_0x7f0ac6e3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.p = frameLayout;
        this.f1482t = true;
        this.u = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.urt);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qe_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.z = 13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e_g_res_0x7f0a269d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.C = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        RoundedLinearLayout roundedLinearLayout = (RoundedLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r9g);
        this.x = roundedLinearLayout;
        if (roundedLinearLayout != null) {
            roundedLinearLayout.setRadius(C357840Dtj.LIZIZ(13));
        }
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r9e);
        this.y = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r6f);
        ECViewFlipper eCViewFlipper = (ECViewFlipper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r9k);
        this.B = eCViewFlipper;
        if (C0DCA.LJIIIIZZ() != 0) {
            if (eCViewFlipper != null) {
                eCViewFlipper.setInfinity(false);
                eCViewFlipper.setNeedKeepLastView(false);
                eCViewFlipper.setEndCallback(new ALambdaS838S0100000_7(this, 583));
                eCViewFlipper.setViewFlipperAdapter(new ECViewFlipper.ECViewFlipperAdapter() { // from class: X.0DEF
                    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                    public final int getFlipperItemCount() {
                        List<PromotionLampStruct> list = this.r;
                        if (list != null) {
                            return list.size();
                        }
                        return 0;
                    }

                    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                    public final ECViewFlipper.ECViewFlipperHolder onCreateViewFlipperHolder(ViewGroup parent, int i2) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return new ECViewFlipper.ECViewFlipperHolder(new TextView(context, attributeSet, i));
                    }

                    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                    public final void onBindViewFlipperHolder(ECViewFlipper.ECViewFlipperHolder holder, int i2) {
                        PromotionLampStruct promotionLampStruct;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        List<PromotionLampStruct> list = this.r;
                        if (list != null && (promotionLampStruct = list.get(i2)) != null) {
                            C0DEY c0dey = this;
                            View view = holder.itemView;
                            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                            TextView textView = (TextView) view;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(promotionLampStruct.getUserName());
                            sb.append(' ');
                            sb.append(promotionLampStruct.getLampMessage());
                            textView.setText(StringBuilderCache.release(sb));
                            textView.setTextColor(-1);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new FrameLayout.LayoutParams(-1, C357840Dtj.LIZIZ(26)));
                            textView.setGravity(16);
                            textView.setTextSize(1, c0dey.z);
                            textView.setSingleLine();
                            textView.setIncludeFontPadding(false);
                        }
                    }
                });
            }
            frameLayout.setVisibility(8);
        } else {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).setMargins(C357840Dtj.LIZIZ(12), C357840Dtj.LIZIZ(12), 0, 0);
            if (!C337190D3q.LIZIZ() && !C337190D3q.LIZ()) {
                ViewFlipper viewFlipper = new ViewFlipper(context);
                C048J.LIZIZ(frameLayout, viewFlipper);
                this.n = viewFlipper;
            } else {
                ECViewFlipper eCViewFlipper2 = new ECViewFlipper(context, null, 0);
                eCViewFlipper2.setInfinity(false);
                eCViewFlipper2.setNeedKeepLastView(false);
                frameLayout.addView(eCViewFlipper2, new FrameLayout.LayoutParams(-1, C357840Dtj.LIZIZ(26)));
                this.o = eCViewFlipper2;
                eCViewFlipper2.setViewFlipperAdapter(new ECViewFlipper.ECViewFlipperAdapter() { // from class: X.0DEE
                    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                    public final int getFlipperItemCount() {
                        List<PromotionLampStruct> list = this.r;
                        if (list != null) {
                            return list.size();
                        }
                        return 0;
                    }

                    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                    public final void onBindViewFlipperHolder(ECViewFlipper.ECViewFlipperHolder holder, int i2) {
                        PromotionLampStruct promotionLampStruct;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        List<PromotionLampStruct> list = this.r;
                        if (list != null && (promotionLampStruct = list.get(i2)) != null) {
                            View view = holder.itemView;
                            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.shopping.feed.view.LampItemView");
                            ((C337780D5x) view).LIZ(promotionLampStruct);
                        }
                    }

                    @Override // com.bytedance.android.ui.base.widget.viewflipper.ECViewFlipper.ECViewFlipperAdapter
                    public final ECViewFlipper.ECViewFlipperHolder onCreateViewFlipperHolder(ViewGroup parent, int i2) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        return new ECViewFlipper.ECViewFlipperHolder(new C337780D5x(context));
                    }
                });
            }
        }
        this.E = C0DCA.LJIIIIZZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:292:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0443  */
    @Override // X.AbstractC339970DEi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C339910DEc r13, final kotlin.jvm.functions.Function3<? super android.view.View, ? super java.lang.String, ? super java.lang.String, kotlin.Unit> r14) {
        /*
            Method dump skipped, instructions count: 1113
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0DEY.LIZ(X.0DEc, kotlin.jvm.functions.Function3):void");
    }
}
