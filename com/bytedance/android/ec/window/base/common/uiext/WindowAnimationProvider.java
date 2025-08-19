package com.bytedance.android.ec.window.base.common.uiext;

import android.view.animation.Animation;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.reflect.KFunction;

/* loaded from: classes44.dex */
public final class WindowAnimationProvider {
    public static final Map<Integer, KFunction<Animation>> LIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(1, WindowAnimationProvider$generators$1.INSTANCE), TuplesKt.to(2, WindowAnimationProvider$generators$2.INSTANCE), TuplesKt.to(4, WindowAnimationProvider$generators$3.INSTANCE));
}
