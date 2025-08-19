package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LIVE_CORE_DISABLE_LOCAL_RENDER_FRAME extends SSettingKey<Boolean> {
    public static final LIVE_CORE_DISABLE_LOCAL_RENDER_FRAME INSTANCE = new LIVE_CORE_DISABLE_LOCAL_RENDER_FRAME();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_CORE_DISABLE_LOCAL_RENDER_FRAME() {
        Boolean bool = Boolean.TRUE;
        super("live_core_opt_disable_local_render_frame", "语音房停止冗余的mixFrame调用", bool, bool);
    }
}
