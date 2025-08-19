package Y;

import X.C1114904Ho;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.category.ui.PreviewCategoryDialog;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.chatroom.LivePlayFragment;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedBottomActivityBarPresenter;
import com.ss.android.ugc.aweme.ad.feed.bottombar.presenter.FeedSearchAfterPushingPresenter;
import com.ss.android.ugc.aweme.enterprise.shop.EnterpriseShopActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskDeepCleanActivity;
import com.ss.android.ugc.aweme.setting.ui.DiskManagerActivity;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public class AUListenerS209S0200000_2 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onAnimationUpdate$1(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator valueAnimator) {
        ((LivePlayFragment) aUListenerS209S0200000_2.l0).lambda$resizeVideoAreaWhenSpiltAreaShowOrDismiss$73((ViewGroup.MarginLayoutParams) aUListenerS209S0200000_2.l1, valueAnimator);
    }

    public static final void onAnimationUpdate$2(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator valueAnimator) {
        ((LivePlayFragment) aUListenerS209S0200000_2.l0).lambda$resizeVideoAreaWhenSpiltAreaShowOrDismiss$74((ViewGroup.MarginLayoutParams) aUListenerS209S0200000_2.l1, valueAnimator);
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
            case 3:
                onAnimationUpdate$3(this, valueAnimator);
                break;
            case 4:
                onAnimationUpdate$4(this, valueAnimator);
                break;
            case 5:
                onAnimationUpdate$5(this, valueAnimator);
                break;
            case 6:
                onAnimationUpdate$6(this, valueAnimator);
                break;
            case 7:
                onAnimationUpdate$7(this, valueAnimator);
                break;
            case 8:
                onAnimationUpdate$8(this, valueAnimator);
                break;
            case 9:
                onAnimationUpdate$9(this, valueAnimator);
                break;
            case 10:
                onAnimationUpdate$10(this, valueAnimator);
                break;
            case 11:
                onAnimationUpdate$11(this, valueAnimator);
                break;
            case 12:
                onAnimationUpdate$12(this, valueAnimator);
                break;
            case 13:
                onAnimationUpdate$13(this, valueAnimator);
                break;
            case 14:
                onAnimationUpdate$14(this, valueAnimator);
                break;
            case 15:
                onAnimationUpdate$15(this, valueAnimator);
                break;
            case 16:
                onAnimationUpdate$16(this, valueAnimator);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onAnimationUpdate$17(this, valueAnimator);
                break;
            case 18:
                onAnimationUpdate$18(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = (ViewGroup.LayoutParams) aUListenerS209S0200000_2.l0;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(((PreviewCategoryDialog) aUListenerS209S0200000_2.l1)._$_findCachedViewById(R.id.hkp), (ViewGroup.LayoutParams) aUListenerS209S0200000_2.l0);
    }

    public static final void onAnimationUpdate$10(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = ((DiskDeepCleanActivity) aUListenerS209S0200000_2.l0).h4().getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((DiskDeepCleanActivity) aUListenerS209S0200000_2.l0).h4().requestLayout();
        ((ValueAnimator) aUListenerS209S0200000_2.l1).setInterpolator(new LinearInterpolator());
    }

    public static final void onAnimationUpdate$11(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = ((DiskManagerActivity) aUListenerS209S0200000_2.l0).d4().getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((DiskManagerActivity) aUListenerS209S0200000_2.l0).d4().requestLayout();
        ((ValueAnimator) aUListenerS209S0200000_2.l1).setInterpolator(new LinearInterpolator());
    }

    public static final void onAnimationUpdate$12(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = ((DiskManagerActivity) aUListenerS209S0200000_2.l0).h4().getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((DiskManagerActivity) aUListenerS209S0200000_2.l0).h4().requestLayout();
        ((ValueAnimator) aUListenerS209S0200000_2.l1).setInterpolator(new LinearInterpolator());
    }

    public static final void onAnimationUpdate$17(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator valueAnimator) {
        C1114904Ho c1114904Ho = (C1114904Ho) aUListenerS209S0200000_2.l0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aUListenerS209S0200000_2.l1;
        c1114904Ho.getClass();
        marginLayoutParams.rightMargin = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1114904Ho.p.LIZJ.getPlayerView(), marginLayoutParams);
    }

    public static final void onAnimationUpdate$18(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator valueAnimator) {
        C1114904Ho c1114904Ho = (C1114904Ho) aUListenerS209S0200000_2.l0;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) aUListenerS209S0200000_2.l1;
        c1114904Ho.getClass();
        marginLayoutParams.rightMargin = (int) ((Float) valueAnimator.getAnimatedValue()).floatValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1114904Ho.p.LIZJ.getPlayerView(), marginLayoutParams);
    }

    public static final void onAnimationUpdate$3(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        View view = (View) aUListenerS209S0200000_2.l0;
        Intrinsics.checkNotNull(view);
        Object animatedValue = ((ValueAnimator) aUListenerS209S0200000_2.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        LayoutParamExtensionsKt.LJIILIIL(view, ((Integer) animatedValue).intValue());
        View view2 = (View) aUListenerS209S0200000_2.l0;
        Intrinsics.checkNotNull(view2);
        Object animatedValue2 = ((ValueAnimator) aUListenerS209S0200000_2.l1).getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
        LayoutParamExtensionsKt.LJIIL(view2, ((Integer) animatedValue2).intValue());
    }

    public static final void onAnimationUpdate$6(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!ViewCompat.isAttachedToWindow(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView((Window) aUListenerS209S0200000_2.l0))) {
            return;
        }
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        ((View) aUListenerS209S0200000_2.l1).setScaleX(fFloatValue);
        ((View) aUListenerS209S0200000_2.l1).setScaleY(fFloatValue);
    }

    public static final void onAnimationUpdate$7(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator it) {
        Integer num;
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = ((ValueAnimator) aUListenerS209S0200000_2.l0).getAnimatedValue();
        if (animatedValue instanceof Integer) {
            num = (Integer) animatedValue;
        } else {
            num = null;
        }
        View view_$_findCachedViewById = ((EnterpriseShopActivity) aUListenerS209S0200000_2.l1)._$_findCachedViewById(R.id.apg);
        ViewGroup.LayoutParams layoutParams = ((EnterpriseShopActivity) aUListenerS209S0200000_2.l1)._$_findCachedViewById(R.id.apg).getLayoutParams();
        if (num != null) {
            layoutParams.height = num.intValue();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById, layoutParams);
    }

    public static final void onAnimationUpdate$8(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getAnimatedFraction() <= 0.0f) {
            ((Ref.LongRef) aUListenerS209S0200000_2.l0).element = System.nanoTime();
            ((Ref.IntRef) aUListenerS209S0200000_2.l1).element = 1;
        } else {
            ((Ref.IntRef) aUListenerS209S0200000_2.l1).element++;
        }
    }

    public static final void onAnimationUpdate$9(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        ViewGroup.LayoutParams layoutParams = ((DiskDeepCleanActivity) aUListenerS209S0200000_2.l0).d4().getLayoutParams();
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.width = ((Integer) animatedValue).intValue();
        ((DiskDeepCleanActivity) aUListenerS209S0200000_2.l0).d4().requestLayout();
        ((ValueAnimator) aUListenerS209S0200000_2.l1).setInterpolator(new LinearInterpolator());
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$13(Y.AUListenerS209S0200000_2 r5, android.animation.ValueAnimator r6) {
        /*
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef
            r3.<init>()
            float r4 = r6.getAnimatedFraction()
            java.lang.Object r0 = r5.l0
            android.animation.ValueAnimator r0 = (android.animation.ValueAnimator) r0
            long r1 = r0.getDuration()
            float r0 = (float) r1
            float r4 = r4 * r0
            int r2 = (int) r4
            if (r2 < 0) goto L4e
            r0 = 6001(0x1771, float:8.409E-42)
            if (r2 >= r0) goto L3e
            int r0 = r2 / 100
            r3.element = r0
        L23:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene r0 = (com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene) r0
            X.0Azi r2 = r0.F
            if (r2 != 0) goto L31
            java.lang.String r0 = "mTipsHandler"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = 0
        L31:
            X.05UH r1 = new X.05UH
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene r0 = (com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene) r0
            r1.<init>()
            r2.post(r1)
            return
        L3e:
            r1 = 6000(0x1770, float:8.408E-42)
            if (r1 > r2) goto L4e
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r2 >= r0) goto L4e
            int r2 = r2 - r1
            int r0 = r2 / 200
            int r0 = r0 + 60
            r3.element = r0
            goto L23
        L4e:
            int r0 = r2 + (-10000)
            int r0 = r0 / 300
            int r0 = r0 + 80
            r3.element = r0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS209S0200000_2.onAnimationUpdate$13(Y.AUListenerS209S0200000_2, android.animation.ValueAnimator):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$14(Y.AUListenerS209S0200000_2 r5, android.animation.ValueAnimator r6) {
        /*
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef
            r3.<init>()
            float r4 = r6.getAnimatedFraction()
            java.lang.Object r0 = r5.l0
            android.animation.ValueAnimator r0 = (android.animation.ValueAnimator) r0
            long r1 = r0.getDuration()
            float r0 = (float) r1
            float r4 = r4 * r0
            int r2 = (int) r4
            if (r2 < 0) goto L4e
            r0 = 6001(0x1771, float:8.409E-42)
            if (r2 >= r0) goto L3e
            int r0 = r2 / 100
            r3.element = r0
        L23:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2 r0 = (com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2) r0
            X.0Azi r2 = r0.y
            if (r2 != 0) goto L31
            java.lang.String r0 = "mTipsHandler"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = 0
        L31:
            X.05UF r1 = new X.05UF
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2 r0 = (com.ss.android.ugc.aweme.tools.infini.subtitle.ui.advance.InfiniSubtitleSceneV2) r0
            r1.<init>()
            r2.post(r1)
            return
        L3e:
            r1 = 6000(0x1770, float:8.408E-42)
            if (r1 > r2) goto L4e
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r2 >= r0) goto L4e
            int r2 = r2 - r1
            int r0 = r2 / 200
            int r0 = r0 + 60
            r3.element = r0
            goto L23
        L4e:
            int r0 = r2 + (-10000)
            int r0 = r0 / 300
            int r0 = r0 + 80
            r3.element = r0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS209S0200000_2.onAnimationUpdate$14(Y.AUListenerS209S0200000_2, android.animation.ValueAnimator):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$15(Y.AUListenerS209S0200000_2 r5, android.animation.ValueAnimator r6) {
        /*
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            kotlin.jvm.internal.Ref$IntRef r3 = new kotlin.jvm.internal.Ref$IntRef
            r3.<init>()
            float r4 = r6.getAnimatedFraction()
            java.lang.Object r0 = r5.l0
            android.animation.ValueAnimator r0 = (android.animation.ValueAnimator) r0
            long r1 = r0.getDuration()
            float r0 = (float) r1
            float r4 = r4 * r0
            int r2 = (int) r4
            if (r2 < 0) goto L4e
            r0 = 6001(0x1771, float:8.409E-42)
            if (r2 >= r0) goto L3e
            int r0 = r2 / 100
            r3.element = r0
        L23:
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene r0 = (com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene) r0
            X.0Azi r2 = r0.x
            if (r2 != 0) goto L31
            java.lang.String r0 = "mTipsHandler"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = 0
        L31:
            X.05UG r1 = new X.05UG
            java.lang.Object r0 = r5.l1
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene r0 = (com.ss.android.ugc.aweme.tools.infini.subtitle.ui.InfiniSubtitleScene) r0
            r1.<init>()
            r2.post(r1)
            return
        L3e:
            r1 = 6000(0x1770, float:8.408E-42)
            if (r1 > r2) goto L4e
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r2 >= r0) goto L4e
            int r2 = r2 - r1
            int r0 = r2 / 200
            int r0 = r0 + 60
            r3.element = r0
            goto L23
        L4e:
            int r0 = r2 + (-10000)
            int r0 = r0 / 300
            int r0 = r0 + 80
            r3.element = r0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS209S0200000_2.onAnimationUpdate$15(Y.AUListenerS209S0200000_2, android.animation.ValueAnimator):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$16(Y.AUListenerS209S0200000_2 r7, android.animation.ValueAnimator r8) {
        /*
            java.lang.String r0 = "animation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            float r3 = r8.getAnimatedFraction()
            java.lang.Object r0 = r7.l0
            android.animation.ValueAnimator r0 = (android.animation.ValueAnimator) r0
            long r1 = r0.getDuration()
            float r0 = (float) r1
            float r3 = r3 * r0
            int r2 = (int) r3
            r5 = 1
            r6 = 0
            if (r2 < 0) goto L37
            r0 = 6001(0x1771, float:8.409E-42)
            if (r2 >= r0) goto L29
            int r4 = r2 / 100
        L1e:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene r0 = (com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene) r0
            android.app.Activity r0 = r0.getActivity()
            if (r0 != 0) goto L3e
            return
        L29:
            r1 = 6000(0x1770, float:8.408E-42)
            if (r1 > r2) goto L37
            r0 = 10001(0x2711, float:1.4014E-41)
            if (r2 >= r0) goto L37
            int r2 = r2 - r1
            int r0 = r2 / 200
            int r4 = r0 + 60
            goto L1e
        L37:
            int r0 = r2 + (-10000)
            int r0 = r0 / 300
            int r4 = r0 + 80
            goto L1e
        L3e:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene r0 = (com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene) r0
            com.bytedance.ies.dmt.ui.widget.DmtTextView r3 = r0.u
            if (r3 != 0) goto L4c
            java.lang.String r0 = "loadingProgressTv"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r3 = 0
        L4c:
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene r0 = (com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene) r0
            android.content.res.Resources r2 = r0.getResources()
            java.lang.Object[] r1 = new java.lang.Object[r5]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            r1[r6] = r0
            r0 = 2131822414(0x7f11074e, float:1.9277599E38)
            java.lang.String r0 = r2.getString(r0, r1)
            r3.setText(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS209S0200000_2.onAnimationUpdate$16(Y.AUListenerS209S0200000_2, android.animation.ValueAnimator):void");
    }

    public static final void onAnimationUpdate$4(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator it) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS209S0200000_2.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
            float fIntValue = ((Integer) r0).intValue() / UIUtils.dip2Px(((FeedBottomActivityBarPresenter) aUListenerS209S0200000_2.l1).getView().getContext(), 40.0f);
            int i = FeedSearchAfterPushingPresenter.u;
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(fIntValue * FeedSearchAfterPushingPresenter.u);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS209S0200000_2.l0, layoutParams);
    }

    public static final void onAnimationUpdate$5(AUListenerS209S0200000_2 aUListenerS209S0200000_2, ValueAnimator it) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(it, "it");
        ViewGroup.LayoutParams layoutParams = ((View) aUListenerS209S0200000_2.l0).getLayoutParams();
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        layoutParams.height = ((Integer) animatedValue).intValue();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            Intrinsics.checkNotNull(it.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Int");
            float fIntValue = ((Integer) r0).intValue() / UIUtils.dip2Px(((FeedSearchAfterPushingPresenter) aUListenerS209S0200000_2.l1).c.getContext(), 40.0f);
            int i = FeedSearchAfterPushingPresenter.u;
            marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(fIntValue * FeedSearchAfterPushingPresenter.u);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aUListenerS209S0200000_2.l0, layoutParams);
    }

    public AUListenerS209S0200000_2(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
