package com.bytedance.android.livesdk.chatroom.widget;

import X.C06YP;
import X.C1668706Yo;
import android.animation.Animator;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import java.util.ArrayList;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class LiveVisibilityControlWidget$handleLeftViews$1 extends FunctionReferenceImpl implements Function1<C06YP, Unit> {
    public final /* synthetic */ long $duration;
    public final /* synthetic */ boolean $entiretyVisible;
    public final /* synthetic */ LiveVisibilityControlWidget this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVisibilityControlWidget$handleLeftViews$1(boolean z, long j, LiveVisibilityControlWidget liveVisibilityControlWidget) {
        super(1, Intrinsics.Kotlin.class, "realHandle", "handleLeftViews$realHandle$16(ZJLcom/bytedance/android/livesdk/chatroom/widget/LiveVisibilityControlWidget;Lcom/bytedance/android/live/room/api/visibilitycontrol/LiveVisibilityControlItem;)V", 0);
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
    public final void invoke2(C06YP p0) {
        float fLJIIIZ;
        float fLJIIIZ2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        boolean z = this.$entiretyVisible;
        long j = this.$duration;
        LiveVisibilityControlWidget liveVisibilityControlWidget = this.this$0;
        boolean z2 = z;
        if (p0.LJIIIIZZ) {
            if (!z) {
                z2 = 1;
            } else {
                z2 = 0;
            }
        }
        int i = !z2;
        Integer value = p0.LJIILIIL.getValue();
        if (value != null && value.intValue() == i) {
            return;
        }
        p0.LJIILIIL.postValue(Integer.valueOf(i));
        float f = 0.0f;
        if (z2 != 0) {
            fLJIIIZ = 0.0f;
        } else {
            fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(-65);
        }
        int i2 = C1668706Yo.LIZIZ[p0.LJ.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                float fLJIIIZ3 = (liveVisibilityControlWidget.f6409t - p0.LJIIJJI) + UtilityKotlinExtentionsKt.LJIIIZ(p0.LJFF);
                if (j > 0) {
                    if (z2 != 0) {
                        fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(-65);
                    } else {
                        fLJIIIZ2 = 0.0f;
                    }
                    ((ArrayList) liveVisibilityControlWidget.v).add(liveVisibilityControlWidget.Jg(p0.LIZJ, fLJIIIZ2, fLJIIIZ, fLJIIIZ3, j));
                    return;
                }
                View view = p0.LIZJ;
                if (z2 == 0) {
                    f = fLJIIIZ3;
                }
                view.setTranslationX(f);
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (j > 0) {
            View view2 = p0.LIZJ;
            Animator animatorLg = liveVisibilityControlWidget.Lg(view2, j, view2.getTranslationX(), fLJIIIZ);
            View view3 = p0.LIZJ;
            if (z2 != 0) {
                f = 1.0f;
            }
            Animator animatorIg = liveVisibilityControlWidget.Ig(view3, f, j);
            ((ArrayList) liveVisibilityControlWidget.v).add(animatorLg);
            ((ArrayList) liveVisibilityControlWidget.v).add(animatorIg);
            return;
        }
        View view4 = p0.LIZJ;
        if (z2 != 0) {
            f = 1.0f;
        }
        view4.setAlpha(f);
        p0.LIZJ.setTranslationX(fLJIIIZ);
    }
}
