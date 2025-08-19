package com.bytedance.android.livesdk.chatroom.widget;

import X.C06YQ;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdk.interactivity.api.monitor.PublicScreenTraceMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final /* synthetic */ class PlayerVisibilityControllerWidget$handleAlphaViews$1 extends FunctionReferenceImpl implements Function1<C06YQ, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $entiretyVisible;
    public final /* synthetic */ PlayerVisibilityControllerWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayerVisibilityControllerWidget$handleAlphaViews$1(boolean z, long j, PlayerVisibilityControllerWidget playerVisibilityControllerWidget) {
        super(1, Intrinsics.Kotlin.class, "realHandle", "handleAlphaViews$realHandle$14(ZJLcom/bytedance/android/livesdk/chatroom/widget/PlayerVisibilityControllerWidget;Lcom/bytedance/android/livesdk/chatroom/vsplayer/model/VSPlayerViewControlItem;)V", 0);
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
        float f;
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        boolean z2 = this.$entiretyVisible;
        long j = this.$duration;
        PlayerVisibilityControllerWidget playerVisibilityControllerWidget = this.this$0;
        boolean z3 = z2;
        boolean z4 = z2;
        if (p0.LJIIIIZZ) {
            if (!z2) {
                z3 = true;
                f = 1.0f;
                z = z3;
            } else {
                z4 = false;
                f = 0.0f;
                z = z4;
            }
        } else if (z2) {
            f = 1.0f;
            z = z3;
        } else {
            f = 0.0f;
            z = z4;
        }
        int i = !z;
        Integer value = p0.LJIILJJIL.getValue();
        if (value != null && value.intValue() == i) {
            return;
        }
        p0.LJIILJJIL.postValue(Integer.valueOf(i));
        if (j > 0) {
            Animator animatorJg = playerVisibilityControllerWidget.Jg(p0.LIZJ, f, j);
            if (z != 0) {
                TimonTransmit.android_animation_Animator_addListener(animatorJg, new AnimatorListenerAdapter() { // from class: X.06YR
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIL(p0.LIZJ);
                        if (PlayerViewControl.KEY.TextMessage == p0.LIZ) {
                            PublicScreenTraceMonitor.LJII("Tetromino", "vs", null, true);
                        }
                    }
                });
            } else {
                TimonTransmit.android_animation_Animator_addListener(animatorJg, new AnimatorListenerAdapter() { // from class: X.06YS
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIJJ(p0.LIZJ);
                        if (PlayerViewControl.KEY.TextMessage == p0.LIZ) {
                            PublicScreenTraceMonitor.LJII("Tetromino", "vs", null, false);
                        }
                    }
                });
            }
            ((ArrayList) playerVisibilityControllerWidget.u).add(animatorJg);
            return;
        }
        p0.LIZJ.setAlpha(f);
        UtilityKotlinExtentionsKt.LJJII(p0.LIZJ, z);
    }
}
