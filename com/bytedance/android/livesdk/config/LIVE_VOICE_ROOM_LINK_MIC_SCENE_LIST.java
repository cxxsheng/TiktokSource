package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes12.dex */
public final class LIVE_VOICE_ROOM_LINK_MIC_SCENE_LIST extends SettingKey<List<? extends String>> {
    public static final LIVE_VOICE_ROOM_LINK_MIC_SCENE_LIST INSTANCE = new LIVE_VOICE_ROOM_LINK_MIC_SCENE_LIST();

    public LIVE_VOICE_ROOM_LINK_MIC_SCENE_LIST() {
        super("live_voice_room_link_mic_scene_list", "语音房连麦场景列表", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"5", GeckoXAdapter.DEFAULT_BUCKET_ID, "16"}), CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"5", GeckoXAdapter.DEFAULT_BUCKET_ID, "16"}));
    }
}
