package com.bytedance.android.btm.bridge.bullet.support;

import android.view.View;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;

/* loaded from: classes26.dex */
public final class HybridViewClassManager {
    public static final HybridViewClassManager INSTANCE = new HybridViewClassManager();
    public static final Lazy viewClazzList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(59));

    private final List<Class<? extends View>> getViewClazzList() {
        return (List) viewClazzList$delegate.getValue();
    }

    public final List<Class<? extends View>> getViewList() {
        return getViewClazzList();
    }

    public final void addView(Class<? extends View> cls) {
        getViewClazzList().add(cls);
    }
}
