package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class SEI_DUPLICATE_REMOVE_ENABLE extends SSettingKey<Boolean> {
    public static final SEI_DUPLICATE_REMOVE_ENABLE INSTANCE = new SEI_DUPLICATE_REMOVE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public SEI_DUPLICATE_REMOVE_ENABLE() {
        Boolean bool = Boolean.TRUE;
        super("sei_duplicate_removal_enable", "SEI去重", bool, bool);
    }
}
