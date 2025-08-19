package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119620f8H {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String clickTarget) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(clickTarget, "clickTarget");
        if (Intrinsics.areEqual("trending_board_logo", clickTarget)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("click_target", clickTarget);
            linkedHashMap.put("from_widget", "hot_trend_widget");
            linkedHashMap.put("widget_type", "hot_trend_widget");
            linkedHashMap.put("size", "medium");
            strLIZ = CommonAdUtilsKt.LIZ("snssdk1128://land_tab?tabid=homepage_pad_hot", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "hot_trend_widget"), TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to("search_from", "hot_trend_widget"), TuplesKt.to("search_entrance_style", "hot_trend_widget"), TuplesKt.to("mob_params_extra", GsonUtil.toJson(linkedHashMap))));
        } else {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("click_target", clickTarget);
            linkedHashMap2.put("from_widget", "hot_trend_widget");
            linkedHashMap2.put("widget_type", "hot_trend_widget");
            linkedHashMap2.put("size", "medium");
            strLIZ = CommonAdUtilsKt.LIZ("snssdk1128://search", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "hot_trend_widget"), TuplesKt.to("search_style", LiveAudienceAvatarConfig.DEFAULT), TuplesKt.to("search_from", "hot_trend_widget"), TuplesKt.to("search_entrance_style", "hot_trend_widget"), TuplesKt.to("mob_params_extra", GsonUtil.toJson(linkedHashMap2))));
        }
        int iHashCode = clickTarget.hashCode();
        if (iHashCode != -906336856) {
            if (iHashCode != 313754712) {
                if (iHashCode == 1977792190 && clickTarget.equals("trending_board_logo")) {
                    strLIZ = CommonAdUtilsKt.LIZ(strLIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("hide_keyboard", ProfileManager.VERSION), TuplesKt.to("middleInfoExtra", "{\"target_billboard_tab\":\"HOT\"}")));
                }
            } else if (clickTarget.equals("click_more_trending")) {
                strLIZ = CommonAdUtilsKt.LIZ(strLIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("hide_keyboard", ProfileManager.VERSION), TuplesKt.to("middleInfoExtra", "{\"target_billboard_tab\":\"HOT\"}"), TuplesKt.to("cold_back_to_feed", "true")));
            }
        } else if (clickTarget.equals("search")) {
            strLIZ = CommonAdUtilsKt.LIZ(strLIZ, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_method", "hot_trend_widget"), TuplesKt.to("middleInfoExtra", "{\"target_billboard_tab\":\"HOT\"}"), TuplesKt.to("cold_back_to_feed", "true")));
        }
        if (strLIZ == null) {
            return "snssdk1128://search";
        }
        return strLIZ;
    }
}
