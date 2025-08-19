package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.elements.CouponButtonElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cex, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323200Cex extends ConstraintLayout implements ActionHubAccessor {
    public InterfaceC319430CXi a;
    public final TextWithOneIconElementView b;
    public final TextWithOneIconElementView c;
    public final AppCompatImageView d;
    public final SimpleDraweeView e;
    public CouponButtonElement f;

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Action associatedAction() {
        return null;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final InterfaceC319430CXi actionHub() {
        return this.a;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final Object descriptionVO() {
        return this.f;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor
    public final void dispatchPossibleShow() {
        ActionHubAccessor.DefaultImpls.LIZIZ(this);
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

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.ele.CouponButtonElementView", "com_bytedance_android_shopping_anchorv4_voavhs_base_elements_CouponButtonElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323200Cex(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ce4, this, true);
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.at0), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.aso);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(com.bytedance.android.shopping.anchorv4.dto.elements.CouponButtonElement r10) {
        /*
            r9 = this;
            r9.f = r10
            if (r10 != 0) goto L5
            return
        L5:
            com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement r4 = r10.getPrefix()
            r5 = 0
            r2 = 8
            r6 = 0
            if (r4 == 0) goto L96
            com.bytedance.android.shopping.anchorv4.dto.elements.TextElement r0 = r4.getContent()
            if (r0 == 0) goto L94
            java.lang.String r0 = r0.getText()
        L19:
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 != 0) goto L25
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r0 = r4.getIcon()
            if (r0 == 0) goto L96
        L25:
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r3 = r9.b
            r8 = 14
            r7 = r5
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView.LIZ(r3, r4, r5, r6, r7, r8)
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r0 = r9.b
            r0.setVisibility(r6)
            androidx.appcompat.widget.AppCompatImageView r0 = r9.d
            r0.setVisibility(r6)
        L37:
            com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement r4 = r10.getSuffix()
            if (r4 == 0) goto L8e
            com.bytedance.android.shopping.anchorv4.dto.elements.TextElement r0 = r4.getContent()
            if (r0 == 0) goto L8c
            java.lang.String r0 = r0.getText()
        L47:
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 != 0) goto L53
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r0 = r4.getIcon()
            if (r0 == 0) goto L8e
        L53:
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r3 = r9.c
            r8 = 14
            r7 = r5
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView.LIZ(r3, r4, r5, r6, r7, r8)
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r0 = r9.c
            r0.setVisibility(r6)
        L60:
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r1 = r10.getTagHeaderIcon()
            if (r1 == 0) goto L86
            com.facebook.drawee.view.SimpleDraweeView r0 = r9.e
            com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt.LIZLLL(r0, r1, r5)
            com.facebook.drawee.view.SimpleDraweeView r0 = r9.e
            r0.setVisibility(r6)
        L70:
            kotlin.jvm.internal.ALambdaS891S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r0 = 217(0xd9, float:3.04E-43)
            r1.<init>(r10, r0)
            android.graphics.drawable.Drawable r0 = com.bytedance.commerce.base.drawable.DrawableDslKt.shapeDrawable(r1)
            r9.setBackground(r0)
            com.bytedance.android.shopping.anchorv4.dto.base.Action r0 = r10.getAction()
            com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor.DefaultImpls.LIZ(r9, r9, r0)
            return
        L86:
            com.facebook.drawee.view.SimpleDraweeView r0 = r9.e
            r0.setVisibility(r2)
            goto L70
        L8c:
            r0 = r5
            goto L47
        L8e:
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r0 = r9.c
            r0.setVisibility(r2)
            goto L60
        L94:
            r0 = r5
            goto L19
        L96:
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r0 = r9.b
            r0.setVisibility(r2)
            androidx.appcompat.widget.AppCompatImageView r0 = r9.d
            r0.setVisibility(r2)
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C323200Cex.D1(com.bytedance.android.shopping.anchorv4.dto.elements.CouponButtonElement):void");
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i, int i2) throws Resources.NotFoundException, NumberFormatException {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i3 = 0;
        setVisibility(0);
        if (View.MeasureSpec.getMode(i) == Integer.MIN_VALUE) {
            int size = View.MeasureSpec.getSize(i);
            super.onMeasure(0, i2);
            int measuredWidth = getMeasuredWidth();
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                i3 = marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            }
            if (measuredWidth + i3 > size) {
                setVisibility(4);
                return;
            }
            return;
        }
        super.onMeasure(i, i2);
    }
}
