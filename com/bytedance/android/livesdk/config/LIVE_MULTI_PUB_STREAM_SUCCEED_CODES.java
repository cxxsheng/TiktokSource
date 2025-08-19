package com.bytedance.android.livesdk.config;

import com.bytedance.common.profilesdk.ProfileManager;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes.dex */
public final class LIVE_MULTI_PUB_STREAM_SUCCEED_CODES extends SSettingKey<List<? extends String>> {
    public static final LIVE_MULTI_PUB_STREAM_SUCCEED_CODES INSTANCE = new LIVE_MULTI_PUB_STREAM_SUCCEED_CODES();

    public LIVE_MULTI_PUB_STREAM_SUCCEED_CODES() {
        super("live_multi_pub_stream_succeed_codes", "跨房厅战公共流Result回调，处理为成功的返回码", CollectionsKt__CollectionsKt.mutableListOf("0", ProfileManager.VERSION, "2"), CollectionsKt__CollectionsKt.mutableListOf("0", ProfileManager.VERSION, "2"));
    }
}
