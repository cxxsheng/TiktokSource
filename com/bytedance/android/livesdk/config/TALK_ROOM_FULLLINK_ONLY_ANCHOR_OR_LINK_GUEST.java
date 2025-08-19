package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;

/* loaded from: classes8.dex */
public final class TALK_ROOM_FULLLINK_ONLY_ANCHOR_OR_LINK_GUEST extends SettingKey<Boolean> {
    public static final TALK_ROOM_FULLLINK_ONLY_ANCHOR_OR_LINK_GUEST INSTANCE = new TALK_ROOM_FULLLINK_ONLY_ANCHOR_OR_LINK_GUEST();

    /* JADX WARN: Illegal instructions before constructor call */
    public TALK_ROOM_FULLLINK_ONLY_ANCHOR_OR_LINK_GUEST() {
        Boolean bool = Boolean.TRUE;
        super("talk_room_fulllink_only_anchor_or_link_guest", "多人场景全链路仅主播/连线嘉宾上报", bool, bool);
    }
}
