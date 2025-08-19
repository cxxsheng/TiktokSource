package com.bytedance.android.ec.hybrid.monitor;

import X.C0N7A;
import X.C5643021u;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS106S0201000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HybridRecyclerViewPerformanceMonitor extends RecyclerView.OnScrollListener {
    public final HybridMonitorSceneWrapper a;
    public boolean b;
    public final Lazy c;

    public HybridRecyclerViewPerformanceMonitor() {
        throw null;
    }

    static {
        new Object() { // from class: X.0N7K
        };
    }

    public HybridRecyclerViewPerformanceMonitor(HybridMonitorSceneWrapper monitorSceneWrapper) {
        Intrinsics.checkNotNullParameter(monitorSceneWrapper, "monitorSceneWrapper");
        this.a = monitorSceneWrapper;
        this.c = LazyKt__LazyJVMKt.lazy(new Function0<C0N7A>() { // from class: com.bytedance.android.ec.hybrid.monitor.HybridRecyclerViewPerformanceMonitor$fpsMonitor$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C0N7A invoke() {
                return new C0N7A(this.this$0.a);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C5643021u.LIZIZ(new ALambdaS106S0201000_14(this, recyclerView, i, 0));
    }
}
