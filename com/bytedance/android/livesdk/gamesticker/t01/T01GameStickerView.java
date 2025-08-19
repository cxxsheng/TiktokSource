package com.bytedance.android.livesdk.gamesticker.t01;

import X.C0XNL;
import X.C1621630sBy;
import X.C1HP6;
import X.C1HP7;
import X.C1HP8;
import X.C1HPB;
import X.C1HPG;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.livesdk.gamesticker.t01.T01GameStickerView;
import com.bytedance.android.livesdk.gamesticker.t01.anim.TaskState;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class T01GameStickerView extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public int g;
    public Function1<? super Integer, Unit> h;
    public final C1HP6 i;
    public final C1HP7 j;

    private final View getStickerBgView() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final View getContainerView() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    public final T01GameLiveView getFirstLiveView() {
        Object value = this.c.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (T01GameLiveView) value;
    }

    public final T01GameRoleView getFirstRoleView() {
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (T01GameRoleView) value;
    }

    public final T01GameLiveView getSecondLiveView() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (T01GameLiveView) value;
    }

    public final T01GameRoleView getSecondRoleView() {
        Object value = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (T01GameRoleView) value;
    }

    public final void LIZIZ() {
        C1HP8 c1hp8Peek;
        if (this.j.LIZJ.isEmpty() || (c1hp8Peek = this.j.LIZJ.peek()) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleTaskQueue taskQueue peek task ");
        sb.append(c1hp8Peek.LIZLLL());
        sb.append(" state ");
        sb.append(c1hp8Peek.LIZ);
        StringBuilderCache.release(sb);
        TaskState taskState = c1hp8Peek.LIZ;
        if (taskState == TaskState.CREATE) {
            c1hp8Peek.LIZJ();
            return;
        }
        if (taskState != TaskState.END) {
            return;
        }
        C1HP7 c1hp7 = this.j;
        c1hp7.getClass();
        c1hp8Peek.LIZIZ = null;
        c1hp8Peek.LIZJ = null;
        c1hp7.LIZJ.remove(c1hp8Peek);
        LIZIZ();
    }

    public final void LIZ() {
        C1HP8 c1hp8Peek;
        Iterator<C1HP8> it;
        if (this.j.LIZJ.isEmpty() || (c1hp8Peek = this.j.LIZJ.peek()) == null) {
            return;
        }
        if (Intrinsics.areEqual(c1hp8Peek.LIZLLL(), "ShowContainerTask") || Intrinsics.areEqual(c1hp8Peek.LIZLLL(), "HideContainerTask")) {
            TaskState taskState = c1hp8Peek.LIZ;
            if (taskState == TaskState.CREATE) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearAboutContainerTask cancel ");
                sb.append(c1hp8Peek.LIZLLL());
                StringBuilderCache.release(sb);
                c1hp8Peek.LIZ();
            } else if (taskState == TaskState.END) {
                C1HP7 c1hp7 = this.j;
                c1hp7.getClass();
                c1hp8Peek.LIZIZ = null;
                c1hp8Peek.LIZJ = null;
                c1hp7.LIZJ.remove(c1hp8Peek);
            }
        }
        C1HP7 c1hp72 = this.j;
        AFLambdaS411S0000000_51 filter = AFLambdaS411S0000000_51.get$arr$(21);
        c1hp72.getClass();
        Intrinsics.checkNotNullParameter(filter, "filter");
        LinkedList<C1HP8> linkedList = c1hp72.LIZJ;
        if (linkedList != null && (it = linkedList.iterator()) != null) {
            while (it.hasNext()) {
                if (((Boolean) filter.invoke(it.next())).booleanValue()) {
                    it.remove();
                    return;
                }
            }
        }
    }

    public final void setVisibilityChangeListener(Function1<? super Integer, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        this.h = onChange;
    }

    public final void LIZLLL(int i) {
        Drawable drawableLJIIJJI;
        if (this.g == i && getStickerBgView().getBackground() != null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadBackground ");
        sb.append(i);
        StringBuilderCache.release(sb);
        View stickerBgView = getStickerBgView();
        if (i == 0) {
            drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08624a);
        } else {
            drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086249);
        }
        stickerBgView.setBackground(drawableLJIIJJI);
        this.g = i;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gam10.t01.T01GameStickerView", "com_bytedance_android_livesdk_gamesticker_t01_T01GameStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideContainerView withAnim:");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (this.i.o1().getVisibility() == 8) {
            LIZ();
            return;
        }
        if (z) {
            this.j.LIZ(new C1HPB(new ALambdaS882S0100000_51(this, 67)));
        } else {
            LIZ();
            this.i.o1().setVisibility(8);
            Function1<? super Integer, Unit> function1 = this.h;
            if (function1 != null) {
                function1.invoke(8);
            }
        }
        LIZIZ();
    }

    public final void LJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showContainerView withAnim:");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (this.i.o1().getVisibility() == 0) {
            LIZ();
            return;
        }
        if (z) {
            C1HP7 c1hp7 = this.j;
            final ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(this, 70);
            c1hp7.LIZ(new C1HP8(aLambdaS882S0100000_51) { // from class: X.1HPA
                public final Function0<Unit> LIZLLL;
                public ValueAnimator LJ;

                @Override // X.C1HP8
                public final String LIZLLL() {
                    return "ShowContainerTask";
                }

                @Override // X.C1HP8
                public final void LIZ() {
                    ValueAnimator valueAnimator = this.LJ;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                    }
                    this.LJ = null;
                }

                @Override // X.C1HP8
                public final void LIZJ() {
                    LIZIZ(TaskState.START);
                    C1HPF c1hpf = this.LIZJ;
                    if (c1hpf != null) {
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c1hpf.o1(), "translationY", -c1hpf.getHeight(), 0.0f);
                        this.LJ = objectAnimatorOfFloat;
                        if (objectAnimatorOfFloat != null) {
                            objectAnimatorOfFloat.setDuration(500L);
                        }
                        ValueAnimator valueAnimator = this.LJ;
                        if (valueAnimator != null) {
                            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.1HPD
                                public DelegateAnimatorListener _d_p;

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationCancel(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LIZIZ(TaskState.END);
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animation) {
                                    Intrinsics.checkNotNullParameter(animation, "animation");
                                    LIZIZ(TaskState.END);
                                }
                            });
                        }
                        c1hpf.o1().setTranslationY(-c1hpf.getHeight());
                        c1hpf.o1().setVisibility(0);
                        this.LIZLLL.invoke();
                        ValueAnimator valueAnimator2 = this.LJ;
                        if (valueAnimator2 != null) {
                            valueAnimator2.start();
                        }
                    }
                    if (this.LIZJ == null) {
                        LIZIZ(TaskState.END);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(aLambdaS882S0100000_51, "onVisible");
                    this.LIZLLL = aLambdaS882S0100000_51;
                }
            });
        } else {
            LIZ();
            this.i.o1().setTranslationY(0.0f);
            this.i.o1().setVisibility(0);
            Function1<? super Integer, Unit> function1 = this.h;
            if (function1 != null) {
                function1.invoke(0);
            }
        }
        LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v6, types: [X.1HPE] */
    public T01GameStickerView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 66));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 69));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 65));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 68));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 71));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS882S0100000_51(this, 64));
        C1HP6 c1hp6 = new C1HP6(this);
        this.i = c1hp6;
        this.j = new C1HP7(new C1HPG() { // from class: X.1HPE
            @Override // X.C1HPG
            public final void LIZIZ(C1HP8 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                T01GameStickerView t01GameStickerView = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(task.LIZLLL());
                sb.append(" start");
                StringBuilderCache.release(sb);
                t01GameStickerView.getClass();
            }

            @Override // X.C1HPG
            public final void LIZ(C1HP8 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                T01GameStickerView t01GameStickerView = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(task.LIZLLL());
                sb.append(" end");
                StringBuilderCache.release(sb);
                t01GameStickerView.getClass();
                this.LIZ.LIZIZ();
            }
        }, c1hp6);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3c1c, this);
        getFirstRoleView().setRoleInfo(null);
        getSecondRoleView().setRoleInfo(null);
        getFirstLiveView().setLiveInfo(null);
        getSecondLiveView().setLiveInfo(null);
    }
}
