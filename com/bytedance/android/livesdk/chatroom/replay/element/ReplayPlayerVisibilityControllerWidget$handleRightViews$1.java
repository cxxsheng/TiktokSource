package com.bytedance.android.livesdk.chatroom.replay.element;

import X.C06YQ;
import X.C1668806Yp;
import android.animation.Animator;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class ReplayPlayerVisibilityControllerWidget$handleRightViews$1 extends FunctionReferenceImpl implements Function1<C06YQ, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $visible;
    public final /* synthetic */ ReplayPlayerVisibilityControllerWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayPlayerVisibilityControllerWidget$handleRightViews$1(boolean z, ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget, long j) {
        super(1, Intrinsics.Kotlin.class, "realHandle", "handleRightViews$realHandle$17(ZLcom/bytedance/android/livesdk/chatroom/replay/element/ReplayPlayerVisibilityControllerWidget;JLcom/bytedance/android/livesdk/chatroom/vsplayer/model/VSPlayerViewControlItem;)V", 0);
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
    public final void invoke2(C06YQ p0) {
        float fLIZIZ;
        float fLIZIZ2;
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
        float f = 0.0f;
        if (z) {
            fLIZIZ = 0.0f;
        } else {
            fLIZIZ = UtilityKotlinExtentionsKt.LIZIZ(65);
        }
        int i2 = C1668806Yp.LIZIZ[p0.LJ.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                float fLIZIZ3 = (replayPlayerVisibilityControllerWidget.f6294t - p0.LJIIL) - UtilityKotlinExtentionsKt.LIZIZ(p0.LJFF);
                if (z) {
                    fLIZIZ2 = UtilityKotlinExtentionsKt.LIZIZ(65);
                } else {
                    fLIZIZ2 = 0.0f;
                }
                replayPlayerVisibilityControllerWidget.Ig(p0.LIZ.name(), replayPlayerVisibilityControllerWidget.th(p0.LIZJ, fLIZIZ2, fLIZIZ, fLIZIZ3, j));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        View view = p0.LIZJ;
        Animator animatorVh = replayPlayerVisibilityControllerWidget.vh(view, j, view.getTranslationX(), fLIZIZ);
        View view2 = p0.LIZJ;
        if (z) {
            f = 1.0f;
        }
        Animator animatorLg = replayPlayerVisibilityControllerWidget.Lg(view2, f, j);
        replayPlayerVisibilityControllerWidget.Ig(p0.LIZ.name(), animatorVh);
        replayPlayerVisibilityControllerWidget.Ig(p0.LIZ.name(), animatorLg);
    }
}
