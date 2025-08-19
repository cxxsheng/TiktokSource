package com.bytedance.android.gamecp.common.utils;

import Y.AFunctionS462S0100000_29;
import android.view.View;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class ViewDrawUtils {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Observable map = Observable.just(1).map(new AFunctionS462S0100000_29((Function1) new ALambdaS885S0100000_1(view, 7), 0));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
