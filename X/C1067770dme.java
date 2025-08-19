package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

/* renamed from: X.0dme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067770dme {
    public static String LIZIZ(int i) {
        if (i != 1) {
            if (i == 2) {
                return "click_personal_collection";
            }
            throw new IllegalArgumentException("wrong action value");
        }
        return "show_personal_collection";
    }

    public static void LJFF(String str) {
        String strLIZIZ = LIZIZ(1);
        EventMapBuilder eventMapBuilderLIZ = LIZ("entertainment", "collection_entertainment");
        eventMapBuilderLIZ.appendParam("entertainment_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onMediumItemAction", "(ILjava/lang/String;)V", ProfileManager.VERSION);
    }

    public static EventMapBuilder LIZ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        return eventMapBuilderNewBuilder;
    }

    public static void LJ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty("")) {
            eventMapBuilderNewBuilder.appendParam("tab_name", "");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_tag");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_collection_tag");
        eventMapBuilderNewBuilder.appendParam("tag_id", str);
        eventMapBuilderNewBuilder.appendParam("process_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_tag_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "mobEnterCollectionTagDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LIZJ(Challenge challenge, Map map) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty("")) {
            eventMapBuilderNewBuilder.appendParam("tab_name", "");
        }
        if (map != null) {
            eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_tag");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "tag");
        eventMapBuilderNewBuilder.appendParam("tag_id", challenge.getCid());
        String challengeName = challenge.getChallengeName();
        if (!TextUtils.isEmpty(challengeName) && challengeName.charAt(0) == '#') {
            challengeName = challengeName.substring(1);
        }
        eventMapBuilderNewBuilder.appendParam("tag_name", challengeName);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "mobClickCollectionChallenge", "(Lcom/ss/android/ugc/aweme/discover/model/Challenge;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", ProfileManager.VERSION);
    }

    public static void LIZLLL(String str, String str2, String str3, String str4) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty("entertainment")) {
            eventMapBuilderNewBuilder.appendParam("tab_name", "entertainment");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, str3);
        eventMapBuilderNewBuilder.appendParam("tag_id", str);
        eventMapBuilderNewBuilder.appendParamIfNotNull("view_type", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "mobClickCollectionMedium", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void LJI(int i, String str, String str2, String str3) {
        String strLIZIZ = LIZIZ(i);
        EventMapBuilder eventMapBuilderLIZ = LIZ("prop", str2);
        eventMapBuilderLIZ.appendParam("prop_id", str);
        eventMapBuilderLIZ.appendParam("tab_name", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onPropItemAction", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
    }
}
