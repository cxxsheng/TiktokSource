package com.bytedance.android.livesdk.config;

/* loaded from: classes8.dex */
public final class VIDEO_TALK_POS_SEI_ENABLE extends SSettingKey<Boolean> {
    public static final VIDEO_TALK_POS_SEI_ENABLE INSTANCE = new VIDEO_TALK_POS_SEI_ENABLE();

    /* JADX WARN: Illegal instructions before constructor call */
    public VIDEO_TALK_POS_SEI_ENABLE() {
        Boolean bool = Boolean.FALSE;
        super("video_talk_pos_sei_enable", "pos字段为空时是否写入sei", bool, bool);
    }
}
