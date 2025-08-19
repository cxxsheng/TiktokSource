package X;

import android.net.Uri;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.ProfileUpstairsShopEntrance;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10V9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10V9 {
    /* JADX WARN: Removed duplicated region for block: B:10:0x000f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(boolean r2, X.C19348710g6 r3) {
        /*
            if (r2 == 0) goto L5
            java.lang.String r2 = "personal_homepage"
        L4:
            return r2
        L5:
            if (r3 == 0) goto Lf
            java.lang.String r2 = r3.LJIJ
            if (r2 != 0) goto L13
            java.lang.String r2 = r3.LJI
            if (r2 != 0) goto L11
        Lf:
            java.lang.String r2 = "others_homepage"
        L11:
            if (r3 == 0) goto L4
        L13:
            android.os.Bundle r1 = r3.LJLILLLLZI
            if (r1 == 0) goto L4
            java.lang.String r0 = "enter_from_merge"
            java.lang.String r0 = r1.getString(r0)
            if (r0 == 0) goto L4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10V9.LIZIZ(boolean, X.10g6):java.lang.String");
    }

    public static String LIZ(boolean z, C19348710g6 c19348710g6, String str) {
        String str2;
        if (z) {
            str2 = "personal_homepage";
        } else if (c19348710g6 == null || ((str2 = c19348710g6.LJIJ) == null && (str2 = c19348710g6.LJI) == null)) {
            str2 = "others_homepage";
        }
        if (str == null && !Intrinsics.areEqual(str2, "homepage_hot") && !Intrinsics.areEqual(str2, "homepage_follow")) {
            if (Intrinsics.areEqual(str2, "live")) {
                return "live";
            }
            return "others";
        }
        return UGCMonitor.TYPE_VIDEO;
    }

    public static void LJ(boolean z, String eventName, User user, Map map) {
        String str;
        Integer numValueOf;
        ProfileUpstairsShopEntrance profileUpstairsShopEntrance;
        String uid;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String guideWordingNormal = null;
        if (!z) {
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
            str = "others_homepage";
        } else {
            str = "personal_homepage";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("tab_name", "shop");
        if (user != null) {
            numValueOf = Integer.valueOf(user.getFollowStatus());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("relation_tag", numValueOf);
        eventMapBuilderNewBuilder.appendParam("relation_type", "");
        if (user != null && (profileUpstairsShopEntrance = user.getProfileUpstairsShopEntrance()) != null) {
            guideWordingNormal = profileUpstairsShopEntrance.getGuideWordingNormal();
        }
        eventMapBuilderNewBuilder.appendParam("upstairs_title", guideWordingNormal);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaShopEntrance", "com.ss.android.ugc.aweme.profile.panda.PandaShopEntrance$Companion", "realMobProfileShopEntranceEvent", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/util/Map;)V", "0");
    }

    public static void LIZJ(User user, String eventName, String str, String str2, String str3) {
        Map<String, Object> ecomExtraDatas;
        ProfileUpstairsShopEntrance profileUpstairsShopEntrance;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (user != null && (profileUpstairsShopEntrance = user.getProfileUpstairsShopEntrance()) != null) {
            ecomExtraDatas = profileUpstairsShopEntrance.getEcomExtraDatas();
        } else {
            ecomExtraDatas = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        eventMapBuilderNewBuilder.appendParam("entrance_location", str);
        eventMapBuilderNewBuilder.appendParam("store_source_page", str2);
        eventMapBuilderNewBuilder.appendParam("store_group_type", str3);
        C541101x0.LIZ(ecomExtraDatas, eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.PandaShopEntrance", "com.ss.android.ugc.aweme.profile.panda.PandaShopEntrance$Companion", "mobEcoShopEntranceEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/profile/model/User;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static String LIZLLL(String str, String str2, String str3, String str4, boolean z) {
        String queryParameter;
        Uri uriBuild = Uri.parse(str).buildUpon().appendQueryParameter("store_source_page", str3).appendQueryParameter("store_group_type", str4).appendQueryParameter("disable_enter_anim", String.valueOf(z)).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        Set<String> queryParameterNamesSafely = SchemaUtilsKt.getQueryParameterNamesSafely(uriBuild);
        if (queryParameterNamesSafely == null) {
            return null;
        }
        Uri.Builder builderClearQuery = uriBuild.buildUpon().clearQuery();
        for (String str5 : queryParameterNamesSafely) {
            if (Intrinsics.areEqual(str5, "entrance_location")) {
                queryParameter = str2;
            } else {
                queryParameter = uriBuild.getQueryParameter(str5);
            }
            builderClearQuery.appendQueryParameter(str5, queryParameter);
        }
        Uri uriBuild2 = builderClearQuery.build();
        if (uriBuild2 == null) {
            return null;
        }
        return uriBuild2.toString();
    }
}
