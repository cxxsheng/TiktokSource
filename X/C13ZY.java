package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.smart.ISmartServiceProvider;
import com.ss.android.ugc.aweme.playereventreporter.VideoInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IEvent;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13ZY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13ZY {
    public VideoInfo LIZ;
    public C13ZX LIZIZ;

    public final void LIZIZ() throws JSONException {
        String aid;
        C13ZX c13zx;
        String str;
        VideoInfo videoInfo;
        JSONObject jSONObjectLIZ;
        IEvent iEventLIZJ;
        VideoInfo videoInfo2 = this.LIZ;
        if (videoInfo2 != null && (aid = videoInfo2.getAid()) != null && (c13zx = this.LIZIZ) != null && (str = c13zx.LJIIL) != null && (videoInfo = this.LIZ) != null) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (!playerSettingCenter.getEnableEventsConverge()) {
                jSONObjectLIZ = LIZ(videoInfo, c13zx);
            } else {
                jSONObjectLIZ = LIZ(videoInfo, c13zx);
                ISmartServiceProvider iSmartServiceProvider = C13N2.LIZ;
                if (iSmartServiceProvider != null) {
                    iSmartServiceProvider.notifyEventData("video_play_end", jSONObjectLIZ);
                }
            }
            C13M4.LIZIZ(aid);
            C13M4.LIZ(aid, jSONObjectLIZ);
            VideoBrightHelper.getInstance().LIZ(aid, jSONObjectLIZ);
            if (playerSettingCenter.getEnableEventsConverge()) {
                if (playerSettingCenter.getEnableConvergeExperimentalDebug() && (iEventLIZJ = C20059413Tx.LIZJ()) != null) {
                    iEventLIZJ.onEvent("video_play_end", jSONObjectLIZ);
                }
                C20075113Zy.LIZIZ(str, jSONObjectLIZ, true);
                if (playerSettingCenter.getEnableMergeOnePlay()) {
                    C20075413a1.LIZIZ().getClass();
                    C20075413a1.LIZLLL(str, jSONObjectLIZ, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("VideoPlayStopEvent->SimMergeOnePlayHelper, sessionid:");
                    sb.append(str);
                    StringBuilderCache.release(sb);
                } else {
                    IEvent iEventLIZJ2 = C20059413Tx.LIZJ();
                    if (iEventLIZJ2 != null) {
                        iEventLIZJ2.onEvent("play_session_events", jSONObjectLIZ);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("VideoPlayStopEvent->report: play_session_events = ");
                    sb2.append(jSONObjectLIZ);
                    StringBuilderCache.release(sb2);
                }
                C20075113Zy.LIZLLL(false);
            } else {
                IEvent iEventLIZJ3 = C20059413Tx.LIZJ();
                if (iEventLIZJ3 != null) {
                    iEventLIZJ3.onEvent("video_play_end", jSONObjectLIZ);
                }
            }
            C13ZA.LIZ();
        }
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [X.13gQ] */
    public static JSONObject LIZ(final VideoInfo videoInfo, final C13ZX c13zx) {
        int i;
        int i2;
        int i3;
        long videoBitrate;
        Object objValueOf;
        final JSONObject jSONObject = new JSONObject();
        BusinessType businessType = c13zx.LJJIJ;
        try {
            jSONObject.put("group_id", videoInfo.getAid());
            jSONObject.put("access2", videoInfo.getAccess2());
            jSONObject.put("vduration", Float.valueOf(videoInfo.getDuration()));
            jSONObject.put("play_sess", c13zx.LJIIL);
            jSONObject.put("cache_size", c13zx.LIZLLL);
            jSONObject.put("video_quality", c13zx.LJI);
            jSONObject.put("report_tag", 2);
            Runnable runnable = new Runnable() { // from class: X.13Zo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    jSONObject.put("audio_quality", videoInfo.getAudioQuality());
                    jSONObject.put("audio_bitrate", videoInfo.getAudioBitrate());
                    jSONObject.put("codec_id", videoInfo.getCodecId());
                    jSONObject.put("codec_name", videoInfo.getCodecName());
                    jSONObject.put("enable_hdr", videoInfo.getEnableHdr());
                    jSONObject.put("is_bytevc1", videoInfo.isBytevc1());
                    jSONObject.put("play_bitrate", videoInfo.getPlayBitrate());
                    jSONObject.put("video_quality", videoInfo.getVideoQuality());
                    jSONObject.put("video_bitrate", videoInfo.getVideoBitrate());
                    jSONObject.put("selected_video_quality", videoInfo.getLowBitrateSrOriginQuality());
                    jSONObject.put("mvmaf_sr_v1080", videoInfo.getMvmafSrV1080());
                    jSONObject.put("mvmaf_sr_v960", videoInfo.getMvmafSrV960());
                    jSONObject.put("mvmaf_sr_v864", videoInfo.getMvmafSrV864());
                    jSONObject.put("mvmaf_sr_v720", videoInfo.getMvmafSrV720());
                    jSONObject.put("mvmaf_ori_v1080", videoInfo.getMvmafOriV1080());
                    jSONObject.put("mvmaf_ori_v960", videoInfo.getMvmafOriV960());
                    jSONObject.put("mvmaf_ori_v864", videoInfo.getMvmafOriV864());
                    jSONObject.put("mvmaf_ori_v720", videoInfo.getMvmafOriV720());
                    jSONObject.put("view_height", videoInfo.getViewHeight());
                    jSONObject.put("view_width", videoInfo.getViewWidth());
                    jSONObject.put("vqs_origin", videoInfo.getVqsOrigin());
                }
            };
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (!playerSettingCenter.getEnableEventsConverge()) {
                runnable.run();
            }
            jSONObject.put("play_duration", c13zx.LIZJ);
            jSONObject.put("wait_duration", c13zx.LJ);
            if (videoInfo.getPlayBitrate() > 0) {
                jSONObject.put("cur_cache_duration", (long) (((c13zx.LIZLLL * 8.0d) / videoInfo.getPlayBitrate()) * 1000));
            }
            jSONObject.put("is_success", c13zx.LIZ);
            jSONObject.put("format", videoInfo.getFormat());
            jSONObject.put("pt_predictL", videoInfo.getPtPredictL());
            if (!playerSettingCenter.getEnableEventsConverge() && !PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                jSONObject.put("internet_speed", videoInfo.getInternetSpeed());
            }
            jSONObject.put("network_lib_type", c13zx.LJIIJJI);
            jSONObject.put("sr_fail_reason", c13zx.LJIIIIZZ);
            jSONObject.put("is_super_resolution", c13zx.LJFF);
            jSONObject.put("super_resolution_type", Float.valueOf(c13zx.LJII));
            jSONObject.put("playOrder", -1);
            jSONObject.put("traffic_economy_mode", -1);
            if (c13zx.LJIIJ) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("buffering", i);
            Object obj = c13zx.LJIIZILJ.get("total_net_buffer_time");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
            jSONObject.put("buffer_time", ((Long) obj).longValue());
            Object obj2 = c13zx.LJIIZILJ.get("total_net_buffer_count");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
            jSONObject.put("buffer_count", ((Integer) obj2).intValue());
            if (BusinessType.DEFAULT == businessType || BusinessType.D_FEED == businessType) {
                jSONObject.put("seek_cnt", c13zx.LJIJ);
                jSONObject.put("loop_cnt", c13zx.LJIJI);
                Runnable runnable2 = new Runnable() { // from class: X.13bC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        jSONObject.put("bitrate_set", c13zx.LJIILLIIL);
                    }
                };
                if (!playerSettingCenter.getEnableEventsConverge()) {
                    runnable2.run();
                }
                if (!PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                    jSONObject.put("hw_codec_name", videoInfo.getCodecNameStr());
                }
                jSONObject.put("play_leave_position", c13zx.LJIJJ);
                jSONObject.put("is_battery_saver", videoInfo.isBatterySaver());
            }
            if (BusinessType.T_LITE_FEED == businessType) {
                jSONObject.put("bitrate_set", c13zx.LJIILLIIL);
            }
            if (playerSettingCenter.getEnableEventsConverge()) {
                jSONObject.put("vpe_internet_speed", videoInfo.getInternetSpeed());
                jSONObject.put("vpe_timestamp", System.currentTimeMillis());
            }
            C20075813a5 c20075813a5 = new C20075813a5(c13zx);
            C13ZX c13zx2 = c20075813a5.LIZ;
            long j = c13zx2.LJIJJLI;
            long j2 = c13zx2.LJIL;
            int i4 = c13zx2.LJJ;
            int i5 = c13zx2.LJJI;
            if (j > 0 && j2 > 0 && j2 >= j) {
                i2 = (int) (j2 - j);
            } else {
                i2 = -1;
            }
            if (i4 > 0 && i5 > 0 && i4 >= i5) {
                i3 = i4 - i5;
            } else {
                i3 = -1;
            }
            if (i5 <= 0) {
                i5 = -1;
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("prepare_stage_1", i2);
            jSONObject2.put("prepare_stage_2", i3);
            jSONObject2.put("prepare_stage_3", i5);
            Iterator<String> itKeys = jSONObject2.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject.put(next, jSONObject2.get(next));
            }
            JSONObject jSONObjectLIZIZ = c20075813a5.LIZIZ();
            Iterator<String> itKeys2 = jSONObjectLIZIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                jSONObject.put(next2, jSONObjectLIZIZ.get(next2));
            }
            if (c13zx.LJIILJJIL != null) {
                final List<C20117813gr> list = c13zx.LJIILJJIL;
                Intrinsics.checkNotNull(list);
                final HashMap<String, Object> map = c13zx.LJIIZILJ;
                final List<C13UU> list2 = c13zx.LJIILL;
                JSONObject jSONObjectLIZ = new Object(list, list2, map) { // from class: X.13gQ
                    public final List<C20117813gr> LIZ;
                    public final HashMap<String, Object> LIZIZ;
                    public final List<C13UU> LIZJ;
                    public final List<String> LIZLLL;

                    /* JADX WARN: Removed duplicated region for block: B:101:0x024e  */
                    /* JADX WARN: Removed duplicated region for block: B:23:0x0075  */
                    /* JADX WARN: Removed duplicated region for block: B:26:0x007d  */
                    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
                    /* JADX WARN: Removed duplicated region for block: B:94:0x0231  */
                    /* JADX WARN: Removed duplicated region for block: B:95:0x0234  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x0236  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final org.json.JSONObject LIZ() throws org.json.JSONException {
                        /*
                            Method dump skipped, instructions count: 785
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C20115113gQ.LIZ():org.json.JSONObject");
                    }

                    public final int LIZIZ(String str) {
                        if (TextUtils.isEmpty(str)) {
                            return 0;
                        }
                        List<String> list3 = this.LIZLLL;
                        Intrinsics.checkNotNull(list3);
                        Iterator it = ((ArrayList) list3).iterator();
                        while (it.hasNext()) {
                            String str2 = (String) it.next();
                            Intrinsics.checkNotNull(str);
                            if (StringsKt__StringsJVMKt.startsWith$default(str, str2, false, 2, null)) {
                                List<String> list4 = this.LIZLLL;
                                Intrinsics.checkNotNull(list4);
                                return ((ArrayList) list4).indexOf(str2) + 1;
                            }
                        }
                        return 0;
                    }

                    {
                        Intrinsics.checkNotNullParameter(list, "requests");
                        Intrinsics.checkNotNullParameter(map, "customMap");
                        this.LIZ = list;
                        this.LIZIZ = map;
                        this.LIZJ = list2;
                        ArrayList arrayList = new ArrayList();
                        this.LIZLLL = arrayList;
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("TCP_HIT");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("TCP_MISS");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("HIT, HIT");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("HIT, MISS");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("MISS, HIT");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("MISS, MISS");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("HIT");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("MISS");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("TCP_MEM_HIT");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("TCP_REFRESH_HIT");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("TCP_REFRESH_MISS");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("TCP_REFRESH_FAIL_HIT");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("TCP_IMS_HIT");
                        Intrinsics.checkNotNull(arrayList);
                        arrayList.add("TCP_NEGATIVE_HIT");
                    }
                }.LIZ();
                Iterator<String> itKeys3 = jSONObjectLIZ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys3, "keys(...)");
                while (itKeys3.hasNext()) {
                    String next3 = itKeys3.next();
                    jSONObject.put(next3, jSONObjectLIZ.get(next3));
                }
            }
            if (c13zx.LJIIZILJ.containsKey("video_cache_size")) {
                Object value = MapsKt__MapsKt.getValue(c13zx.LJIIZILJ, "video_cache_size");
                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                String str = (String) value;
                if (videoInfo.getPlayBitrate() > 0) {
                    videoBitrate = videoInfo.getPlayBitrate();
                } else {
                    videoBitrate = videoInfo.getVideoBitrate();
                }
                double d = ((c13zx.LIZJ / 1000.0d) * videoBitrate) / 8.0d;
                long j3 = Long.parseLong(str);
                if (!PlayerSettingCenter.getTurnOffSusPectedEvent() && j3 > 0) {
                    double d2 = j3;
                    if (d > d2) {
                        objValueOf = 0;
                    } else {
                        objValueOf = Double.valueOf(1 - (d / d2));
                    }
                    jSONObject.put("client_waste_rate", objValueOf);
                }
            }
            for (String str2 : c13zx.LJIIZILJ.keySet()) {
                jSONObject.put(str2, c13zx.LJIIZILJ.get(str2));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sim3.ev.VideoPlayStopEvent", "getVideoPlayEndJSON", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return jSONObject;
    }
}
