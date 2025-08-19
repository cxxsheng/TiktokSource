package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.NormalAnchorInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.0Y1S, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y1S {
    public static final void LIZ(ItemMobParam itemMobParam, NormalAnchorInfo normalAnchorInfo, Aweme aweme, String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        if (itemMobParam != null) {
            str2 = itemMobParam.LJIIIIZZ;
        } else {
            str2 = null;
        }
        if (!StringExtKt.isNotNullOrEmpty(str2) || itemMobParam == null || (str3 = itemMobParam.LJIIIIZZ) == null) {
            str3 = "click_search_anchor";
        }
        Pair[] pairArr = new Pair[3];
        String str7 = "";
        if (itemMobParam == null || (str4 = itemMobParam.LJII) == null) {
            str4 = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str4);
        pairArr[1] = TuplesKt.to("enter_method", str3);
        JSONObject jSONObject = new JSONObject();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        jSONObject.put("search_result_id", aid);
        if (itemMobParam != null && (str6 = itemMobParam.LJIIL) != null) {
            str7 = str6;
        }
        jSONObject.put("search_id", str7);
        if (itemMobParam == null || (str5 = itemMobParam.LJII) == null) {
            str5 = "general_search";
        }
        jSONObject.put("enter_from", str5);
        jSONObject.put("is_fullscreen", "0");
        jSONObject.put("search_style", LiveAudienceAvatarConfig.DEFAULT);
        pairArr[2] = TuplesKt.to("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        Map<? extends String, ? extends String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("anchor_type", normalAnchorInfo.getAnchorCardName());
        mapMutableMapOf.put("button_type", str);
        eventMapBuilder.appendParam(mapMutableMapOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_entrance_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.base.module.anchor.NormalStrongComponentAnchorModelKt", "com.ss.android.ugc.aweme.base.module.anchor.NormalStrongComponentAnchorModelKt", "toNormalStrongAnchorModel$baseTrackClickMob", "(Lcom/ss/android/ugc/aweme/search/mob/ItemMobParam;Lcom/ss/android/ugc/aweme/feed/model/search/NormalAnchorInfo;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
