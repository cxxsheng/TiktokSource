package com.bytedance.android.ec.adapter.impl.adapters;

import com.bytedance.android.ec.adapter.api.IUxTracerAdapter;
import com.bytedance.android.livesdkapi.service.ILiveUxTracer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class UxTracerAdapter implements IUxTracerAdapter {
    public static final UxTracerAdapter LIZ = new UxTracerAdapter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(14));

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final void report() {
        LIZ().report();
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final void reset() {
        LIZ().reset();
    }

    public static ILiveUxTracer LIZ() {
        return (ILiveUxTracer) LIZIZ.getValue();
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final Object getArgument(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return LIZ().getArgument(key);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final long getDirectDuration(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return LIZ().getDirectDuration(name);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final long getSingleTimeStamp(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LIZ().getSingleTimeStamp(scene);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final void recordSingleTimeStamp(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZ().recordSingleTimeStamp(scene);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final void setBeforeReportCallback(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZ().setBeforeReportCallback(callback);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final void setArgument(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        LIZ().setArgument(key, obj);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final void traceDirectDuration(String name, long j) {
        Intrinsics.checkNotNullParameter(name, "name");
        LIZ().traceDirectDuration(name, j);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final long getTimeStamp(String scene, String milestone) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(milestone, "milestone");
        return LIZ().getTimeStamp(scene, milestone);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final void recordTimeStamp(String scene, String milestone) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(milestone, "milestone");
        LIZ().recordTimeStamp(scene, milestone);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final long getSceneDurationMs(String scene, String start, String end) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        return LIZ().getSceneDurationMs(scene, start, end);
    }

    @Override // com.bytedance.android.ec.adapter.api.IUxTracerAdapter
    public final void markDurationForReport(String name, String sceneStart, String milestoneStart, String sceneEnd, String mileStoneEnd) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sceneStart, "sceneStart");
        Intrinsics.checkNotNullParameter(milestoneStart, "milestoneStart");
        Intrinsics.checkNotNullParameter(sceneEnd, "sceneEnd");
        Intrinsics.checkNotNullParameter(mileStoneEnd, "mileStoneEnd");
        LIZ().markDurationForReport(name, sceneStart, milestoneStart, sceneEnd, mileStoneEnd);
    }
}
