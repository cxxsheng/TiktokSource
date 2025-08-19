package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997300bwz {
    public static final String LIZIZ(NearbyPageType nearbyPageType) {
        Intrinsics.checkNotNullParameter(nearbyPageType, "<this>");
        int i = C0GAJ.LIZ[nearbyPageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (C1002590c5W.LIZIZ(NearbyPageType.TAB_NEARBY).isFullScreen()) {
                    return "full";
                }
                return "life_dual";
            }
            return "dual_idpt";
        }
        return "life";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final org.json.JSONObject LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r10, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r11) throws org.json.JSONException {
        /*
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            boolean r0 = X.C997450bxE.LIZ
            java.lang.String r4 = "outer_card_id"
            java.lang.String r5 = "fresh_session_id"
            java.lang.String r6 = "groupon_session_id"
            r7 = 1
            r2 = 0
            if (r0 == 0) goto Lda
            com.ss.android.ugc.aweme.feed.model.Aweme r9 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils.LIZ
            if (r9 == 0) goto L59
            boolean r0 = r9.nearbyIsRight
            if (r0 == 0) goto Ld6
            java.lang.String r1 = "1"
        L20:
            java.lang.String r0 = "is_right"
            r3.put(r0, r1)
            java.lang.String r0 = r9.nearbyOuterCardId
            r3.put(r4, r0)
            java.lang.String r1 = "outer_card_order"
            int r0 = r9.nearbyOuterCardOrder
            r3.put(r1, r0)
            java.lang.String r0 = r9.getAid()
            java.lang.String r8 = "initial_item_id"
            r3.put(r8, r0)
            java.lang.String r1 = "initial_group_id"
            java.lang.String r0 = r9.getAid()
            r3.put(r1, r0)
            java.lang.String r0 = r9.getAid()
            r3.put(r8, r0)
            com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct r0 = r9.getGrouponTransStruct()
            if (r0 == 0) goto L59
            java.lang.String r1 = "initial_recommend_info"
            java.lang.String r0 = r0.LIZJ()
            r3.put(r1, r0)
        L59:
            java.lang.String r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils.LIZIZ
            r3.put(r6, r0)
            java.lang.String r0 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils.LIZJ
            r3.put(r5, r0)
            java.lang.String r1 = com.ss.android.ugc.aweme.bizmodule.common.detail.NearbyInnerPageUtils.LIZIZ
            java.lang.String r0 = "feed_list_id"
            r3.put(r0, r1)
            if (r10 == 0) goto Ld4
            int r0 = r10.feedPosition
        L6e:
            int r1 = r0 + 1
            java.lang.String r0 = "inner_card_order"
            r3.put(r0, r1)
            if (r10 == 0) goto Lb1
            com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct r0 = r10.getGrouponTransStruct()
            if (r0 == 0) goto L86
            java.lang.String r1 = "recommend_info"
            java.lang.String r0 = r0.LIZJ()
            r3.put(r1, r0)
        L86:
            boolean r0 = r10.isNearbyFullFeed
            if (r0 != r7) goto Lb1
            java.lang.String r0 = r10.nearbySessionId
            r3.put(r6, r0)
            java.lang.String r0 = r10.nearbyFreshSessionId
            r3.put(r5, r0)
            java.lang.String r0 = r10.getAid()
            r3.put(r4, r0)
            int r0 = r10.feedPosition
            int r0 = r0 + 1
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "life_dual_order"
            r3.put(r0, r1)
            java.lang.String r1 = com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyVideoMobHelper.LJII()
            java.lang.String r0 = "tab_city"
            r3.put(r0, r1)
        Lb1:
            java.lang.String r1 = LIZIZ(r11)
            java.lang.String r0 = "life_homepage_fresh_type"
            r3.put(r0, r1)
            X.0bIx r0 = com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager.Companion
            r0.getClass()
            com.bytedance.locallife.aweme.groupon.bizmodule.undertake.manager.NewNearbyUndertakeManager r0 = X.C972480bIx.LIZ(r11)
            if (r0 == 0) goto Lcb
            org.json.JSONObject r0 = r0.getDrainageParamsToJSON()
            if (r0 != 0) goto Ld0
        Lcb:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        Ld0:
            X.C021S.LIZLLL(r3, r0, r2)
            return r3
        Ld4:
            r0 = 0
            goto L6e
        Ld6:
            java.lang.String r1 = "0"
            goto L20
        Lda:
            if (r10 == 0) goto Lb1
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C997300bwz.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType):org.json.JSONObject");
    }
}
