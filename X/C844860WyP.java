package X;

import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TypeEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.ui.view.stikcy.ClassroomStickyNestedScrollLayout;
import com.bytedance.ies.ugc.aweme.classroom.utils.VideoSizeUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WyP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844860WyP {
    public final ClassroomStickyNestedScrollLayout LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final Context LIZLLL;
    public float LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIIZZ;

    public final View LIZ() {
        C844880WyR next;
        C844930WyW c844930WyW;
        ClassroomStickyNestedScrollLayout classroomStickyNestedScrollLayout = this.LIZ;
        int id = this.LIZIZ.getId();
        Iterator<C844880WyR> it = classroomStickyNestedScrollLayout.b.getStickyViews().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LIZ.getId() == id) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C844880WyR c844880WyR = next;
        if (c844880WyR == null) {
            c844930WyW = new C844930WyW(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(classroomStickyNestedScrollLayout, id), null);
        } else {
            c844930WyW = new C844930WyW(c844880WyR.LIZ, c844880WyR.LJ);
        }
        return c844930WyW.LIZIZ;
    }

    public final void LIZIZ() {
        ClassroomStickyNestedScrollLayout classroomStickyNestedScrollLayout = this.LIZ;
        classroomStickyNestedScrollLayout.getClass();
        final C844870WyQ targetView = classroomStickyNestedScrollLayout.b;
        Float fValueOf = Float.valueOf(0.0f);
        Pair pair = new Pair(fValueOf, fValueOf);
        final Pair pair2 = new Pair(fValueOf, Float.valueOf(3000.0f));
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new TypeEvaluator<Pair<? extends Float, ? extends Float>>() { // from class: X.04El
            @Override // android.animation.TypeEvaluator
            public final Pair<? extends Float, ? extends Float> evaluate(float f, Pair<? extends Float, ? extends Float> pair3, Pair<? extends Float, ? extends Float> pair4) {
                Pair<? extends Float, ? extends Float> pair5 = pair3;
                Pair<? extends Float, ? extends Float> pair6 = pair4;
                if (pair5 != null && pair6 != null) {
                    return new Pair<>(Float.valueOf(((pair6.getFirst().floatValue() - pair5.getFirst().floatValue()) * f) + pair5.getFirst().floatValue()), Float.valueOf(((pair6.getSecond().floatValue() - pair5.getSecond().floatValue()) * f) + pair5.getSecond().floatValue()));
                }
                return new Pair<>(Float.valueOf(0.0f), Float.valueOf(0.0f));
            }
        }, pair, pair2);
        valueAnimatorOfObject.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfObject.addUpdateListener(new AUListenerS205S0100000_20(targetView, 17));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfObject, new AnimatorListenerAdapter() { // from class: X.0WyS
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                targetView.dispatchTouchEvent(C844910WyU.LIZ(pair2.getFirst().floatValue(), pair2.getSecond().floatValue(), 3));
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                targetView.dispatchTouchEvent(C844910WyU.LIZ(pair2.getFirst().floatValue(), pair2.getSecond().floatValue(), 1));
            }
        });
        targetView.dispatchTouchEvent(C844910WyU.LIZ(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue(), 0));
        valueAnimatorOfObject.setDuration(500L);
        valueAnimatorOfObject.start();
        Intrinsics.checkNotNull(valueAnimatorOfObject);
        classroomStickyNestedScrollLayout.c = valueAnimatorOfObject;
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(classroomStickyNestedScrollLayout.b, R.id.ssy)).smoothScrollToPosition(0);
    }

    public final void LIZJ(float f) {
        View view = this.LIZIZ;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = (int) f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            this.LJII = f;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    public final void LIZLLL(float f) {
        ViewGroup.LayoutParams layoutParams;
        View viewLIZ = LIZ();
        if (viewLIZ != null && (layoutParams = viewLIZ.getLayoutParams()) != null) {
            layoutParams.height = (int) f;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLIZ, layoutParams);
        }
    }

    public C844860WyP(ClassroomStickyNestedScrollLayout scrollLayout, View headView, View bodyView) {
        Intrinsics.checkNotNullParameter(scrollLayout, "scrollLayout");
        Intrinsics.checkNotNullParameter(headView, "headView");
        Intrinsics.checkNotNullParameter(bodyView, "bodyView");
        this.LIZ = scrollLayout;
        this.LIZIZ = headView;
        this.LIZJ = bodyView;
        Context context = scrollLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.LIZLLL = context;
        float fLIZ = VideoSizeUtil.LIZ();
        this.LJ = fLIZ;
        this.LJFF = fLIZ;
        this.LJII = Float.MAX_VALUE;
        this.LJIIIIZZ = 1.0f;
        scrollLayout.setHeadView(headView);
    }
}
