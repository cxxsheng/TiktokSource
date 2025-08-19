package com.bytedance.android.live.broadcastgame.opengame.utils;

import X.C1465310o7q;
import Y.AConsumerS117S0100000_30;
import android.graphics.PointF;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchyBuilder;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class KtExtensionKt {
    public static final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        C1465310o7q.LJI(str, "");
    }

    public static final <T> Disposable LIZIZ(Observable<T> observable, Function1<? super T, Unit> function1) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        Disposable disposableSubscribe = observable.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS893S0100000_9((Function1) function1, 10), 297), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(69), 297));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    public static void LIZ(SimpleDraweeView simpleDraweeView, String str, PointF focusPoint, float f, float f2, float f3, float f4, int i) {
        ScalingUtils.ScaleType scaleType;
        if ((i & 2) != 0) {
            scaleType = ScalingUtils.ScaleType.FOCUS_CROP;
        } else {
            scaleType = null;
        }
        if ((i & 4) != 0) {
            focusPoint = new PointF(0.5f, 0.5f);
        }
        if ((i & 8) != 0) {
            f = 0.0f;
        }
        if ((i & 16) != 0) {
            f2 = 0.0f;
        }
        if ((i & 32) != 0) {
            f3 = 0.0f;
        }
        if ((i & 64) != 0) {
            f4 = 0.0f;
        }
        Intrinsics.checkNotNullParameter(simpleDraweeView, "<this>");
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        Intrinsics.checkNotNullParameter(focusPoint, "focusPoint");
        if (str != null && str.length() != 0) {
            GenericDraweeHierarchyBuilder genericDraweeHierarchyBuilder = new GenericDraweeHierarchyBuilder(simpleDraweeView.getResources());
            genericDraweeHierarchyBuilder.setActualImageScaleType(scaleType);
            genericDraweeHierarchyBuilder.setActualImageFocusPoint(focusPoint);
            genericDraweeHierarchyBuilder.setRoundingParams(RoundingParams.fromCornersRadii(f, f2, f3, f4));
            simpleDraweeView.setHierarchy(genericDraweeHierarchyBuilder.build());
            simpleDraweeView.setImageURI(str);
            return;
        }
        simpleDraweeView.setImageResource(R.color.white);
    }
}
