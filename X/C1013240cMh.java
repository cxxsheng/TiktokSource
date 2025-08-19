package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013240cMh {
    public static String LIZ;
    public static String LIZIZ;

    public static void LIZLLL(int i) {
        CrashlyticsWrapper.log(4, "HotSpotChannelDiskCache", "HotSpotChannelStatus: code = " + i);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", LIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_cache_refresh_status", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.cache.HotSpotChannelCacheMonitor", "com.ss.android.ugc.aweme.hotspot.xtab.cache.HotSpotChannelCacheMonitor", "onStatus", "(I)V", "0");
    }

    public static void LIZIZ(int i, Integer num, String str) {
        int iIntValue;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HotSpotChannelCacheError: code = ");
        sb.append(i);
        CrashlyticsWrapper.log(6, "HotSpotChannelDiskCache", StringBuilderCache.release(sb));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        LIZJ(i, iIntValue, str);
    }

    public static void LIZJ(int i, int i2, String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("aweme_id", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_method", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("cache_from", i2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_aweme_cache_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.cache.HotSpotChannelCacheMonitor", "com.ss.android.ugc.aweme.hotspot.xtab.cache.HotSpotChannelCacheMonitor", "onResultEvent", "(ILjava/lang/String;I)V", "0");
    }

    public static void LIZ(int i, int i2, String type, Throwable th) {
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("from", i);
        eventMapBuilderNewBuilder.appendParam("type", type);
        eventMapBuilderNewBuilder.appendParam("status", i2);
        eventMapBuilderNewBuilder.appendParam("error_msg", th);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_channel_cache_rw_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.cache.HotSpotChannelCacheMonitor", "com.ss.android.ugc.aweme.hotspot.xtab.cache.HotSpotChannelCacheMonitor", "onCacheRw", "(ILjava/lang/String;ILjava/lang/Throwable;)V", "0");
    }
}
