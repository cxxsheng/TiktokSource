package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GlE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345731GlE extends FrameLayout {
    public final AppCompatTextView a;
    public final ECDraweeView b;
    public final ECDraweeView c;
    public int d;
    public String e;
    public InterfaceC2345951Gla f;
    public PromotionCategory g;
    public Boolean h;
    public final boolean i;
    public Function1<? super View, Unit> j;

    public final PromotionCategory getCurrentCategory() {
        return this.g;
    }

    public final void setDisableClickListener(Function1<? super View, Unit> function1) {
        this.j = function1;
    }

    public final void setTabRow(int i) {
        PromotionCategory promotionCategory = this.g;
        if (promotionCategory != null) {
            promotionCategory.setTabRow(i);
        }
    }

    public final void LIZ(boolean z) {
        if (!Intrinsics.areEqual(this.h, Boolean.valueOf(z))) {
            PromotionCategory promotionCategory = this.g;
            if (promotionCategory != null) {
                promotionCategory.setSelected(z);
            }
            this.h = Boolean.valueOf(z);
            LIZIZ(this.i, z);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.TopCategoryView", "com_bytedance_android_livesdk_livecommerce_iron_widgets_TopCategoryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r6) {
        /*
            r5 = this;
            int r0 = r5.d
            if (r0 != r6) goto L5
            return
        L5:
            r5.d = r6
            boolean r1 = r5.i
            java.lang.Boolean r0 = r5.h
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r5.LIZIZ(r1, r0)
            int r2 = r5.d
            boolean r1 = r5.i
            java.lang.Boolean r0 = r5.h
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            r5.LIZLLL(r2, r1, r0)
            androidx.appcompat.widget.AppCompatTextView r0 = r5.a
            android.view.ViewGroup$LayoutParams r4 = r0.getLayoutParams()
            X.1GlX r0 = X.C2345921GlX.LIZ
            int r1 = r5.d
            r0.getClass()
            r3 = 24
            r2 = 3
            r0 = 2
            if (r1 == r0) goto L76
            if (r1 == r2) goto L6d
            r0 = 4
            if (r1 == r0) goto L76
            r0 = 1104150528(0x41d00000, float:26.0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            int r0 = r0 + 2
        L45:
            r4.height = r0
            androidx.appcompat.widget.AppCompatTextView r0 = r5.a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r0, r4)
            android.view.ViewGroup$LayoutParams r1 = r5.getLayoutParams()
            int r0 = r5.d
            if (r0 != r2) goto L62
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
        L5c:
            r1.height = r0
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r5, r1)
            return
        L62:
            r0 = 42
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            goto L5c
        L6d:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            int r0 = com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt.LIZJ(r0)
            goto L45
        L76:
            r0 = -1
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2345731GlE.LIZJ(int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2345731GlE(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.i = true;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(42));
        C291470BNu.LIZJ(this, 17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        ECDraweeView eCDraweeView = new ECDraweeView(context, null, 0);
        eCDraweeView.setAdjustMode(33);
        eCDraweeView.setVisibility(8);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, layoutParams2);
        addView(eCDraweeView);
        this.b = eCDraweeView;
        ECDraweeView eCDraweeView2 = new ECDraweeView(context, null, 0);
        eCDraweeView2.setAdjustMode(33);
        eCDraweeView2.setVisibility(8);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView2, layoutParams3);
        addView(eCDraweeView2);
        this.c = eCDraweeView2;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(26.0f)) + 2);
        layoutParams4.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, layoutParams4);
        appCompatTextView.setGravity(16);
        appCompatTextView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a4f));
        addView(appCompatTextView);
        this.a = appCompatTextView;
        LIZLLL(this.d, true, false);
        C0D23.LIZ.getClass();
        if (C0D23.LIZ().LJIIJ()) {
            C2346221Gm1.LIZIZ(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:233:0x040b A[PHI: r2
      0x040b: PHI (r2v30 java.lang.String) = (r2v25 java.lang.String), (r2v32 java.lang.String) binds: [B:232:0x0409, B:228:0x03f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0423 A[PHI: r2
      0x0423: PHI (r2v28 java.lang.String) = (r2v25 java.lang.String), (r2v30 java.lang.String), (r2v30 java.lang.String) binds: [B:232:0x0409, B:234:0x040f, B:236:0x0417] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:260:0x046e A[PHI: r2
      0x046e: PHI (r2v16 java.lang.String) = (r2v11 java.lang.String), (r2v18 java.lang.String) binds: [B:259:0x046c, B:255:0x045c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0486 A[PHI: r2
      0x0486: PHI (r2v14 java.lang.String) = (r2v11 java.lang.String), (r2v16 java.lang.String), (r2v16 java.lang.String) binds: [B:259:0x046c, B:261:0x0472, B:263:0x047a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04cc A[PHI: r2
      0x04cc: PHI (r2v7 java.lang.String) = (r2v2 java.lang.String), (r2v9 java.lang.String) binds: [B:285:0x04ca, B:281:0x04ba] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04e4 A[PHI: r2
      0x04e4: PHI (r2v5 java.lang.String) = (r2v2 java.lang.String), (r2v7 java.lang.String), (r2v7 java.lang.String) binds: [B:285:0x04ca, B:287:0x04d0, B:289:0x04d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 1278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2345731GlE.LIZIZ(boolean, boolean):void");
    }

    public final void LIZLLL(int i, boolean z, boolean z2) {
        C1CYK c1cyk;
        Integer numLIZLLL;
        C2345921GlX.LIZ.getClass();
        float fIntValue = 14.0f;
        Float fValueOf = Float.valueOf(14.0f);
        Float fValueOf2 = Float.valueOf(12.0f);
        if (i != 1) {
            if (i != 2) {
                if (i == 3 || i != 4) {
                    c1cyk = new C1CYK(UtilityKotlinExtentionsKt.LIZJ(fValueOf2), UtilityKotlinExtentionsKt.LIZJ(fValueOf2));
                } else {
                    c1cyk = new C1CYK(UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(10.0f)), UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(10.0f)));
                }
            } else {
                c1cyk = new C1CYK(UtilityKotlinExtentionsKt.LIZJ(fValueOf), UtilityKotlinExtentionsKt.LIZJ(fValueOf));
            }
        } else {
            c1cyk = new C1CYK(UtilityKotlinExtentionsKt.LIZJ(fValueOf2), UtilityKotlinExtentionsKt.LIZJ(Float.valueOf(15.0f)));
        }
        this.a.setPadding(c1cyk.LIZ, c1cyk.LIZIZ, c1cyk.LIZJ, c1cyk.LIZLLL);
        C0DU9.LJ(this.c, false, c1cyk.LIZ, c1cyk.LIZIZ, c1cyk.LIZJ, c1cyk.LIZLLL);
        AppCompatTextView appCompatTextView = this.a;
        InterfaceC2345951Gla interfaceC2345951Gla = this.f;
        if (interfaceC2345951Gla != null && (numLIZLLL = interfaceC2345951Gla.LIZLLL(z, z2)) != null) {
            fIntValue = numLIZLLL.intValue();
        } else if (i != 1) {
            if (i != 2 && i != 3 && i == 4) {
                if (z2) {
                    fIntValue = 16.0f;
                } else {
                    fIntValue = 13.0f;
                }
            } else {
                fIntValue = 12.0f;
            }
        }
        appCompatTextView.setTextSize(1, fIntValue);
    }
}
