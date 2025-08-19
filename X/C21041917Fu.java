package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.model.RevSeiRegion;
import com.bytedance.android.livesdk.model.RevStreamSize;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.17Fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21041917Fu {
    public static C21042017Fv LIZ(String str, JSONObject appData) {
        String str2 = ProfileManager.VERSION;
        Intrinsics.checkNotNullParameter(appData, "appData");
        C21042017Fv c21042017Fv = new C21042017Fv();
        c21042017Fv.LIZ = str;
        c21042017Fv.LJJI(appData.optLong("timestamp"));
        c21042017Fv.LJJIII(appData.optInt(MicroConstants.Key.VERSION));
        c21042017Fv.LJIL(appData.optInt("style"));
        c21042017Fv.LJJII(appData.optString("vendor"));
        String strOptString = appData.optString("channel_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        c21042017Fv.LJIIJ(strOptString);
        c21042017Fv.LJJ(appData.optInt("sub_scene"));
        c21042017Fv.LJIILLIIL(appData.optInt("game_type"));
        c21042017Fv.LJIILIIL(appData.optInt("game_full"));
        c21042017Fv.LJIILJJIL(appData.optInt("game_full_v2"));
        c21042017Fv.LJIILL(appData.optInt("mix_stream_type"));
        String strOptString2 = appData.optString("grids");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        c21042017Fv.LJIIJJI(appData.optLong("count", 0L));
        c21042017Fv.LJIIL(appData.optJSONObject("event_params"));
        try {
            JSONObject jSONObjectOptJSONObject = appData.optJSONObject("anchor_interact_info");
            if (jSONObjectOptJSONObject != null) {
                C21041717Fs c21041717Fs = new C21041717Fs();
                c21041717Fs.LJII(jSONObjectOptJSONObject.optString("focus_id"));
                c21041717Fs.LJIIIZ(jSONObjectOptJSONObject.optInt("layout_type"));
                c21041717Fs.LJIIJJI(jSONObjectOptJSONObject.optInt("owner_index"));
                c21042017Fv.LJIIIIZZ(c21041717Fs);
            }
            JSONObject jSONObjectOptJSONObject2 = appData.optJSONObject("stream_size");
            if (jSONObjectOptJSONObject2 != null) {
                RevStreamSize revStreamSize = new RevStreamSize();
                revStreamSize.setH(jSONObjectOptJSONObject2.optDouble("h"));
                revStreamSize.setW(jSONObjectOptJSONObject2.optDouble("w"));
                revStreamSize.setX(jSONObjectOptJSONObject2.optDouble("x"));
                revStreamSize.setY(jSONObjectOptJSONObject2.optDouble("y"));
                revStreamSize.setGameRatio(jSONObjectOptJSONObject2.optDouble("game_ratio"));
                c21042017Fv.LJIJJLI(revStreamSize);
            }
            JSONArray jSONArrayOptJSONArray = appData.optJSONArray("grids");
            if (!C1615780s2X.LIZLLL.getSeiOpt() || jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray(strOptString2);
            }
            int length = jSONArrayOptJSONArray.length();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < length; i++) {
                Object objOpt = jSONArrayOptJSONArray.opt(i);
                Intrinsics.checkNotNull(objOpt, "null cannot be cast to non-null type org.json.JSONObject");
                JSONObject jSONObject = (JSONObject) objOpt;
                RevSeiRegion revSeiRegion = new RevSeiRegion();
                revSeiRegion.setType(jSONObject.optInt("type"));
                revSeiRegion.setX(jSONObject.optDouble("x"));
                revSeiRegion.setY(jSONObject.optDouble("y"));
                revSeiRegion.setWidth(jSONObject.optDouble("w"));
                revSeiRegion.setHeight(jSONObject.optDouble("h"));
                try {
                    revSeiRegion.setAccount(String.valueOf(jSONObject.optLong("account")));
                } catch (Throwable th) {
                    str2 = str2;
                    CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.pk.ut.rev16", "csei", "java/lang/Throwable", str2);
                }
                if (jSONObject.has("p")) {
                    revSeiRegion.setPosition(jSONObject.optInt("p"));
                }
                if (jSONObject.has("uid")) {
                    revSeiRegion.setUid(jSONObject.optInt("uid"));
                }
                if (jSONObject.has("uid_str")) {
                    revSeiRegion.setUidStr(jSONObject.optString("uid_str"));
                }
                if (jSONObject.has("talk")) {
                    revSeiRegion.setTalk(jSONObject.optInt("talk"));
                }
                if (jSONObject.has("mute_audio")) {
                    revSeiRegion.setMuteAudio(jSONObject.optInt("mute_audio"));
                }
                if (jSONObject.has("loading")) {
                    boolean z = true;
                    if (jSONObject.optInt("loading") != 1) {
                        z = false;
                    }
                    revSeiRegion.setLocal(z);
                }
                revSeiRegion.setStatus(jSONObject.optInt("stat"));
                arrayList.add(revSeiRegion);
            }
            c21042017Fv.LJIIZILJ(arrayList);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ut.rev16", "csei", "java/lang/Exception", str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObjectOptJSONObject3 = appData.optJSONObject("canvas");
        if (jSONObjectOptJSONObject3 != null) {
            C21042217Fx c21042217Fx = new C21042217Fx();
            c21042217Fx.LJ(jSONObjectOptJSONObject3.optInt("width"));
            c21042217Fx.LIZLLL(jSONObjectOptJSONObject3.optInt("height"));
            c21042217Fx.LIZJ(jSONObjectOptJSONObject3.optString("background"));
            c21042017Fv.LJIIIZ(c21042217Fx);
        }
        return c21042017Fv;
    }
}
