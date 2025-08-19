package com.bytedance.android.anniex.lite.flow.base.dispatch;

/* loaded from: classes26.dex */
public enum FlowTaskType {
    RouterInitTask("router_init_task"),
    EnginePreloadTask("engine_preload_task");

    public final String type;

    public final String getType() {
        return this.type;
    }

    FlowTaskType(String str) {
        this.type = str;
    }
}
