package com.bytedance.android.livesdk.chatroom.widget;

import X.C06YP;
import X.C1668706Yo;
import android.animation.Animator;
import android.view.View;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class LiveVisibilityControlWidget$handleBottomViews$1 extends FunctionReferenceImpl implements Function1<C06YP, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $entiretyVisible;
    public final /* synthetic */ LiveVisibilityControlWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVisibilityControlWidget$handleBottomViews$1(boolean z, LiveVisibilityControlWidget liveVisibilityControlWidget, long j) {
        super(1, Intrinsics.Kotlin.class, "realHandle", "handleBottomViews$realHandle$15(ZLcom/bytedance/android/livesdk/chatroom/widget/LiveVisibilityControlWidget;JLcom/bytedance/android/live/room/api/visibilitycontrol/LiveVisibilityControlItem;)V", 0);
        this.$entiretyVisible = z;
        this.this$0 = liveVisibilityControlWidget;
        this.$duration = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C06YP c06yp) {
        invoke2(c06yp);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C06YP p0) {
        int i;
        float fLJIIIZ;
        float fLJIIIZ2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        boolean z = this.$entiretyVisible;
        LiveVisibilityControlWidget liveVisibilityControlWidget = this.this$0;
        long j = this.$duration;
        boolean z2 = z;
        if (p0.LJIIIIZZ) {
            if (!z) {
                z2 = 1;
            } else {
                z2 = 0;
            }
        }
        int i2 = !z2;
        Integer value = p0.LJIILIIL.getValue();
        if (value != null && value.intValue() == i2) {
            return;
        }
        p0.LJIILIIL.postValue(Integer.valueOf(i2));
        DataCenter dataCenter = liveVisibilityControlWidget.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        if (DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            i = 55;
        } else {
            i = 105;
        }
        float f = 0.0f;
        if (z2 != 0) {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(i);
            fLJIIIZ2 = 0.0f;
        } else {
            fLJIIIZ = 0.0f;
            fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(i);
        }
        int i3 = C1668706Yo.LIZIZ[p0.LJ.ordinal()];
        if (i3 != 1) {
            if (i3 == 2) {
                float fLJIIIZ3 = (liveVisibilityControlWidget.s - p0.LJIIIZ) - UtilityKotlinExtentionsKt.LJIIIZ(p0.LJFF);
                if (j > 0) {
                    ((ArrayList) liveVisibilityControlWidget.v).add(liveVisibilityControlWidget.Kg(p0.LIZJ, fLJIIIZ, fLJIIIZ2, fLJIIIZ3, j));
                    return;
                } else {
                    View view = p0.LIZJ;
                    if (z2 == 0) {
                        f = fLJIIIZ3;
                    }
                    view.setTranslationY(f);
                    return;
                }
            }
            throw new NoWhenBranchMatchedException();
        }
        if (j > 0) {
            Animator animatorTh = liveVisibilityControlWidget.th(p0.LIZJ, j, fLJIIIZ, fLJIIIZ2);
            View view2 = p0.LIZJ;
            if (z2 != 0) {
                f = 1.0f;
            }
            Animator animatorIg = liveVisibilityControlWidget.Ig(view2, f, j);
            ((ArrayList) liveVisibilityControlWidget.v).add(animatorTh);
            ((ArrayList) liveVisibilityControlWidget.v).add(animatorIg);
            return;
        }
        View view3 = p0.LIZJ;
        if (z2 != 0) {
            f = 1.0f;
        }
        view3.setAlpha(f);
        p0.LIZJ.setTranslationY(fLJIIIZ2);
    }
}
