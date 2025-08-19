package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.android.livesdkapi.model.StreamSize;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.17Gd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21042817Gd {
    public long LIZ;
    public final C0COJ LIZIZ;

    public C21042817Gd(C0COJ c0coj) {
        this.LIZIZ = c0coj;
    }

    public static SeiAppData LIZ(JSONObject jSONObject) {
        SeiAppData seiAppData = new SeiAppData();
        seiAppData.LJJIFFI(jSONObject.optLong("timestamp"));
        seiAppData.LJJIIJZLJL(jSONObject.optInt(MicroConstants.Key.VERSION));
        seiAppData.LJIL(jSONObject.optInt("style"));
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
                    int iOptInt = jSONObject2.optInt("loading");
                    boolean z = true;
                    if (iOptInt != 1) {
                        z = false;
                    }
                    seiRegion.setIsLocal(z);
                }
                seiRegion.setStatus(jSONObject2.optInt("stat"));
                arrayList.add(seiRegion);
            }
            seiAppData.LJIJI(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv93.ba.rev10", "csei", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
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
}
