package com.bytedance.android.live.impl.applogListener;

import X.InterfaceC595302Ds;
import android.text.TextUtils;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class FeatureApplogListener implements InterfaceC595302Ds {
    public static final FeatureApplogListener a = new FeatureApplogListener();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(328));

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.InterfaceC595302Ds
    public final void LIZ(String str, JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        Object objOpt;
        Object objOpt2;
        Object objOpt3;
        String strOptString3;
        if (str == null || !((Set) b.getValue()).contains(str)) {
            return;
        }
        int iOptInt = 0;
        Object objOpt4 = null;
        String str2 = "";
        switch (str.hashCode()) {
            case -1916895392:
                if (str.equals("refresh_homepage_hot")) {
                    FeatureManager featureManager = FeatureManager.LIZ;
                    featureManager.LJII(1, "refresh_aweme_list");
                    featureManager.LJII(0, "max_visited_aweme_item_index");
                    featureManager.removeFeature("total_shrink_count");
                    featureManager.removeFeature("total_common_shrink_count");
                    break;
                }
                break;
            case -1812666796:
                if (str.equals("ttliveplayer_live_player_play_start")) {
                    FeatureManager featureManager2 = FeatureManager.LIZ;
                    if (jSONObject == null || (strOptString = jSONObject.optString("use_scene")) == null) {
                        strOptString = "";
                    }
                    featureManager2.LJIILL("use_scene", strOptString, FeatureType.DYNAMIC);
                    if (jSONObject != null && (strOptString2 = jSONObject.optString("create_scene")) != null) {
                        str2 = strOptString2;
                    }
                    featureManager2.LJIILL("create_scene", str2, FeatureType.DYNAMIC);
                    break;
                }
                break;
            case -1617968008:
                if (str.equals("video_play")) {
                    FeatureManager featureManager3 = FeatureManager.LIZ;
                    if (jSONObject != null && (objOpt = jSONObject.opt("enter_from")) != null) {
                        str2 = objOpt;
                    }
                    featureManager3.LJIILL("video_play_enter_from", str2, FeatureType.DYNAMIC);
                    featureManager3.LJIILL("video_play_time", Long.valueOf(System.currentTimeMillis()), FeatureType.DYNAMIC);
                    break;
                }
                break;
            case -1499742021:
                if (str.equals("livesdk_short_task_banner_click")) {
                    FeatureManager.LIZ.LJII(jSONObject, "livesdk_short_task_banner_click");
                    break;
                }
                break;
            case -1477426632:
                if (str.equals("homepage_tab_stay_time")) {
                    if (jSONObject != null) {
                        objOpt4 = jSONObject.opt("tab_id");
                    }
                    if (Intrinsics.areEqual(objOpt4, "homepage_tablive")) {
                        FeatureManager featureManager4 = FeatureManager.LIZ;
                        featureManager4.removeFeature("tablive_guide_id");
                        featureManager4.removeFeature("tablive_guide_anchor_id");
                        break;
                    }
                }
                break;
            case -917606481:
                if (str.equals("livesdk_redpackage_click")) {
                    FeatureManager.LIZ.LJII(jSONObject, "livesdk_redpackage_click");
                    break;
                }
                break;
            case -911017139:
                if (str.equals("play_session_events")) {
                    if (jSONObject != null) {
                        objOpt4 = jSONObject.opt("video_play_end");
                    }
                    if (TextUtils.equals(String.valueOf(objOpt4), ProfileManager.VERSION)) {
                        FeatureManager featureManager5 = FeatureManager.LIZ;
                        if (jSONObject != null && (objOpt2 = jSONObject.opt("group_id")) != null) {
                            str2 = objOpt2;
                        }
                        featureManager5.LJII(str2, "video_play_end");
                        break;
                    }
                }
                break;
            case 282427540:
                if (str.equals("video_play_end")) {
                    FeatureManager featureManager6 = FeatureManager.LIZ;
                    if (jSONObject != null && (objOpt3 = jSONObject.opt("group_id")) != null) {
                        str2 = objOpt3;
                    }
                    featureManager6.LJII(str2, str);
                    break;
                }
                break;
            case 1522908064:
                if (str.equals("livesdk_product_entrance_click")) {
                    FeatureManager.LIZ.LJII(jSONObject, "livesdk_product_entrance_click");
                    break;
                }
                break;
            case 1550932427:
                if (str.equals("enter_homepage_tab")) {
                    if (jSONObject == null || (strOptString3 = jSONObject.optString("tab_id")) == null) {
                        strOptString3 = null;
                    }
                    if (TextUtils.equals(strOptString3, "homepage_hot")) {
                        FeatureManager featureManager7 = FeatureManager.LIZ;
                        if (jSONObject != null) {
                            objOpt4 = jSONObject.optString("enter_from");
                        }
                        featureManager7.LJII(objOpt4, "homepage_hot_refer_page");
                        break;
                    } else {
                        FeatureManager.LIZ.LJII(Long.valueOf(System.currentTimeMillis()), "enter_other_homepage_tab_time");
                        break;
                    }
                }
                break;
            case 1633729914:
                if (str.equals("feed_aweme_shrink_result")) {
                    if (jSONObject != null) {
                        iOptInt = jSONObject.optInt("delete_all_count");
                    }
                    FeatureManager featureManager8 = FeatureManager.LIZ;
                    featureManager8.LJIILL("total_shrink_count", Integer.valueOf(iOptInt), FeatureType.DYNAMIC);
                    featureManager8.LJIILL("total_common_shrink_count", Integer.valueOf(iOptInt), FeatureType.DYNAMIC);
                    break;
                }
                break;
        }
    }
}
