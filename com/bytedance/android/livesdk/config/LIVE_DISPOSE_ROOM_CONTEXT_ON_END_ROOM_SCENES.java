package com.bytedance.android.livesdk.config;

import java.util.List;

/* loaded from: classes23.dex */
public final class LIVE_DISPOSE_ROOM_CONTEXT_ON_END_ROOM_SCENES extends SSettingKey<List<? extends String>> {
    public static final LIVE_DISPOSE_ROOM_CONTEXT_ON_END_ROOM_SCENES INSTANCE = new LIVE_DISPOSE_ROOM_CONTEXT_ON_END_ROOM_SCENES();

    /* JADX WARN: Illegal instructions before constructor call */
    public LIVE_DISPOSE_ROOM_CONTEXT_ON_END_ROOM_SCENES() {
        List<String> list = LiveSettingConstants.LIZ;
        super("live_dispose_room_context_on_end_room_scenes", "在特定场景下endRoom时补充调用disposeDataContext", list, list);
    }
}
