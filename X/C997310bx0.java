package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.bizmodule.common.detail.GuessLikeInnerFeedParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bx0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997310bx0 {
    public static Map LIZ(Aweme aweme, GuessLikeInnerFeedParam feedParam) {
        String aid;
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> trackParamsPage = feedParam.getTrackParamsPage();
        if (trackParamsPage != null) {
            for (Map.Entry<String, String> entry : trackParamsPage.entrySet()) {
                if (C1009520cGh.LIZ(entry.getValue())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        }
        Map<String, String> trackParamsSelf = feedParam.getTrackParamsSelf();
        String aid2 = null;
        if (trackParamsSelf != null) {
            for (Map.Entry<String, String> entry2 : trackParamsSelf.entrySet()) {
                if (Intrinsics.areEqual("recommend_info", entry2.getKey())) {
                    linkedHashMap.put("initial_recommend_info", entry2.getValue());
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (Intrinsics.areEqual(aid, feedParam.getAid())) {
                        linkedHashMap.put("recommend_info", entry2.getValue());
                    }
                }
                if (Intrinsics.areEqual("is_right", entry2.getKey())) {
                    linkedHashMap.put("is_right", entry2.getValue());
                }
                if (Intrinsics.areEqual("show_index", entry2.getKey())) {
                    linkedHashMap.put("outer_card_order", entry2.getValue());
                }
                if (Intrinsics.areEqual("distance_label", entry2.getKey())) {
                    linkedHashMap.put("distance_label", entry2.getValue());
                }
                if (Intrinsics.areEqual("poi_distance", entry2.getKey())) {
                    linkedHashMap.put("poi_distance", entry2.getValue());
                }
            }
        }
        if (C1009520cGh.LIZ(feedParam.getCardId())) {
            linkedHashMap.put("outer_card_id", feedParam.getCardId());
            linkedHashMap.put("initial_item_id", feedParam.getCardId());
        } else {
            linkedHashMap.put("outer_card_id", feedParam.getAid());
            linkedHashMap.put("initial_item_id", feedParam.getAid());
        }
        linkedHashMap.put("life_fresh_action_type", "fresh_inner_feed");
        if (aweme != null) {
            GrouponTransStruct grouponTransStruct = aweme.getGrouponTransStruct();
            if (grouponTransStruct != null && C1009520cGh.LIZ(grouponTransStruct.LIZJ())) {
                linkedHashMap.put("recommend_info", grouponTransStruct.LIZJ());
            }
            aid2 = aweme.getAid();
        }
        if (Intrinsics.areEqual(aid2, feedParam.getAid())) {
            linkedHashMap.put("first_inner_item", ProfileManager.VERSION);
        } else {
            linkedHashMap.put("first_inner_item", "0");
        }
        linkedHashMap.put("nearby_inner_source", String.valueOf(feedParam.getSource()));
        return linkedHashMap;
    }
}
