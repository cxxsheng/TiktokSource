package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.PointF;
import android.util.TypedValue;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* renamed from: X.0fZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1136730fZs extends AbstractC1130440fPj {
    public final String c;
    public LottieAnimationView d;
    public JSONObject e;
    public final float f;
    public final String g;
    public final String h;
    public float i;
    public Function0<Unit> j;
    public final C1136750fZu k;

    public final PointF LJJIJL() {
        float x = this.a.getX() + (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, C1129950fOw.LIZ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2);
        float y = this.a.getY() + (this.a.getMeasuredHeight() / 2);
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPendantPosition ");
        sb.append(new PointF(x, y));
        C779860Ubl.LIZJ(str, StringBuilderCache.release(sb));
        return new PointF(x, y);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006d A[PHI: r2
      0x006d: PHI (r2v3 android.view.ViewGroup) = (r2v2 android.view.ViewGroup), (r2v4 android.view.ViewGroup) binds: [B:11:0x006b, B:5:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC1130440fPj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LIZLLL(android.view.ViewGroup r6) {
        /*
            r5 = this;
            java.lang.String r0 = "parentView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.airbnb.lottie.LottieAnimationView r4 = new com.airbnb.lottie.LottieAnimationView
            android.view.ViewGroup r0 = r5.a
            android.content.Context r0 = r0.getContext()
            r4.<init>(r0)
            android.view.ViewGroup r0 = r5.a
            android.content.Context r0 = r0.getContext()
            android.content.res.Resources r0 = r0.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r0 = r0.widthPixels
            float r1 = (float) r0
            float r0 = r5.f
            float r1 = r1 / r0
            r5.i = r1
            r0 = 0
            r4.setRepeatCount(r0)
            r0 = 1
            r4.setRepeatMode(r0)
            r4.enableMergePathsForKitKatAndAbove(r0)
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_CENTER
            r4.setScaleType(r0)
            android.view.ViewOutlineProvider r0 = android.view.ViewOutlineProvider.BACKGROUND
            r4.setOutlineProvider(r0)
            r0 = 0
            r4.setElevation(r0)
            r4.setTranslationZ(r0)
            X.0fZu r0 = r5.k
            r4.addAnimatorListener(r0)
            android.view.ViewGroup r0 = r5.a
            android.view.ViewParent r2 = r0.getParent()
            boolean r0 = r2 instanceof android.view.ViewGroup
            r3 = 0
            if (r0 == 0) goto L56
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            if (r2 != 0) goto L6d
        L56:
            android.content.Context r1 = r6.getContext()
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L76
            android.app.Activity r1 = (android.app.Activity) r1
            if (r1 == 0) goto L76
            r0 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r2 = r1.findViewById(r0)
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            if (r2 == 0) goto L76
        L6d:
            android.view.ViewGroup$LayoutParams r1 = new android.view.ViewGroup$LayoutParams
            r0 = -1
            r1.<init>(r0, r0)
            r2.addView(r4, r1)
        L76:
            r5.d = r4
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1136730fZs.LIZLLL(android.view.ViewGroup):android.view.View");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0fZu] */
    public C1136730fZs(ViewGroup container, InterfaceC1136760fZv bCtx) {
        super(container, bCtx);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(bCtx, "bCtx");
        this.c = "AdCoinsTaskGuideBlock";
        this.f = 1125.0f;
        this.g = "ad_coins_guide.json";
        this.h = "ad_coins_guide/";
        this.i = 1.0f;
        this.k = new AnimatorListenerAdapter() { // from class: X.0fZu
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LottieAnimationView lottieAnimationView = this.a.d;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(8);
                }
                Function0<Unit> function0 = this.a.j;
                if (function0 != null) {
                    function0.invoke();
                }
                this.a.j = null;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                LottieAnimationView lottieAnimationView = this.a.d;
                if (lottieAnimationView != null) {
                    lottieAnimationView.setVisibility(8);
                }
                Function0<Unit> function0 = this.a.j;
                if (function0 != null) {
                    function0.invoke();
                }
                this.a.j = null;
            }
        };
    }
}
