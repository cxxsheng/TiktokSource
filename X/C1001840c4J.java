package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.PathInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.NearbyHalfAnimFullDialog;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.animator.HalfToEntranceDismissAnimator;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0c4J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001840c4J extends HalfToEntranceDismissAnimator implements InterfaceC1002000c4Z {
    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.animator.HalfToEntranceDismissAnimator
    public final void LJ(C1001870c4M viewWrapper) {
        View view;
        Intrinsics.checkNotNullParameter(viewWrapper, "viewWrapper");
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        final View view2 = viewWrapper.LIZJ;
        View view3 = viewWrapper.LIZ;
        View view4 = viewWrapper.LJFF;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
        int width = iArr[0] + (view2.getWidth() / 2);
        int height = iArr[1] + (view2.getHeight() / 2);
        if (view4 == null) {
            view = view3;
        } else {
            view = view4;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
        int width2 = iArr2[0] + (view3.getWidth() / 2);
        int height2 = iArr2[1] + (view3.getHeight() / 2);
        if (!C1001920c4R.LIZ(width, height)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("targetX:  ");
            sb.append(width);
            sb.append("   targetY: ");
            sb.append(height);
            LIZLLL(StringBuilderCache.release(sb));
            return;
        }
        view3.setPivotY(view3.getHeight() / 2);
        view3.setPivotX(view3.getWidth() / 2);
        AnimatorSet animatorSet = new AnimatorSet();
        Pair pair = new Pair(Integer.valueOf(width2), Integer.valueOf(width));
        Pair pair2 = new Pair(Integer.valueOf(height2), Integer.valueOf(height));
        Float fValueOf = Float.valueOf(0.0f);
        PathInterpolator pathInterpolator = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
        AnimatorSet animatorSetLIZIZ = C0X2P.LIZIZ(1.0f, 0.5f, view3);
        animatorSetLIZIZ.setDuration(333L);
        AnimatorSet animatorSetLIZJ = C0X2P.LIZJ(view3, new Pair(fValueOf, Float.valueOf(((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue())), new Pair(fValueOf, Float.valueOf(((Number) pair2.getSecond()).intValue() - ((Number) pair2.getFirst()).intValue())));
        animatorSetLIZJ.setDuration(333L);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view3, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(500L);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setInterpolator(pathInterpolator);
        animatorSet2.playTogether(animatorSetLIZIZ, animatorSetLIZJ, objectAnimatorOfFloat);
        AnimatorSet animatorSetLIZIZ2 = C0X2P.LIZIZ(1.0f, 1.05f, view2);
        animatorSetLIZIZ2.setDuration(167L);
        animatorSetLIZIZ2.setInterpolator(new PathInterpolator(0.17f, 0.17f, 0.67f, 1.0f));
        AnimatorSet animatorSetLIZIZ3 = C0X2P.LIZIZ(1.05f, 1.0f, view2);
        animatorSetLIZIZ3.setDuration(167L);
        animatorSetLIZIZ3.setStartDelay(167L);
        animatorSetLIZIZ3.setInterpolator(new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(167L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(animatorSetLIZIZ2, animatorSetLIZIZ3, objectAnimatorOfFloat2);
        animatorSet3.setStartDelay(333L);
        animatorSet.playTogether(CollectionsKt__CollectionsKt.listOf((Object[]) new Animator[]{animatorSet2, animatorSet3}));
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0c4I
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                onAnimationEnd(animation);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                view2.setAlpha(0.0f);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Unit unit;
                Intrinsics.checkNotNullParameter(animation, "animation");
                NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog = this.g;
                if (nearbyHalfAnimFullDialog != null) {
                    nearbyHalfAnimFullDialog.setDialogClickable(false);
                }
                try {
                    NearbyHalfAnimFullDialog nearbyHalfAnimFullDialog2 = this.g;
                    if (nearbyHalfAnimFullDialog2 != null) {
                        nearbyHalfAnimFullDialog2.dismiss();
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.dis17.ani.HalfEntranceWithEntranceAnimator$actualDoAnim$totalAnim$1$1", "onAnimationEnd", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                C1001840c4J c1001840c4J = this;
                c1001840c4J.b.LIZ(c1001840c4J, true);
            }
        });
        if (view4 != null) {
            view4.setVisibility(8);
        }
        animatorSet.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1001840c4J(InterfaceC983780bbB c2Context, InterfaceC1001950c4U animCallback, C1001780c4D animConfig) {
        super(c2Context, animCallback, animConfig);
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(animCallback, "animCallback");
        Intrinsics.checkNotNullParameter(animConfig, "animConfig");
    }
}
