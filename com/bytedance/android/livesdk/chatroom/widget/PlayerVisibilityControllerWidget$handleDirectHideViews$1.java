package com.bytedance.android.livesdk.chatroom.widget;

import X.C06YQ;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final /* synthetic */ class PlayerVisibilityControllerWidget$handleDirectHideViews$1 extends FunctionReferenceImpl implements Function1<C06YQ, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $entiretyVisible;
    public final /* synthetic */ PlayerVisibilityControllerWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerVisibilityControllerWidget$handleDirectHideViews$1(boolean z, long j, PlayerVisibilityControllerWidget playerVisibilityControllerWidget) {
        super(1, Intrinsics.Kotlin.class, "realHandle", "handleDirectHideViews$realHandle(ZJLcom/bytedance/android/livesdk/chatroom/widget/PlayerVisibilityControllerWidget;Lcom/bytedance/android/livesdk/chatroom/vsplayer/model/VSPlayerViewControlItem;)V", 0);
        this.$entiretyVisible = z;
        this.$duration = j;
        this.this$0 = playerVisibilityControllerWidget;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C06YQ c06yq) {
        invoke2(c06yq);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final C06YQ p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        boolean z = this.$entiretyVisible;
        long j = this.$duration;
        PlayerVisibilityControllerWidget playerVisibilityControllerWidget = this.this$0;
        boolean z2 = z;
        if (p0.LJIIIIZZ) {
            if (!z) {
                z2 = 1;
            } else {
                z2 = 0;
            }
        }
        int i = !z2;
        Integer value = p0.LJIILJJIL.getValue();
        if (value != null && value.intValue() == i) {
            return;
        }
        p0.LJIILJJIL.postValue(Integer.valueOf(i));
        if (j > 0) {
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(j);
            if (z2 != 0) {
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.06Yb
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIL(p0.LIZJ);
                    }
                });
            } else {
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.06YU
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIJJ(p0.LIZJ);
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation, boolean z3) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIL(p0.LIZJ);
                    }
                });
            }
            List<Animator> list = playerVisibilityControllerWidget.u;
            Intrinsics.checkNotNull(valueAnimatorOfFloat);
            ((ArrayList) list).add(valueAnimatorOfFloat);
            return;
        }
        UtilityKotlinExtentionsKt.LJJII(p0.LIZJ, z2);
    }
}
