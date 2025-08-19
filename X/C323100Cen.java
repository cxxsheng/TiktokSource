package X;

import X.C04WG;
import X.C357840Dtj;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.elements.KolReviewElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.KolReviewElementView$renderAsWholeMode$2;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.KolReviewStyle;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.MediaBoxElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt;
import com.bytedance.commerce.base.drawable.DrawableDslKt;
import com.bytedance.commerce.base.drawable.IGradientDrawable;
import com.bytedance.commerce.base.drawable.model.Corners;
import com.bytedance.commerce.base.drawable.model.Stroke;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cen, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323100Cen extends FrameLayout implements ActionHubAccessor {
    public InterfaceC319430CXi a;
    public final C337460D4r b;
    public KolReviewElement c;

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        KolReviewElement kolReviewElement = this.c;
        if (kolReviewElement != null) {
            return kolReviewElement.getAction();
        }
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final String getOnLimitClickBindKey(Action action) {
        return ActionHubAccessor.DefaultImpls.LIZJ(action);
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public void setActionHub(InterfaceC319430CXi hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
        this.a = hub;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323100Cen(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
        this.b = new C337460D4r(this);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.b.LJ(canvas);
        super.draw(canvas);
        this.b.LIZLLL(canvas);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.ele.KolReviewElementView", "com_bytedance_android_shopping_anchorv4_voavhs_base_elements_KolReviewElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZIZ(SimpleDraweeView simpleDraweeView, int i) {
        if (i != 0) {
            if (i == 1) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.leftMargin = C357840Dtj.LIZIZ(10);
                layoutParams.topMargin = C357840Dtj.LIZIZ(10);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams);
                return;
            }
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(simpleDraweeView, layoutParams2);
    }

    public final void LIZ(KolReviewElement kolReviewElement, ViewGroup.LayoutParams layoutParams) {
        int i = 8;
        if (kolReviewElement == null) {
            setVisibility(8);
            return;
        }
        this.c = kolReviewElement;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        long layoutStyle = kolReviewElement.getLayoutStyle();
        if (layoutStyle == KolReviewStyle.STYLE_SPLIT.getType()) {
            ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View view = companion.get(context).getView(R.layout.__res_0x7f0d0cd5, this, true);
            MediaBoxElementView mediaBoxElementView = (MediaBoxElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.atu);
            SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.atv);
            TextWithOneIconElementView textWithOneIconElementView = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.atq);
            TextWithOneIconElementView textWithOneIconElementView2 = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ats);
            TextWithOneIconElementView textWithOneIconElementView3 = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.atr);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.att);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
            if (layoutParams != null) {
                int i2 = layoutParams.width;
                layoutParams2 = new FrameLayout.LayoutParams(i2, i2);
            }
            MediaBoxElementView.LIZIZ(mediaBoxElementView, kolReviewElement.getImage(), layoutParams2, false, 4);
            Intrinsics.checkNotNull(simpleDraweeView);
            ImageExtensionsKt.LIZLLL(simpleDraweeView, kolReviewElement.getTypeIcon(), null);
            TextWithOneIconElementView.LIZ(textWithOneIconElementView, kolReviewElement.getFollowText(), null, false, null, 14);
            TextWithOneIconElementView.LIZ(textWithOneIconElementView2, kolReviewElement.getLikeCount(), null, false, null, 14);
            TextWithOneIconElementView.LIZ(textWithOneIconElementView3, kolReviewElement.getKolInfo(), null, false, null, 14);
            LIZIZ(simpleDraweeView, kolReviewElement.getTypeIconStyle());
            if (kolReviewElement.getHasMask()) {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        } else if (layoutStyle == KolReviewStyle.STYLE_WHOLE.getType()) {
            ShoppingAsyncInflater.Companion companion2 = ShoppingAsyncInflater.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            View view2 = companion2.get(context2).getView(R.layout.__res_0x7f0d0cd6, this, true);
            MediaBoxElementView mediaBoxElementView2 = (MediaBoxElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.atu);
            SimpleDraweeView simpleDraweeView2 = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.atv);
            TextElementView textElementView = (TextElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.atm);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.gw__res_0x7f0a30a5);
            TextWithOneIconElementView textWithOneIconElementView4 = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ats);
            TextWithOneIconElementView textWithOneIconElementView5 = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.atw);
            TextWithOneIconElementView textWithOneIconElementView6 = (TextWithOneIconElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.atq);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.att);
            MediaBoxElementView.LIZIZ(mediaBoxElementView2, kolReviewElement.getImage(), null, false, 6);
            Intrinsics.checkNotNull(simpleDraweeView2);
            ImageExtensionsKt.LIZLLL(simpleDraweeView2, kolReviewElement.getTypeIcon(), null);
            textElementView.LJIJJ(kolReviewElement.getReviewContent());
            TextWithOneIconElementView.LIZ(textWithOneIconElementView4, kolReviewElement.getLikeCount(), null, false, null, 14);
            TextWithOneIconElementView.LIZ(textWithOneIconElementView5, kolReviewElement.getKolInfo(), null, false, null, 14);
            TextWithOneIconElementView.LIZ(textWithOneIconElementView6, kolReviewElement.getFollowText(), null, false, null, 14);
            LIZIZ(simpleDraweeView2, kolReviewElement.getTypeIconStyle());
            if (kolReviewElement.getHasMask()) {
                i = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(i);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(DrawableDslKt.shapeDrawable((KolReviewElementView$renderAsWholeMode$2) new Function1<IGradientDrawable, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.KolReviewElementView$renderAsWholeMode$2
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IGradientDrawable iGradientDrawable) {
                    IGradientDrawable shapeDrawable = iGradientDrawable;
                    Intrinsics.checkNotNullParameter(shapeDrawable, "$this$shapeDrawable");
                    shapeDrawable.stroke((AnonymousClass1) new Function1<Stroke, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.KolReviewElementView$renderAsWholeMode$2.1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Stroke stroke) {
                            Stroke stroke2 = stroke;
                            Intrinsics.checkNotNullParameter(stroke2, "$this$stroke");
                            stroke2.setWidth(C357840Dtj.LIZIZ(1));
                            stroke2.setColor(C04WG.LIZ(0, "#F6F7FB"));
                            return Unit.INSTANCE;
                        }
                    });
                    final int i3 = 8;
                    shapeDrawable.corners(new Function1<Corners, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.base.elements.KolReviewElementView$renderAsWholeMode$2.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Corners corners) {
                            Corners corners2 = corners;
                            Intrinsics.checkNotNullParameter(corners2, "$this$corners");
                            corners2.setTopLeft(C357840Dtj.LIZIZ(Integer.valueOf(i3)));
                            corners2.setTopRight(C357840Dtj.LIZIZ(Integer.valueOf(i3)));
                            corners2.setBottomLeft(C357840Dtj.LIZIZ(Integer.valueOf(i3)));
                            corners2.setBottomRight(C357840Dtj.LIZIZ(Integer.valueOf(i3)));
                            return Unit.INSTANCE;
                        }
                    });
                    return Unit.INSTANCE;
                }
            }));
        } else {
            setVisibility(8);
        }
        ActionHubAccessor.DefaultImpls.LIZ(this, this, kolReviewElement.getAction());
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b.LIZJ(i, i2);
    }
}
