package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes52.dex */
public final class INETRACT_GUEST_FRAME_OPT extends SettingKey<Boolean> {
    public static final INETRACT_GUEST_FRAME_OPT INSTANCE = new INETRACT_GUEST_FRAME_OPT();

    /* JADX WARN: Illegal instructions before constructor call */
    public INETRACT_GUEST_FRAME_OPT() {
        Boolean bool = Boolean.FALSE;
        super("interact_guest_frame_opt", "首帧优化开关", bool, bool);
    }
}
