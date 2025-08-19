package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.167M, reason: invalid class name */
/* loaded from: classes38.dex */
public class C167M extends C167K {
    public String LJJIJ;
    public String LJJIJIIJI;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public String LJJIJL;
    public String LJJIJLIJ;
    public String LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public String LJJJIL;
    public String LJJJJJ;
    public Map<String, String> LJJJJJL;
    public String LJJJJL;
    public String LJJJJLI;
    public String LJJIFFI = "";
    public String LJJII = "";
    public String LJJIII = "";
    public String LJJIIJ = "";
    public String LJJIIJZLJL = "";
    public String LJJIIZ = "";
    public String LJJIIZI = "";
    public String LJJJJ = "";
    public String LJJJJI = "";
    public String LJJJJIZL = "";
    public String LJJJJLL = "";
    public String LJJJJZ = "";

    /* JADX WARN: Removed duplicated region for block: B:43:0x00b2  */
    @Override // X.C167K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r11) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C167M.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0126  */
    @Override // X.C167K
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZLLL(com.ss.android.ugc.aweme.feed.param.FeedParam r5) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C167M.LIZLLL(com.ss.android.ugc.aweme.feed.param.FeedParam):void");
    }

    @Override // X.C167K
    public void LIZIZ(Map<String, String> map, String str) throws JSONException {
        JSONObject jSONObject;
        super.LIZIZ(map, str);
        if (map != null) {
            AbstractC781320Ue7.LIZ(this.LJJIFFI, "rank_index", map);
            AbstractC781320Ue7.LIZ(this.LJJII, "district_code", map);
            AbstractC781320Ue7.LIZ(this.LJJIII, "sub_class", map);
            AbstractC781320Ue7.LIZ(this.LJJIIJ, "poi_label_type", map);
            AbstractC781320Ue7.LIZ(this.LJJIIJZLJL, "has_group_buy", map);
            if (!TextUtils.isEmpty(this.LJJIIZ) || !((HashMap) map).containsKey("tab_name")) {
                AbstractC781320Ue7.LIZ(this.LJJIIZ, "tab_name", map);
            }
            AbstractC781320Ue7.LIZ(this.LJJIIZI, "poi_relation_tag", map);
            AbstractC781320Ue7.LIZ(this.LJJIJ, "video_long", map);
            AbstractC781320Ue7.LIZ(this.LJJIJIIJIL, "tab", map);
            AbstractC781320Ue7.LIZ(this.LJJIJIIJI, "genre", map);
            AbstractC781320Ue7.LIZ(this.LJJIJIL, "detail_rank", map);
            AbstractC781320Ue7.LIZ(this.LJJIJL, "rank_code", map);
            AbstractC781320Ue7.LIZ(SimplePoiInfoStruct.convertTrackerIndex(this.LJJIFFI), "list_cnt", map);
            LJI("previous_enter_from", this.LJJJJ, map);
            LJI("previous_enter_method", this.LJJJJI, map);
            AbstractC781320Ue7.LIZ(this.LJJJJIZL, "poi_enter_id", map);
            AbstractC781320Ue7.LIZ(this.LJIL, "poi_module_name", map);
            AbstractC781320Ue7.LIZ(this.LJJIJLIJ, "leaderboard_type", map);
            AbstractC781320Ue7.LIZ(this.LJJIL, "ip_name", map);
            AbstractC781320Ue7.LIZ(this.LJJIZ, "ip_theme", map);
            LJI("page_poi_id", this.LJIIJJI, map);
            LJI("page_poi_backend_type", this.LJIIL, map);
            LJI("page_poi_device_samecity", this.LJIILIIL, map);
            LJI("enter_hot_item_feed_page", this.LJJJJJ, map);
            Map<String, String> map2 = this.LJJJJJL;
            if (map2 != null) {
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    AbstractC781320Ue7.LIZ(entry.getValue(), entry.getKey(), map);
                }
            }
            AbstractC781320Ue7.LIZ(this.LJJJJL, "poi_enter_page", map);
            AbstractC781320Ue7.LIZ(this.LJJJJLI, "poi_enter_method", map);
            try {
                String str2 = (String) ((HashMap) map).get("life_extra_info");
                if (StringUtilKt.isNotNullOrEmpty(str2)) {
                    jSONObject = new JSONObject(str2);
                } else {
                    jSONObject = new JSONObject("{}");
                }
                if (StringUtilKt.isNotNullOrEmpty(this.LJJJ)) {
                    jSONObject.put("livehead_room_id", this.LJJJ);
                }
                if (StringUtilKt.isNotNullOrEmpty(this.LJJJI)) {
                    jSONObject.put("life_poi_video_log_extra", this.LJJJI);
                }
                String str3 = this.LJJJIL;
                if (str3 != null) {
                    int length = str3.length();
                    boolean z = false;
                    if (length == 0) {
                        z = true;
                    }
                    if (!z) {
                        jSONObject.put("is_related_to_hot", ProfileManager.VERSION);
                    } else {
                        jSONObject.put("is_related_to_hot", "0");
                    }
                    jSONObject.put("ac_sentence_id", this.LJJJIL);
                }
                AbstractC781320Ue7.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), "life_extra_info", map);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ev.mob.poi84", "hlifexi", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LJI("sign_module_enter_method", this.LJJJJZ, map);
            LJI("video_like", this.LJJJJLL, map);
        }
    }

    public static void LJI(String key, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(key, "key");
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            ((HashMap) map).put(key, str);
        }
    }
}
