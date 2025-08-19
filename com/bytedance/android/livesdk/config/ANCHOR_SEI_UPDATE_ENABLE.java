package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class ANCHOR_SEI_UPDATE_ENABLE extends SSettingKey<Boolean> {
    public static final ANCHOR_SEI_UPDATE_ENABLE INSTANCE = new ANCHOR_SEI_UPDATE_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public ANCHOR_SEI_UPDATE_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("anchor_pk_update_enable", "PK，主播连线，双人聊的SEI更新间隔降低为1s", bool, bool);
    }
}
