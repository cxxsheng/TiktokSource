package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class TALK_ROOM_FULLLINK_DISABLE_LIST extends SettingKey<List<? extends String>> {
    public static final TALK_ROOM_FULLLINK_DISABLE_LIST INSTANCE = new TALK_ROOM_FULLLINK_DISABLE_LIST();

    public TALK_ROOM_FULLLINK_DISABLE_LIST() {
        super("talk_room_fulllink_disable_list", "多人场景全链路上报屏蔽名单，命中的不上报", new ArrayList(), new ArrayList());
    }
}
