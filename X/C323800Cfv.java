package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.elements.CouponButtonElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cfv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323800Cfv extends RelativeLayout implements ActionHubAccessor {
    public InterfaceC319430CXi a;
    public CouponButtonElement b;
    public final TextWithOneIconElementView c;
    public final RelativeLayout d;
    public final FrameLayout e;
    public final TextElementView f;
    public final SimpleDraweeView g;
    public final View h;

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
        return this.b;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.ba.ele.CouponButtonElementViewV2", "com_bytedance_android_shopping_anchorv4_voavhs_base_elements_CouponButtonElementViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C323800Cfv(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = null;
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0ce5, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextWithOneIconElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.avt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (TextElementView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.as1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.asn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.shopping.anchorv4.dto.elements.CouponButtonElement r9) {
        /*
            r8 = this;
            r8.b = r9
            if (r9 != 0) goto L5
            return
        L5:
            com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement r3 = r9.getPrefix()
            r4 = 0
            r5 = 0
            r1 = 8
            if (r3 == 0) goto Le9
            com.bytedance.android.shopping.anchorv4.dto.elements.TextElement r0 = r3.getContent()
            if (r0 == 0) goto Le6
            java.lang.String r0 = r0.getText()
        L19:
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 != 0) goto L25
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r0 = r3.getIcon()
            if (r0 == 0) goto Le9
        L25:
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r2 = r8.c
            r7 = 14
            r6 = r4
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView.LIZ(r2, r3, r4, r5, r6, r7)
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r0 = r8.c
            r0.setVisibility(r5)
            android.view.View r0 = r8.h
            r0.setVisibility(r5)
            android.view.View r3 = r8.h
            java.lang.String r2 = r9.getDividerColor()
            java.lang.String r0 = "#33FE2C55"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            int r0 = X.C04WG.LIZ(r0, r2)
            r3.setBackgroundColor(r0)
        L4a:
            com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement r2 = r9.getSuffix()
            if (r2 == 0) goto Ldb
            com.bytedance.android.shopping.anchorv4.dto.elements.TextElement r0 = r2.getContent()
            if (r0 == 0) goto Ld9
            java.lang.String r0 = r0.getText()
        L5a:
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 != 0) goto L66
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r0 = r2.getIcon()
            if (r0 == 0) goto Ldb
        L66:
            com.bytedance.android.shopping.anchorv4.dto.elements.TextElement r0 = r2.getContent()
            if (r0 == 0) goto Ld7
            java.lang.String r0 = r0.getText()
        L70:
            boolean r0 = com.bytedance.android.ec.core.utils.StringUtilsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L84
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView r1 = r8.f
            com.bytedance.android.shopping.anchorv4.dto.elements.TextElement r0 = r2.getContent()
            r1.LJIJJ(r0)
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView r0 = r8.f
            r0.setVisibility(r5)
        L84:
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r0 = r2.getIcon()
            if (r0 == 0) goto L98
            com.facebook.drawee.view.SimpleDraweeView r1 = r8.g
            com.bytedance.android.shopping.anchorv4.dto.base.ImageModel r0 = r2.getIcon()
            com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt.LIZLLL(r1, r0, r4)
            com.facebook.drawee.view.SimpleDraweeView r0 = r8.g
            r0.setVisibility(r5)
        L98:
            android.widget.RelativeLayout r1 = r8.d
            com.bytedance.android.shopping.anchorv4.dto.base.Background r0 = r2.getBackground()
            com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt.LJIIIZ(r1, r0)
            android.widget.FrameLayout r1 = r8.e
            com.bytedance.android.shopping.anchorv4.dto.base.Background r0 = r2.getBackground()
            if (r0 == 0) goto Lad
            java.lang.String r4 = r0.getBackgroundColor()
        Lad:
            int r0 = X.C04WG.LIZ(r5, r4)
            r1.setBackgroundColor(r0)
        Lb4:
            android.widget.RelativeLayout r1 = r8.d
            X.0Cfw r0 = new X.0Cfw
            r0.<init>()
            r1.addOnLayoutChangeListener(r0)
            r8.invalidate()
            kotlin.jvm.internal.ALambdaS891S0100000_7 r1 = new kotlin.jvm.internal.ALambdaS891S0100000_7
            r0 = 220(0xdc, float:3.08E-43)
            r1.<init>(r9, r0)
            android.graphics.drawable.Drawable r0 = com.bytedance.commerce.base.drawable.DrawableDslKt.shapeDrawable(r1)
            r8.setBackground(r0)
            com.bytedance.android.shopping.anchorv4.dto.base.Action r0 = r9.getAction()
            com.bytedance.android.shopping.anchorv4.voavhs.base.design.ActionHubAccessor.DefaultImpls.LIZ(r8, r8, r0)
            return
        Ld7:
            r0 = r4
            goto L70
        Ld9:
            r0 = r4
            goto L5a
        Ldb:
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView r0 = r8.f
            r0.setVisibility(r1)
            com.facebook.drawee.view.SimpleDraweeView r0 = r8.g
            r0.setVisibility(r1)
            goto Lb4
        Le6:
            r0 = r4
            goto L19
        Le9:
            com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextWithOneIconElementView r0 = r8.c
            r0.setVisibility(r1)
            android.view.View r0 = r8.h
            r0.setVisibility(r1)
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C323800Cfv.LIZ(com.bytedance.android.shopping.anchorv4.dto.elements.CouponButtonElement):void");
    }
}
