package com.bytedance.android.live.liveinteract.api.utils;

import X.C0C61;
import X.C17G0;
import X.C1807306vk;
import X.C21043217Gh;
import X.C644980PBl;
import X.InterfaceC21043117Gg;
import X.InterfaceC908850ZeK;
import X.InterfaceC909070Zeg;
import X.InterfaceC909140Zen;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.model.StreamSize;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class LiveSeiHelper implements InterfaceC908850ZeK {
    public long LIZ;
    public long LIZIZ;
    public final InterfaceC909140Zen LIZJ;
    public final InterfaceC909070Zeg LIZLLL;
    public final InterfaceC21043117Gg LJ;

    @Override // X.InterfaceC908850ZeK
    public void resetSeiTime() {
        this.LIZ = 0L;
    }

    public LiveSeiHelper(InterfaceC909140Zen interfaceC909140Zen) {
        this.LIZJ = interfaceC909140Zen;
    }

    @Override // X.InterfaceC908850ZeK
    public void updateSei(String str) {
        LIZ(str, new C0C61(false, "", 0L, 0L, 0L, null));
    }

    public final boolean LIZLLL(JSONObject jSONObject) {
        boolean z;
        List<String> list = LiveSeiUtil.LIZ;
        int i = 0;
        while (true) {
            if (i < list.size()) {
                if (jSONObject.has(list.get(i))) {
                    z = true;
                    break;
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (this.LIZLLL == null || !z) {
            return false;
        }
        return true;
    }

    public LiveSeiHelper(InterfaceC909140Zen interfaceC909140Zen, InterfaceC21043117Gg interfaceC21043117Gg) {
        this(interfaceC909140Zen);
        this.LJ = interfaceC21043117Gg;
    }

    public static boolean isRtcStream(JSONObject jSONObject, int i) {
        if (!jSONObject.has("app_data") || new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "app_data").replaceAll("\\\\", "")).optInt(MicroConstants.Key.VERSION) != i) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC908850ZeK
    public final void LIZ(String str, C0C61 c0c61) {
        InterfaceC21043117Gg interfaceC21043117Gg;
        InterfaceC21043117Gg interfaceC21043117Gg2;
        LiveSeiUtil liveSeiUtil = LiveSeiUtil.INSTANCE;
        if (liveSeiUtil.checkSeiValid(str)) {
            long jLIZIZ = C644980PBl.LIZ.getValue().LIZIZ();
            if (jLIZIZ > 0 && System.currentTimeMillis() - this.LIZIZ < jLIZIZ) {
                return;
            }
            this.LIZIZ = System.currentTimeMillis();
            try {
                JSONObject rawSeiJsonObject = liveSeiUtil.getRawSeiJsonObject(str);
                if (rawSeiJsonObject.has("info") && rawSeiJsonObject.has("source") && TextUtils.equals(rawSeiJsonObject.optString("source"), "zego")) {
                    rawSeiJsonObject = (JSONObject) rawSeiJsonObject.get("info");
                }
                if (rawSeiJsonObject.has("audio_subtitle") && (interfaceC21043117Gg2 = this.LJ) != null) {
                    interfaceC21043117Gg2.ca(str);
                }
                if (rawSeiJsonObject.has("audio_live_text_data") && (interfaceC21043117Gg = this.LJ) != null) {
                    interfaceC21043117Gg.oa(rawSeiJsonObject);
                }
                LIZJ(str, rawSeiJsonObject, c0c61);
                if (rawSeiJsonObject.has("app_data")) {
                    JSONObject jSONObject = new JSONObject(JSONObjectProtectorUtils.getString(rawSeiJsonObject, "app_data").replaceAll("\\\\", ""));
                    long jOptLong = jSONObject.optLong("timestamp");
                    long j = this.LIZ;
                    if (jOptLong <= j) {
                        if (jOptLong != j || !LIZLLL(rawSeiJsonObject) || !new SSettingKey<Boolean>() { // from class: X.0OkO
                            {
                                Boolean bool = Boolean.TRUE;
                            }
                        }.getValue().booleanValue() || !LIZLLL(rawSeiJsonObject)) {
                            return;
                        }
                        this.LIZLLL.K(str);
                        return;
                    }
                    if (jSONObject.has(MicroConstants.Key.VERSION)) {
                        int iOptInt = jSONObject.optInt(MicroConstants.Key.VERSION);
                        int iOptInt2 = jSONObject.optInt("ui_layout", 0);
                        if (jSONObject.has("style")) {
                            jSONObject.optInt("style");
                        }
                        if (!this.LIZJ.Pd(iOptInt, iOptInt2)) {
                            return;
                        }
                        this.LIZ = jOptLong;
                        this.LIZJ.onSeiUpdated(LIZIZ(str, jSONObject));
                        return;
                    }
                    return;
                }
                if (!TextUtils.equals(rawSeiJsonObject.optString("source"), "TTLiveSDK_Android") && !TextUtils.equals(rawSeiJsonObject.optString("source"), "TTLiveSDK_IOS") && !TextUtils.equals(rawSeiJsonObject.optString("source"), "TTLiveSDK_Windows")) {
                    return;
                }
                if (rawSeiJsonObject.has("stream_type") && JSONObjectProtectorUtils.getInt(rawSeiJsonObject, "stream_type") == 1) {
                    this.LIZJ.Pd(-1, 0);
                } else {
                    this.LIZJ.Pd(0, 0);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.liv51", "useiv2", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static SeiAppData LIZIZ(String str, JSONObject jSONObject) {
        boolean z;
        boolean z2;
        SeiAppData seiAppData = new SeiAppData();
        seiAppData.LJJIFFI(jSONObject.optLong("timestamp"));
        seiAppData.LJJIIJZLJL(jSONObject.optInt(MicroConstants.Key.VERSION));
        seiAppData.LJJIII(jSONObject.optInt("ui_layout"));
        seiAppData.LJIL(jSONObject.optInt("style"));
        seiAppData.LJIJJ(jSONObject.optInt("position_stash_status"));
        seiAppData.LJJIIJ(jSONObject.optString("vendor"));
        seiAppData.LJIILLIIL(jSONObject.optString("channel_id"));
        seiAppData.LJJ(jSONObject.optInt("sub_scene"));
        seiAppData.setGameType(jSONObject.optInt("game_type"));
        seiAppData.setGameFull(jSONObject.optInt("game_full"));
        seiAppData.setGameFullV2(jSONObject.optInt("game_full_v2"));
        seiAppData.setGameMixStreamType(jSONObject.optInt("mix_stream_type"));
        String strOptString = jSONObject.optString("grids");
        seiAppData.LJIIZILJ(jSONObject.optLong("count", 0L));
        seiAppData.LJIJ(jSONObject.optJSONObject("event_params"));
        seiAppData.LJIJJLI(jSONObject.optString("show_player"));
        seiAppData.LJJI(jSONObject.optInt("sub_ui_layout"));
        if (jSONObject.has("ui_feature_list")) {
            seiAppData.LJJII(jSONObject.optJSONArray("ui_feature_list"));
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("anchor_interact_info");
            if (jSONObjectOptJSONObject != null) {
                C21043217Gh c21043217Gh = new C21043217Gh();
                c21043217Gh.LIZLLL(jSONObjectOptJSONObject.optString("focus_id"));
                c21043217Gh.LJ(jSONObjectOptJSONObject.optInt("layout_type"));
                c21043217Gh.LJFF(jSONObjectOptJSONObject.optInt("owner_index"));
                seiAppData.LJIILJJIL(c21043217Gh);
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("stream_size");
            if (jSONObjectOptJSONObject2 != null) {
                StreamSize streamSize = new StreamSize();
                streamSize.setH(jSONObjectOptJSONObject2.optDouble("h"));
                streamSize.setW(jSONObjectOptJSONObject2.optDouble("w"));
                streamSize.setX(jSONObjectOptJSONObject2.optDouble("x"));
                streamSize.setY(jSONObjectOptJSONObject2.optDouble("y"));
                streamSize.setGameRatio(jSONObjectOptJSONObject2.optDouble("game_ratio"));
                seiAppData.setStreamSize(streamSize);
            }
            JSONArray jSONArray = new JSONArray(strOptString);
            int length = jSONArray.length();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject2 = (JSONObject) jSONArray.opt(i);
                SeiRegion seiRegion = new SeiRegion();
                seiRegion.setType(jSONObject2.optInt("type"));
                seiRegion.setX(jSONObject2.optDouble("x"));
                seiRegion.setY(jSONObject2.optDouble("y"));
                seiRegion.setWidth(jSONObject2.optDouble("w"));
                seiRegion.setHeight(jSONObject2.optDouble("h"));
                seiRegion.setAccount(jSONObject2.optLong("account"));
                if (jSONObject2.has("p")) {
                    seiRegion.setPosition(jSONObject2.optInt("p"));
                }
                if (jSONObject2.has("uid")) {
                    seiRegion.setUid(jSONObject2.optInt("uid"));
                }
                if (jSONObject2.has("uid_str")) {
                    seiRegion.setUidStr(jSONObject2.optString("uid_str"));
                }
                if (jSONObject2.has("talk")) {
                    seiRegion.setTalk(jSONObject2.optInt("talk"));
                }
                if (jSONObject2.has("mute_audio")) {
                    seiRegion.setMuteAudio(jSONObject2.optInt("mute_audio"));
                }
                if (jSONObject2.has("loading")) {
                    jSONObject2 = jSONObject2;
                    if (jSONObject2.optInt("loading") == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    seiRegion.setIsLocal(z2);
                }
                JSONObject jSONObject3 = jSONObject2;
                if (jSONObject3.has("visible")) {
                    if (jSONObject3.optInt("visible") == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    seiRegion.setVisible(z);
                } else {
                    seiRegion.setVisible(true);
                }
                seiRegion.setStatus(jSONObject3.optInt("stat"));
                arrayList.add(seiRegion);
            }
            seiAppData.LJIJI(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.api.ut.liv51", "csei", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("LiveSeiHelper", e);
            if (str != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("createSei crashed with ");
                sb.append(str);
                ALogger.e("LiveSeiHelper", StringBuilderCache.release(sb));
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("canvas");
        if (jSONObjectOptJSONObject3 != null) {
            C17G0 c17g0 = new C17G0();
            c17g0.LJFF(jSONObjectOptJSONObject3.optInt("width"));
            c17g0.LJ(jSONObjectOptJSONObject3.optInt("height"));
            c17g0.LIZLLL(jSONObjectOptJSONObject3.optString("background"));
            seiAppData.LJIILL(c17g0);
        }
        return seiAppData;
    }

    public LiveSeiHelper(InterfaceC909140Zen interfaceC909140Zen, InterfaceC909070Zeg interfaceC909070Zeg, InterfaceC21043117Gg interfaceC21043117Gg) {
        this(interfaceC909140Zen);
        this.LIZLLL = interfaceC909070Zeg;
        this.LJ = interfaceC21043117Gg;
    }

    public final void LIZJ(String str, JSONObject jSONObject, C0C61 c0c61) {
        InterfaceC21043117Gg interfaceC21043117Gg;
        InterfaceC21043117Gg interfaceC21043117Gg2;
        InterfaceC21043117Gg interfaceC21043117Gg3;
        if (c0c61 != null && c0c61.LIZ) {
            int iLIZIZ = C1807306vk.LIZIZ(c0c61.LJI, false);
            if (!C1807306vk.LIZ(iLIZIZ, 2) || !C1807306vk.LIZ(iLIZIZ, 32)) {
                return;
            }
        }
        if (jSONObject.has("music_recognition_result") && (interfaceC21043117Gg3 = this.LJ) != null) {
            interfaceC21043117Gg3.F4(str);
        }
        if (jSONObject.has("audio_mv_sei") && (interfaceC21043117Gg2 = this.LJ) != null) {
            interfaceC21043117Gg2.db(str);
        }
        if (jSONObject.has("music_beat_result") && (interfaceC21043117Gg = this.LJ) != null) {
            interfaceC21043117Gg.s7(str);
        }
        if (jSONObject.has("interact_video_sei") && this.LJ != null) {
            this.LJ.LJLL(VideoStateSeiData.createFromSeiString(str, "interact_video_sei", LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str)));
        }
        if (jSONObject.has("interact_full_video_sei") && this.LJ != null) {
            this.LJ.LJLL(VideoStateSeiData.createFromSeiString(str, "interact_full_video_sei", LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str)));
        }
        if (LIZLLL(jSONObject)) {
            this.LIZLLL.K(str);
        }
    }
}
