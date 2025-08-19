package com.bytedance.android.livesdk.chatroom.utils;

import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes34.dex */
public final class VideoProbeConvertUtil {
    public static final Companion Companion = new Companion();
    public static final Map<String, String> LIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("uhd_high", "uhd"), TuplesKt.to("uhd", "uhd"), TuplesKt.to("hd_high", "hd"), TuplesKt.to("hd", "hd"), TuplesKt.to("sd_high", "sd"), TuplesKt.to("sd", "sd"), TuplesKt.to("ld_high", "ld"), TuplesKt.to("ld", "ld"));

    public static final class Companion {
        public final Map<String, String> getMap() {
            return VideoProbeConvertUtil.LIZ;
        }
    }
}
