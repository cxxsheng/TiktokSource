package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class LINK_SEI_UID_SHRINK extends SSettingKey<Boolean> {
    public static final LINK_SEI_UID_SHRINK INSTANCE = new LINK_SEI_UID_SHRINK();

    /* JADX WARN: Illegal instructions before constructor call */
    public LINK_SEI_UID_SHRINK() {
        Boolean bool = Boolean.TRUE;
        super("live_chatroom_sei_fields_simplify_uid", "是否开启聊天室sei中uid精简", bool, bool);
    }
}
