package com.bytedance.android.livesdk.chatroom.widget;

import X.C06YP;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final /* synthetic */ class LiveVisibilityControlWidget$handleAlphaViews$1 extends FunctionReferenceImpl implements Function1<C06YP, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $entiretyVisible;
    public final /* synthetic */ LiveVisibilityControlWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVisibilityControlWidget$handleAlphaViews$1(boolean z, long j, LiveVisibilityControlWidget liveVisibilityControlWidget) {
        super(1, Intrinsics.Kotlin.class, "realHandle", "handleAlphaViews$realHandle$13(ZJLcom/bytedance/android/livesdk/chatroom/widget/LiveVisibilityControlWidget;Lcom/bytedance/android/live/room/api/visibilitycontrol/LiveVisibilityControlItem;)V", 0);
        this.$entiretyVisible = z;
        this.$duration = j;
        this.this$0 = liveVisibilityControlWidget;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C06YP c06yp) {
        invoke2(c06yp);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final C06YP p0) {
        float f;
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        boolean z2 = this.$entiretyVisible;
        long j = this.$duration;
        LiveVisibilityControlWidget liveVisibilityControlWidget = this.this$0;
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
        Integer value = p0.LJIILIIL.getValue();
        if (value != null && value.intValue() == i) {
            return;
        }
        p0.LJIILIIL.postValue(Integer.valueOf(i));
        if (j > 0) {
            Animator animatorIg = liveVisibilityControlWidget.Ig(p0.LIZJ, f, j);
            if (z != 0) {
                TimonTransmit.android_animation_Animator_addListener(animatorIg, new AnimatorListenerAdapter() { // from class: X.06Yc
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIL(p0.LIZJ);
                    }
                });
            } else {
                TimonTransmit.android_animation_Animator_addListener(animatorIg, new AnimatorListenerAdapter() { // from class: X.06Yd
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        UtilityKotlinExtentionsKt.LJIJJ(p0.LIZJ);
                    }
                });
            }
            ((ArrayList) liveVisibilityControlWidget.v).add(animatorIg);
            return;
        }
        p0.LIZJ.setAlpha(f);
        UtilityKotlinExtentionsKt.LJJII(p0.LIZJ, z);
    }
}
