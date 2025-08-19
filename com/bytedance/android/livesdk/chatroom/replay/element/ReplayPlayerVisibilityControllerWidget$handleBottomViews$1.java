package com.bytedance.android.livesdk.chatroom.replay.element;

import X.C06YQ;
import X.C1668806Yp;
import android.animation.Animator;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class ReplayPlayerVisibilityControllerWidget$handleBottomViews$1 extends FunctionReferenceImpl implements Function1<C06YQ, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $visible;
    public final /* synthetic */ ReplayPlayerVisibilityControllerWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayPlayerVisibilityControllerWidget$handleBottomViews$1(boolean z, ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget, long j) {
        super(1, Intrinsics.Kotlin.class, "realHandle", "handleBottomViews$realHandle$15(ZLcom/bytedance/android/livesdk/chatroom/replay/element/ReplayPlayerVisibilityControllerWidget;JLcom/bytedance/android/livesdk/chatroom/vsplayer/model/VSPlayerViewControlItem;)V", 0);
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
        int i;
        float fLIZIZ;
        float fLIZIZ2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        boolean z = this.$visible;
        ReplayPlayerVisibilityControllerWidget replayPlayerVisibilityControllerWidget = this.this$0;
        long j = this.$duration;
        int i2 = !z ? 1 : 0;
        Integer value = p0.LJIILJJIL.getValue();
        if (value != null && value.intValue() == i2) {
            return;
        }
        p0.LJIILJJIL.postValue(Integer.valueOf(i2));
        DataCenter dataCenter = replayPlayerVisibilityControllerWidget.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            i = 55;
        } else {
            i = 105;
        }
        float f = 0.0f;
        if (z) {
            fLIZIZ = UtilityKotlinExtentionsKt.LIZIZ(i);
            fLIZIZ2 = 0.0f;
        } else {
            fLIZIZ = 0.0f;
            fLIZIZ2 = UtilityKotlinExtentionsKt.LIZIZ(i);
        }
        int i3 = C1668806Yp.LIZIZ[p0.LJ.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                float fLIZIZ3 = (replayPlayerVisibilityControllerWidget.r - p0.LJIIIZ) - UtilityKotlinExtentionsKt.LIZIZ(p0.LJFF);
                if (p0.LJIILIIL) {
                    if (z) {
                        fLIZIZ = fLIZIZ3;
                    } else {
                        fLIZIZ = 0.0f;
                        f = fLIZIZ3;
                    }
                } else {
                    f = fLIZIZ2;
                }
                replayPlayerVisibilityControllerWidget.Ig(p0.LIZ.name(), replayPlayerVisibilityControllerWidget.uh(p0.LIZJ, fLIZIZ, f, fLIZIZ3, j));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Animator animatorWh = replayPlayerVisibilityControllerWidget.wh(p0.LIZJ, j, fLIZIZ, fLIZIZ2);
        View view = p0.LIZJ;
        if (z) {
            f = 1.0f;
        }
        Animator animatorLg = replayPlayerVisibilityControllerWidget.Lg(view, f, j);
        replayPlayerVisibilityControllerWidget.Ig(p0.LIZ.name(), animatorWh);
        replayPlayerVisibilityControllerWidget.Ig(p0.LIZ.name(), animatorLg);
    }
}
