package X;

import android.net.Uri;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.ugc.aweme.ChanFeedLiveStruct;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2203141B4j {
    /* JADX WARN: Removed duplicated region for block: B:23:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(java.lang.Throwable r1) {
        /*
            if (r1 == 0) goto L38
            boolean r0 = r1 instanceof com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException
            if (r0 == 0) goto Ld
            r0 = 2000(0x7d0, float:2.803E-42)
        L8:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            return r0
        Ld:
            boolean r0 = r1 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L26
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r1 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r1
            int r0 = r1.getStatusCode()
            if (r0 <= 0) goto L1c
            int r0 = r0 + 3000
            goto L8
        L1c:
            int r0 = r1.getCronetInternalErrorCode()
            if (r0 >= 0) goto L23
            int r0 = -r0
        L23:
            int r0 = r0 + 4000
            goto L8
        L26:
            boolean r0 = r1 instanceof com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException
            if (r0 == 0) goto L35
            com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException r1 = (com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException) r1
            int r0 = r1.getStatusCode()
            if (r0 <= 0) goto L38
            int r0 = r0 + 3000
            goto L8
        L35:
            r0 = 1000(0x3e8, float:1.401E-42)
            goto L8
        L38:
            r0 = 0
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2203141B4j.LIZIZ(java.lang.Throwable):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.bytedance.retrofit2.SsResponse<com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse> r30, long r31, com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams r33, long r34, long r36) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2203141B4j.LIZ(com.bytedance.retrofit2.SsResponse, long, com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams, long, long):void");
    }

    public static final void LJFF(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, int i8, int i9) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("visible", i);
        eventMapBuilderNewBuilder.appendParam("is_feed_cache", 1);
        eventMapBuilderNewBuilder.appendParam("cache_strategy", i2);
        eventMapBuilderNewBuilder.appendParam("cache_source", i3);
        eventMapBuilderNewBuilder.appendParam("cache_error_code", i4);
        eventMapBuilderNewBuilder.appendParam("cache_used_gap", i5);
        eventMapBuilderNewBuilder.appendParam("cache_expiration", i6);
        eventMapBuilderNewBuilder.appendParam("cache_count", i7);
        eventMapBuilderNewBuilder.appendParam("first_invisible_index", i8);
        eventMapBuilderNewBuilder.appendParam("cache_wait_time", j);
        eventMapBuilderNewBuilder.appendParam("cache_from_cache_event", i9);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mediumvideo_cache_visibility", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "sendPagePerfVisibleEvent", "(IIIIIIIIIJI)V", ProfileManager.VERSION);
    }

    public static void LIZJ(Uri uri, boolean z, long j, Throwable th, String str, long j2, Integer num, Integer num2, Integer num3, Integer num4, int i) {
        String string;
        Integer num5 = num4;
        Integer num6 = num2;
        Integer num7 = num;
        String str2 = str;
        Integer num8 = null;
        if ((i & 8) != 0) {
            th = null;
        }
        String str3 = "";
        if ((i & 16) != 0) {
            str2 = "";
        }
        if ((i & 64) != 0) {
            num7 = -1;
        }
        if ((i & 128) != 0) {
            num6 = -1;
        }
        if ((i & 256) == 0) {
            num8 = num3;
        }
        if ((i & 512) != 0) {
            num5 = -2;
        }
        HashSet<String> hashSet = C963280b47.LIZ;
        if (!hashSet.contains(String.valueOf(uri))) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("url", String.valueOf(uri));
            if (th != null && (string = th.toString()) != null) {
                str3 = string;
            }
            eventMapBuilderNewBuilder.appendParam("error_desc", str3);
            eventMapBuilderNewBuilder.appendParam("error_code", LIZIZ(th));
            eventMapBuilderNewBuilder.appendParam("width", num7);
            eventMapBuilderNewBuilder.appendParam("height", num6);
            eventMapBuilderNewBuilder.appendParam("is_cache_aid", str2);
            eventMapBuilderNewBuilder.appendParam("timing_to_app_start", j2);
            eventMapBuilderNewBuilder.appendParam("show_order", num8);
            eventMapBuilderNewBuilder.appendParam("image_origin", num5);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_image_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "sendCacheCoverDownLoadEvent", "(Landroid/net/Uri;ZJLjava/lang/Throwable;Ljava/lang/String;JLjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;)V", ProfileManager.VERSION);
            hashSet.add(String.valueOf(uri));
        }
    }

    public static void LIZLLL(Aweme aweme, Uri uri, boolean z, Integer num, Integer num2, long j, int i, long j2, float f, float f2, Throwable th, String str, long j3, Map extra, Integer num3, int i2) {
        String string;
        int iMin;
        Pair<String, String> pairLIZIZ;
        Long lValueOf;
        ChanFeedLiveStruct chanFeedLiveStruct;
        ChanFeedLiveStruct chanFeedLiveStruct2;
        Long lValueOf2;
        Long lValueOf3;
        ChanFeedLiveStruct chanFeedLiveStruct3;
        Episode episode;
        String string2;
        int iIntValue;
        String first;
        ChanFeedVideoStruct chanFeedVideoStruct;
        String second;
        Long lValueOf4;
        IRoom liveRoom;
        String str2 = str;
        Integer num4 = num3;
        String str3 = null;
        if ((i2 & 1024) != 0) {
            th = null;
        }
        String str4 = "";
        if ((i2 & 2048) != 0) {
            str2 = "";
        }
        if ((i2 & 16384) != 0) {
            num4 = null;
        }
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (!C963290b48.LIZ.contains(String.valueOf(uri))) {
            if (num == null || num2 == null) {
                string = "";
                iMin = 0;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append(num);
                sb.append('_');
                sb.append(num2);
                string = sb.toString();
                iMin = Math.min(num.intValue(), num2.intValue());
            }
            if (C942350aWM.LJFF(aweme)) {
                if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
                    lValueOf4 = Long.valueOf(liveRoom.getId());
                } else {
                    lValueOf4 = null;
                }
                pairLIZIZ = new Pair<>("live", String.valueOf(lValueOf4));
            } else if (C942350aWM.LJI(aweme)) {
                if (aweme != null && (chanFeedLiveStruct3 = aweme.chanFeedLive) != null && (episode = chanFeedLiveStruct3.replay) != null) {
                    lValueOf3 = Long.valueOf(episode.id);
                } else {
                    lValueOf3 = null;
                }
                pairLIZIZ = new Pair<>("live", String.valueOf(lValueOf3));
            } else if (C942350aWM.LIZLLL(aweme)) {
                if (aweme != null && (chanFeedLiveStruct2 = aweme.chanFeedLive) != null && C0BI2.LIZ(chanFeedLiveStruct2)) {
                    ChanFeedLiveStruct chanFeedLiveStruct4 = aweme.chanFeedLive;
                    if (chanFeedLiveStruct4 != null) {
                        lValueOf2 = Long.valueOf(chanFeedLiveStruct4.ticketId);
                    } else {
                        lValueOf2 = null;
                    }
                    pairLIZIZ = new Pair<>("live", String.valueOf(lValueOf2));
                } else {
                    if (aweme != null && (chanFeedLiveStruct = aweme.chanFeedLive) != null) {
                        lValueOf = Long.valueOf(chanFeedLiveStruct.appointmentId);
                    } else {
                        lValueOf = null;
                    }
                    pairLIZIZ = new Pair<>("live", String.valueOf(lValueOf));
                }
            } else {
                pairLIZIZ = C1689420txJ.LIZIZ(aweme);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("size", string);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam("url", String.valueOf(uri));
            if (th == null || (string2 = th.toString()) == null) {
                string2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("error_desc", string2);
            eventMapBuilderNewBuilder.appendParam("error_code", LIZIZ(th));
            eventMapBuilderNewBuilder.appendParam("image_origin", i);
            int iIntValue2 = -1;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            eventMapBuilderNewBuilder.appendParam("width", iIntValue);
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            }
            eventMapBuilderNewBuilder.appendParam("height", iIntValue2);
            if (pairLIZIZ == null || (first = pairLIZIZ.getFirst()) == null) {
                first = "";
            }
            eventMapBuilderNewBuilder.appendParam("data_type", first);
            if (pairLIZIZ != null && (second = pairLIZIZ.getSecond()) != null) {
                str4 = second;
            }
            eventMapBuilderNewBuilder.appendParam("id", str4);
            eventMapBuilderNewBuilder.appendParam("definition", iMin);
            eventMapBuilderNewBuilder.appendParam("first_page_loaded_time", j2);
            eventMapBuilderNewBuilder.appendParam("move_up_distance", Float.valueOf(f));
            eventMapBuilderNewBuilder.appendParam("move_distance", Float.valueOf(f2));
            eventMapBuilderNewBuilder.appendParam("is_cache_aid", str2);
            eventMapBuilderNewBuilder.appendParam("timing_to_app_start", j3);
            if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                str3 = chanFeedVideoStruct.source;
            }
            eventMapBuilderNewBuilder.appendParam("video_source", str3);
            eventMapBuilderNewBuilder.appendParam("card_type", C1689420txJ.LIZ(aweme));
            eventMapBuilderNewBuilder.appendParam("show_order", num4);
            for (Map.Entry entry : extra.entrySet()) {
                eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_image_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "sendCoverLoadEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Landroid/net/Uri;ZLjava/lang/Integer;Ljava/lang/Integer;JIJFFLjava/lang/Throwable;Ljava/lang/String;JLjava/util/Map;Ljava/lang/Integer;)V", ProfileManager.VERSION);
            C963290b48.LIZ.add(String.valueOf(uri));
        }
    }

    public static final void LJ(int i, int i2, String errorDesc, String logPb, int i3, String provider, int i4, int i5, long j, boolean z, int i6, int i7, int i8, String resp_from, String req_pull_type, int i9, long j2, long j3, int i10, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        Intrinsics.checkNotNullParameter(logPb, "logPb");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(resp_from, "resp_from");
        Intrinsics.checkNotNullParameter(req_pull_type, "req_pull_type");
        C21331418Td.LIZIZ("req_pull_type: " + req_pull_type + ", preload_type: " + i9);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("error_code", i2);
        eventMapBuilderNewBuilder.appendParam("error_desc", errorDesc);
        eventMapBuilderNewBuilder.appendParam("log_pb", logPb);
        eventMapBuilderNewBuilder.appendParam("aweme_count", i5);
        eventMapBuilderNewBuilder.appendParam("page_num", i3);
        eventMapBuilderNewBuilder.appendParam("provider", provider);
        eventMapBuilderNewBuilder.appendParam("feed_type", i4);
        eventMapBuilderNewBuilder.appendParam("timing_total", j);
        eventMapBuilderNewBuilder.appendParam("is_inserted", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("total_cost", i6);
        eventMapBuilderNewBuilder.appendParam("pack_cost", i7);
        eventMapBuilderNewBuilder.appendParam("sort_cost", i8);
        eventMapBuilderNewBuilder.appendParam("resp_from", resp_from);
        eventMapBuilderNewBuilder.appendParam("req_pull_type", req_pull_type);
        eventMapBuilderNewBuilder.appendParam("preload_type", i9);
        eventMapBuilderNewBuilder.appendParam("cache_times", j2);
        eventMapBuilderNewBuilder.appendParam("timing_to_app_start", j3);
        eventMapBuilderNewBuilder.appendParam("is_feed_cache", i10);
        eventMapBuilderNewBuilder.appendParam("pr_status", ObjectExtKt.toInt(ComplianceServiceProvider.businessService().isPersonalRecommendOn()));
        for (Map.Entry entry : ((HashMap) map).entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_mediumvideo_network_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.framework.ChannelPerfEventKt", "sendNetworkEvent", "(IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;IIJZIIILjava/lang/String;Ljava/lang/String;IJJILjava/util/Map;)V", ProfileManager.VERSION);
    }
}
