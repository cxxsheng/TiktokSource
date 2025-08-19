package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class INTERACT_SEI_UID_DISABLE extends SSettingKey<Boolean> {
    public static final INTERACT_SEI_UID_DISABLE INSTANCE = new INTERACT_SEI_UID_DISABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public INTERACT_SEI_UID_DISABLE() {
        Boolean bool = Boolean.FALSE;
        super("interact_sei_uid_disabled", "sei中是否使用uid", bool, bool);
    }
}
