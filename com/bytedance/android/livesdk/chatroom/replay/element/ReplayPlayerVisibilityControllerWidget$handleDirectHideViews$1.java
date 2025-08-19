package com.bytedance.android.livesdk.chatroom.replay.element;

import X.C06YQ;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final /* synthetic */ class ReplayPlayerVisibilityControllerWidget$handleDirectHideViews$1 extends FunctionReferenceImpl implements Function1<C06YQ, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $visible;
    public final /* synthetic */ ReplayPlayerVisibilityControllerWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayPlayerVisibilityControllerWidget$handleDirectHideViews$1(boolean z, ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget, long j) {
        super(1, Intrinsics.Kotlin.class, "realHandle", "handleDirectHideViews$realHandle(ZLcom/bytedance/android/livesdk/chatroom/replay/element/ReplayPlayerVisibilityControllerWidget;JLcom/bytedance/android/livesdk/chatroom/vsplayer/model/VSPlayerViewControlItem;)V", 0);
        this.$visible = z;
        this.this$0 = replayPlayerVisibilityControllerWidget;
        this.$duration = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C06YQ c06yq) {
        invoke2(c06yq);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final C06YQ p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        boolean z = this.$visible;
        ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget = this.this$0;
        long j = this.$duration;
        int i = !z ? 1 : 0;
        Integer value = p0.LJIILJJIL.getValue();
        if (value != null && value.intValue() == i) {
            return;
        }
        p0.LJIILJJIL.postValue(Integer.valueOf(i));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(j);
        if (z) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.06Ya
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    UtilityKotlinExtentionsKt.LJIIIZ(p0.LIZJ);
                }
            });
        } else {
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.06YT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    UtilityKotlinExtentionsKt.LJIIIIZZ(p0.LIZJ);
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation, boolean z2) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    UtilityKotlinExtentionsKt.LJIIIZ(p0.LIZJ);
                }
            });
        }
        String strName = p0.LIZ.name();
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        replayPlayerVisibilityControllerWidget.Ig(strName, valueAnimatorOfFloat);
    }
}
