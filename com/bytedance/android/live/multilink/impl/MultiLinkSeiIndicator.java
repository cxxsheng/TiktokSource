package com.bytedance.android.live.multilink.impl;

import X.AbstractC212611182c;
import X.C0CKT;
import X.C309430Bxq;
import X.C662830PsU;
import X.C668970Q5s;
import X.C902110ZKk;
import X.C903530ZPw;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.livesdk.config.MultiLinkSeiOptConfig;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.player.ILivePlatformPlayerProxy;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class MultiLinkSeiIndicator {
    public Disposable LIZIZ;
    public int LJ;
    public int LJFF;
    public int LJI;
    public HashMap<String, String> LJII;
    public boolean LJIIIIZZ;
    public long LJIIJ;
    public final MultiLinkSeiOptConfig LIZ = (MultiLinkSeiOptConfig) C668970Q5s.j1.getValue(null, C668970Q5s.LIZ[346]);
    public int LIZJ = -1;
    public int LIZLLL = -1;
    public boolean LJIIIZ = true;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Source {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source LEAVE_ROOM;
        public static final Source LINK_END;
        public static final Source SWITCH_RESOLUTION;
        public final String type;

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        static {
            Source source = new Source("LINK_END", 0, "link_end");
            LINK_END = source;
            Source source2 = new Source("LEAVE_ROOM", 1, "leave_room");
            LEAVE_ROOM = source2;
            Source source3 = new Source("SWITCH_RESOLUTION", 2, "switch_resolution");
            SWITCH_RESOLUTION = source3;
            Source[] sourceArr = {source, source2, source3};
            $VALUES = sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public Source(String str, int i, String str2) {
            this.type = str2;
        }
    }

    public final HashMap<String, String> LIZ() {
        ILivePlayerClient iLivePlayerClientPlayer;
        boolean z;
        boolean zBooleanValue;
        String str;
        String str2;
        String str3;
        ILivePlatformPlayerProxy iLivePlatformPlayerProxyCurRoomPlayer = C662830PsU.a.curRoomPlayer();
        if (iLivePlatformPlayerProxyCurRoomPlayer != null) {
            iLivePlayerClientPlayer = iLivePlatformPlayerProxyCurRoomPlayer.player();
        } else {
            iLivePlayerClientPlayer = null;
        }
        if (iLivePlayerClientPlayer == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        JSONObject statsLog = iLivePlayerClientPlayer.getStatsLog();
        String currentResolution = iLivePlayerClientPlayer.getCurrentResolution();
        if (statsLog != null) {
            map.put("stream_cdn_ip", statsLog.optString("cdn_ip:"));
            map.put("stream_cdn_play_url", statsLog.optString("url:"));
            if (currentResolution == null) {
                currentResolution = statsLog.optString("resolution:");
            }
            map.put("resolution", currentResolution);
            map.put("download_speed", statsLog.optString("download_Speed:"));
            map.put("domain", statsLog.optString("domain:"));
            map.put("play_protocol", statsLog.optString("play_protocol:"));
            map.put("play_format", statsLog.optString("play_format:"));
            map.put("codec_type", statsLog.optString("Codec_Type:"));
            map.put("codec_name", statsLog.optString("Codec_Name:"));
        }
        String value = iLivePlayerClientPlayer.getEventHub().getPlayerMediaError().getValue();
        boolean zBooleanValue2 = false;
        if (value != null && !StringsKt__StringsKt.isBlank(value)) {
            z = true;
        } else {
            z = false;
        }
        String str4 = ProfileManager.VERSION;
        if (z) {
            try {
                JSONObject jSONObject = new JSONObject(value);
                map.put("pull_stream_error_code", jSONObject.optString("error_code"));
                map.put("pull_stream_error_reason", jSONObject.optString("error_description"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.mul3.im.mul76", "gcomp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Boolean value2 = iLivePlayerClientPlayer.getEventHub().getPlayPrepared().getValue();
        if (value2 != null) {
            zBooleanValue = value2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (!zBooleanValue) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("play_prepared", str);
        if (!iLivePlayerClientPlayer.isPlaying()) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map.put("is_playing", str2);
        Boolean value3 = iLivePlayerClientPlayer.getEventHub().getFirstFrame().getValue();
        if (value3 != null) {
            zBooleanValue2 = value3.booleanValue();
        }
        if (!zBooleanValue2) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        map.put("first_frame", str3);
        if (!this.LJIIIIZZ) {
            str4 = "0";
        }
        map.put("is_background", str4);
        IRoom iRoomLIZLLL = C309430Bxq.LIZLLL();
        if (iRoomLIZLLL != null) {
            map.put("room_id", String.valueOf(iRoomLIZLLL.getRoomId()));
        }
        map.put(Scene.SCENE_SERVICE, String.valueOf(C309430Bxq.LJ()));
        map.put("ui_layout", String.valueOf(C309430Bxq.LJI()));
        return map;
    }

    public final void LIZJ(String seiString) {
        ILivePlatformPlayerProxy iLivePlatformPlayerProxyCurRoomPlayer;
        ILivePlayerClient iLivePlayerClientPlayer;
        C903530ZPw c903530ZPwContext;
        C902110ZKk c902110ZKk;
        boolean z;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(seiString, "seiString");
        if (!this.LIZ.isEnableLog() || this.LJI <= 0) {
            return;
        }
        if (LiveSeiUtil.INSTANCE.checkSeiValid(seiString)) {
            Disposable disposable = this.LIZIZ;
            if (disposable != null) {
                disposable.dispose();
            }
            if (this.LJIIIZ && (iLivePlatformPlayerProxyCurRoomPlayer = C662830PsU.a.curRoomPlayer()) != null && (iLivePlayerClientPlayer = iLivePlatformPlayerProxyCurRoomPlayer.player()) != null && (c903530ZPwContext = iLivePlayerClientPlayer.context()) != null && (c902110ZKk = c903530ZPwContext.LJI) != null) {
                long j = c902110ZKk.LIZIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str3 = c902110ZKk.LIZ;
                if (str3 != null && str3.length() > 0 && (str2 = c902110ZKk.LIZ) != null && !str2.equals(seiString)) {
                    z = false;
                } else {
                    z = true;
                }
                long j2 = this.LJIIJ;
                long j3 = jCurrentTimeMillis - j2;
                long j4 = j2 - j;
                HashMap map = new HashMap();
                HashMap<String, String> mapLIZ = LIZ();
                if (mapLIZ != null) {
                    map.putAll(mapLIZ);
                }
                map.put("current_mode", String.valueOf(this.LJI));
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("is_first", str);
                map.put("biz_to_sei_duration", String.valueOf(j3));
                map.put("firstsei_to_biz_duration", String.valueOf(j4));
                MiddlewareLiveLogger.inst().sendLog("livesdk_multi_link_first_biz_sei", map, IRoom.class);
                if (this.LIZ.LIZ()) {
                    TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry entry : map.entrySet()) {
                        jSONObject.put((String) entry.getKey(), entry.getValue());
                    }
                    C0CKT.LJIJJ(LinkMonitorData.MultiLinkFirstBizSei, jSONObject, 0, null, true, 12);
                }
            }
            this.LJIIIZ = false;
            LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSei mode=");
            sb.append(this.LJI);
            sb.append(' ');
            sb.append(seiString);
            String strRelease = StringBuilderCache.release(sb);
            liveTraceLoggerInst.getClass();
            AbstractC212611182c.LJIIJ("MultiLinkSeiIndicator", strRelease);
        }
        JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(seiString);
        if (rawSeiJsonObject.has("sei_index")) {
            String strOptString = rawSeiJsonObject.optString("sei_index");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strOptString);
            if (intOrNull != null) {
                int iIntValue = intOrNull.intValue();
                if (this.LIZJ < 0) {
                    this.LIZJ = iIntValue;
                    this.LIZLLL = iIntValue;
                    this.LJII = LIZ();
                    return;
                }
                int i = this.LIZLLL;
                if (iIntValue <= i) {
                    return;
                }
                int i2 = (iIntValue - i) - 1;
                if (i2 > 0) {
                    this.LJFF = i2;
                }
                this.LJ += i2;
                this.LIZLLL = iIntValue;
            }
        }
    }

    public final void LIZIZ(int i, Source source) {
        String strValueOf;
        int i2;
        if (this.LIZLLL > 0 && this.LIZJ > 0) {
            HashMap map = new HashMap();
            HashMap<String, String> map2 = this.LJII;
            if (map2 != null) {
                map.putAll(map2);
            } else {
                HashMap<String, String> mapLIZ = LIZ();
                if (mapLIZ != null) {
                    map.putAll(mapLIZ);
                }
            }
            if (source == Source.SWITCH_RESOLUTION && (i2 = this.LJFF) > 0) {
                this.LJ -= i2;
                this.LJFF = 0;
            }
            map.put("current_mode", String.valueOf(i));
            map.put("source", source.getType());
            int i3 = this.LIZLLL - this.LIZJ;
            map.put("expected_sei_count", String.valueOf(i3));
            int i4 = i3 - this.LJ;
            map.put("received_sei_count", String.valueOf(i4));
            if (i3 > 0) {
                strValueOf = String.valueOf((i4 * 1.0f) / i3);
            } else {
                strValueOf = "";
            }
            map.put("arrival_rate", strValueOf);
            MiddlewareLiveLogger.inst().sendLog("livesdk_multi_link_sei_arrival_rate", map, IRoom.class);
            if (this.LIZ.LIZ()) {
                TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
                C0CKT.LJIJJ(LinkMonitorData.MultiLinkSeiArrivalRate, jSONObject, 0, null, true, 12);
            }
        }
    }
}
