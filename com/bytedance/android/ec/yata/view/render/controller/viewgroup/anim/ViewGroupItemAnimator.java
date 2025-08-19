package com.bytedance.android.ec.yata.view.render.controller.viewgroup.anim;

import X.C0E5Z;
import X.C1758640vkx;
import X.C1758650vky;
import X.C1759280vlz;
import X.InterfaceC1759270vly;
import X.InterfaceC1829790xbi;
import Y.AUListenerS221S0200000_24;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.LinearInterpolator;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.common.protocol.data.NodeData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS211S1100000_35;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class ViewGroupItemAnimator implements InterfaceC1829790xbi {
    public final List<C1758650vky> LIZ = new ArrayList();
    public final List<C1758640vkx> LIZIZ = new ArrayList();
    public final YaTaInstance LIZJ;

    @Override // X.InterfaceC1829790xbi
    public final void reset() {
        YaTaLog.INSTANCE.d("ViewGroupItemAnimator", AFLambdaS333S0000000_35.get$arr$(31));
        Iterator<C1758650vky> it = this.LIZ.iterator();
        while (it.hasNext()) {
            AnimatorSet animatorSet = it.next().LIZ;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
        }
        ((ArrayList) this.LIZ).clear();
        Iterator<C1758640vkx> it2 = this.LIZIZ.iterator();
        while (it2.hasNext()) {
            AnimatorSet animatorSet2 = it2.next().LIZ;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
        }
        ((ArrayList) this.LIZIZ).clear();
    }

    @Override // X.InterfaceC1829790xbi
    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            final C1758650vky c1758650vky = (C1758650vky) it.next();
            YaTaLog.INSTANCE.d("ViewGroupItemAnimator", new ALambdaS866S0100000_35(c1758650vky, 78));
            final View view = c1758650vky.LJ;
            view.setAlpha(0.0f);
            Animator[] animatorArr = {LJ(view, 0, c1758650vky.LIZIZ, new InterfaceC1759270vly() { // from class: X.0w5U
                @Override // X.InterfaceC1759270vly
                public final void LIZ() {
                }

                @Override // X.InterfaceC1759270vly
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1759270vly
                public final void onAnimationStart() {
                }

                @Override // X.InterfaceC1759270vly
                public final void LIZIZ() {
                    view.getLayoutParams().height = c1758650vky.LIZJ;
                    view.requestLayout();
                }
            }), LIZLLL(view, 0.0f, 1.0f, new InterfaceC1759270vly() { // from class: X.0w5V
                @Override // X.InterfaceC1759270vly
                public final void LIZ() {
                }

                @Override // X.InterfaceC1759270vly
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1759270vly
                public final void onAnimationStart() {
                }

                @Override // X.InterfaceC1759270vly
                public final void LIZIZ() {
                    view.setAlpha(1.0f);
                }
            })};
            AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.setDuration(250L);
            animatorSet.playTogether(ArraysKt___ArraysKt.toList(animatorArr));
            animatorSet.start();
            c1758650vky.LIZ = animatorSet;
        }
        Iterator it2 = ((ArrayList) this.LIZIZ).iterator();
        while (it2.hasNext()) {
            final C1758640vkx c1758640vkx = (C1758640vkx) it2.next();
            YaTaLog.INSTANCE.d("ViewGroupItemAnimator", new ALambdaS866S0100000_35(c1758640vkx, 79));
            final View view2 = c1758640vkx.LIZJ;
            Animator[] animatorArr2 = {LJ(view2, view2.getHeight(), 0, new InterfaceC1759270vly() { // from class: X.0vkz
                @Override // X.InterfaceC1759270vly
                public final void LIZ() {
                }

                @Override // X.InterfaceC1759270vly
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1759270vly
                public final void onAnimationStart() {
                }

                @Override // X.InterfaceC1759270vly
                public final void LIZIZ() {
                    c1758640vkx.LIZLLL.invoke();
                }
            }), LIZLLL(view2, 1.0f, 0.0f, new InterfaceC1759270vly() { // from class: X.0w5W
                @Override // X.InterfaceC1759270vly
                public final void LIZ() {
                }

                @Override // X.InterfaceC1759270vly
                public final void LIZJ() {
                }

                @Override // X.InterfaceC1759270vly
                public final void onAnimationStart() {
                }

                @Override // X.InterfaceC1759270vly
                public final void LIZIZ() {
                    view2.setAlpha(1.0f);
                }
            })};
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setDuration(250L);
            animatorSet2.playTogether(ArraysKt___ArraysKt.toList(animatorArr2));
            animatorSet2.start();
            c1758640vkx.LIZ = animatorSet2;
        }
    }

    public ViewGroupItemAnimator(YaTaInstance yaTaInstance) {
        this.LIZJ = yaTaInstance;
    }

    @Override // X.InterfaceC1829790xbi
    public final boolean LIZ(View view, String str) {
        boolean z;
        C0E5Z c0e5zLJIIIIZZ;
        if (view != null) {
            NodeData nodeDataLJIILJJIL = this.LIZJ.LJIILJJIL(str);
            if (nodeDataLJIILJJIL != null && (c0e5zLJIIIIZZ = nodeDataLJIILJJIL.LJIIIIZZ()) != null && c0e5zLJIIIIZZ.LJIIJJI(this.LIZJ)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                view.setAlpha(0.0f);
                C1758650vky c1758650vky = new C1758650vky(str, view);
                view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                c1758650vky.LIZIZ = view.getMeasuredHeight();
                c1758650vky.LIZJ = view.getLayoutParams().height;
                ((ArrayList) this.LIZ).add(c1758650vky);
                YaTaLog.INSTANCE.d("ViewGroupItemAnimator", new ALambdaS211S1100000_35(str, c1758650vky, 6));
                return true;
            }
            YaTaLog.INSTANCE.d("ViewGroupItemAnimator", new ALambdaS105S1000000_7(str, 45));
        }
        return false;
    }

    @Override // X.InterfaceC1829790xbi
    public final boolean LIZJ(View view, String str, Function0 function0) {
        boolean zLJIILJJIL;
        C0E5Z c0e5zLJIIIIZZ;
        NodeData nodeDataLJIILJJIL = this.LIZJ.LJIILJJIL(str);
        if (nodeDataLJIILJJIL != null && (c0e5zLJIIIIZZ = nodeDataLJIILJJIL.LJIIIIZZ()) != null) {
            zLJIILJJIL = c0e5zLJIIIIZZ.LJIILJJIL(this.LIZJ);
        } else {
            zLJIILJJIL = false;
        }
        if (zLJIILJJIL) {
            C1758640vkx c1758640vkx = new C1758640vkx(view, str, function0);
            ((ArrayList) this.LIZIZ).add(c1758640vkx);
            YaTaLog.INSTANCE.d("ViewGroupItemAnimator", new ALambdaS211S1100000_35(str, c1758640vkx, 7));
            return true;
        }
        YaTaLog.INSTANCE.d("ViewGroupItemAnimator", new ALambdaS105S1000000_7(str, 46));
        return false;
    }

    public static ValueAnimator LIZLLL(View view, float f, float f2, InterfaceC1759270vly interfaceC1759270vly) {
        ValueAnimator animator = ValueAnimator.ofFloat(f, f2);
        Intrinsics.checkExpressionValueIsNotNull(animator, "animator");
        animator.setInterpolator(new LinearInterpolator());
        animator.addUpdateListener(new AUListenerS221S0200000_24(view, interfaceC1759270vly, 0));
        TimonTransmit.android_animation_Animator_addListener(animator, new C1759280vlz(interfaceC1759270vly));
        return animator;
    }

    public static ValueAnimator LJ(View view, int i, int i2, InterfaceC1759270vly interfaceC1759270vly) {
        ValueAnimator animator = ValueAnimator.ofInt(i, i2);
        Intrinsics.checkExpressionValueIsNotNull(animator, "animator");
        animator.setInterpolator(new LinearInterpolator());
        animator.addUpdateListener(new AUListenerS221S0200000_24(view, interfaceC1759270vly, 1));
        TimonTransmit.android_animation_Animator_addListener(animator, new C1759280vlz(interfaceC1759270vly));
        return animator;
    }
}
