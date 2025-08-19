package com.bytedance.android.livesdk.config;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes8.dex */
public final class LIVE_PUSH_STREAM_SIZE_MAP extends SSettingKey<Map<String, ? extends String>> {
    public static final LIVE_PUSH_STREAM_SIZE_MAP INSTANCE = new LIVE_PUSH_STREAM_SIZE_MAP();

    public LIVE_PUSH_STREAM_SIZE_MAP() {
        super("live_push_stream_size_map", "推流尺寸", MapsKt__MapsKt.hashMapOf(TuplesKt.to("1920", "1088"), TuplesKt.to("1280", "720"), TuplesKt.to("960", "544"), TuplesKt.to("864", "480")), MapsKt__MapsKt.hashMapOf(TuplesKt.to("1920", "1088"), TuplesKt.to("1280", "720"), TuplesKt.to("960", "544"), TuplesKt.to("864", "480")), true);
    }
}
