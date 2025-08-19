package com.bytedance.android.live.search.impl.search.helper;

import android.content.SharedPreferences;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;

/* loaded from: classes52.dex */
public final class LiveSearchSPHelper {
    public static final Lazy LIZ;
    public static final SharedPreferences.Editor LIZIZ;

    static {
        SharedPreferences.Editor editorEdit;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(199));
        LIZ = lazy;
        SharedPreferences sharedPreferences = (SharedPreferences) lazy.getValue();
        if (sharedPreferences != null) {
            editorEdit = sharedPreferences.edit();
        } else {
            editorEdit = null;
        }
        LIZIZ = editorEdit;
    }
}
