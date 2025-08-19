package X;

import android.animation.Animator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.lottie.NewAnimationDelegate;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.luckybird.pendant.core.view.MainPendantView;
import com.ss.android.ugc.luckybird.pendant.core.view.material.anim.PendantAnimationLayerFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fYI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1135750fYI implements InterfaceC1136130fYu {
    public C1135710fYE LIZ;
    public FrameLayout LIZIZ;
    public NewAnimationDelegate LIZJ;
    public NewAnimationDelegate LIZLLL;

    @Override // X.InterfaceC1136130fYu
    public final void release() {
        cancelAnimation();
    }

    @Override // X.InterfaceC1136130fYu
    public final String LIZIZ() {
        return PendantAnimationLayerFactory.LayerName.RED_COLLECT.getStrVal();
    }

    @Override // X.InterfaceC1136130fYu
    public final void cancelAnimation() {
        NewAnimationDelegate newAnimationDelegate = this.LIZJ;
        if (newAnimationDelegate != null) {
            newAnimationDelegate.LIZIZ();
        }
        NewAnimationDelegate newAnimationDelegate2 = this.LIZLLL;
        if (newAnimationDelegate2 != null) {
            newAnimationDelegate2.LIZIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    @Override // X.InterfaceC1136130fYu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean startAnimation() {
        /*
            r9 = this;
            java.lang.String r1 = "1startAnimation"
            r0 = 4
            java.lang.String r5 = "RedCollectAnimationLayer"
            X.C1137170faa.LIZ(r0, r5, r1)
            X.0fYE r0 = r9.LIZ
            if (r0 == 0) goto L24
            java.util.List<X.0fYV> r8 = r0.LJII
        Le:
            r7 = 1
            r6 = 0
            if (r8 == 0) goto L22
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L22
            r0 = 0
        L19:
            r4 = 5
            if (r0 == 0) goto L26
            java.lang.String r0 = "startAnimation is rejected. animLayerData not found!"
            X.C1137170faa.LIZ(r4, r5, r0)
            return r6
        L22:
            r0 = 1
            goto L19
        L24:
            r8 = 0
            goto Le
        L26:
            android.widget.FrameLayout r3 = r9.LIZIZ
            if (r3 != 0) goto L30
            java.lang.String r0 = "startAnimation is rejected. layerContainer not created! please call onCreateView before this function"
            X.C1137170faa.LIZ(r4, r5, r0)
            return r6
        L30:
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r1 = r9.LIZJ
            if (r1 == 0) goto L50
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r8, r7)
            X.0fYV r0 = (X.C1135880fYV) r0
            if (r0 == 0) goto L59
            r9.LJ(r1, r3, r0)
            r2 = 1
        L40:
            com.ss.android.ugc.aweme.lottie.NewAnimationDelegate r1 = r9.LIZLLL
            if (r1 == 0) goto L66
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r8, r6)
            X.0fYV r0 = (X.C1135880fYV) r0
            if (r0 == 0) goto L60
            r9.LJ(r1, r3, r0)
            return r7
        L50:
            r0 = 576(0x240, float:8.07E-43)
            kotlin.jvm.internal.AFLambdaS323S0000000_25 r0 = kotlin.jvm.internal.AFLambdaS323S0000000_25.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS323S0000000_25 r0 = (kotlin.jvm.internal.AFLambdaS323S0000000_25) r0
            goto L5e
        L59:
            java.lang.String r0 = "Failed to playTopAnim. cause animData not found!"
            X.C1137170faa.LIZ(r4, r5, r0)
        L5e:
            r2 = 0
            goto L40
        L60:
            java.lang.String r0 = "Failed to playBottomAnim. cause animData not found!"
            X.C1137170faa.LIZ(r4, r5, r0)
            return r2
        L66:
            java.lang.String r0 = "Failed to playBottomAnim. cause animView not found!"
            X.C1137170faa.LIZ(r4, r5, r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1135750fYI.startAnimation():boolean");
    }

    public static NewAnimationDelegate LIZLLL(Context context) {
        NewAnimationDelegate newAnimationDelegate = new NewAnimationDelegate();
        if (C01BG.LIZ()) {
            newAnimationDelegate.LJII(new TextureViewSurfaceTextureListenerC2349141Gqj(context));
            return newAnimationDelegate;
        }
        newAnimationDelegate.LIZJ = new LottieAnimationView(context);
        return newAnimationDelegate;
    }

    @Override // X.InterfaceC1136130fYu
    public final void LIZ(C1135710fYE animData) {
        Intrinsics.checkNotNullParameter(animData, "animData");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindData:");
        sb.append(animData);
        C1137170faa.LIZ(4, "RedCollectAnimationLayer", StringBuilderCache.release(sb));
        this.LIZ = animData;
    }

    @Override // X.InterfaceC1136130fYu
    public final View onCreateView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1137170faa.LIZ(4, "RedCollectAnimationLayer", "12onCreateView");
        NewAnimationDelegate newAnimationDelegateLIZLLL = LIZLLL(context);
        View viewLJII = C1135690fYC.LJII(newAnimationDelegateLIZLLL);
        if (viewLJII != null) {
            viewLJII.setTag("top_anim");
        }
        this.LIZJ = newAnimationDelegateLIZLLL;
        NewAnimationDelegate newAnimationDelegateLIZLLL2 = LIZLLL(context);
        View viewLJII2 = C1135690fYC.LJII(newAnimationDelegateLIZLLL2);
        if (viewLJII2 != null) {
            viewLJII2.setTag("bottom_anim");
        }
        this.LIZLLL = newAnimationDelegateLIZLLL2;
        FrameLayout frameLayout = new FrameLayout(context);
        this.LIZIZ = frameLayout;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(UnitUtils.dp2px(66.0d), UnitUtils.dp2px(33.0d));
        layoutParams.topMargin = UnitUtils.dp2px(-10.0d);
        layoutParams.setMarginStart(UnitUtils.dp2px(20.0d));
        View viewLJII3 = C1135690fYC.LJII(newAnimationDelegateLIZLLL);
        if (viewLJII3 != null) {
            frameLayout.addView(viewLJII3, layoutParams);
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(UnitUtils.dp2px(22.0d), UnitUtils.dp2px(40.0d));
        layoutParams2.bottomMargin = 0;
        layoutParams2.setMarginStart(0);
        layoutParams2.gravity = 8388691;
        View viewLJII4 = C1135690fYC.LJII(newAnimationDelegateLIZLLL2);
        if (viewLJII4 != null) {
            frameLayout.addView(viewLJII4, layoutParams2);
        }
        return frameLayout;
    }

    public static void LIZJ(View view, boolean z) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (view == null) {
            C1137170faa.LIZ(4, "RedCollectAnimationLayer", "clipViewChildren view is null");
            return;
        }
        boolean z2 = view instanceof ViewGroup;
        View view2 = null;
        if (z2) {
            ViewGroup viewGroup4 = (ViewGroup) view;
            if (viewGroup4 != null) {
                viewGroup4.setClipChildren(z);
            }
            if (z2 && (viewGroup3 = (ViewGroup) view) != null) {
                viewGroup3.setClipToPadding(z);
            }
        }
        if (view instanceof MainPendantView) {
            ViewParent parent = view.getParent();
            if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                viewGroup2.setClipChildren(z);
            }
            ViewParent parent2 = view.getParent();
            if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                viewGroup.setClipToPadding(z);
                return;
            }
            return;
        }
        Object parent3 = view.getParent();
        if (parent3 instanceof View) {
            view2 = (View) parent3;
        }
        LIZJ(view2, z);
    }

    public final void LJ(NewAnimationDelegate newAnimationDelegate, final ViewGroup viewGroup, C1135880fYV c1135880fYV) {
        final Object tag;
        View viewLJII = C1135690fYC.LJII(newAnimationDelegate);
        if (viewLJII != null) {
            tag = viewLJII.getTag();
        } else {
            tag = null;
        }
        C1135690fYC.LIZ(c1135880fYV, newAnimationDelegate, new C1136030fYk() { // from class: X.0fYT
            public DelegateAnimatorListener _d_p;

            @Override // X.C1136030fYk
            public final void LIZ(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play animation successfully. viewName=");
                sb.append(tag);
                C1137170faa.LIZ(4, "RedCollectAnimationLayer", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(tag, "top_anim")) {
                    C1135750fYI c1135750fYI = this;
                    ViewGroup viewGroup2 = viewGroup;
                    c1135750fYI.getClass();
                    C1135750fYI.LIZJ(viewGroup2, true);
                }
            }

            @Override // X.C1136030fYk, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play animation start. viewName=");
                sb.append(tag);
                C1137170faa.LIZ(4, "RedCollectAnimationLayer", StringBuilderCache.release(sb));
                C1135750fYI c1135750fYI = this;
                ViewGroup viewGroup2 = viewGroup;
                c1135750fYI.getClass();
                C1135750fYI.LIZJ(viewGroup2, false);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(null);
            }
        }, null, 0L);
    }
}
