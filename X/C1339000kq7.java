package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.DataConvertKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.UUID;

/* renamed from: X.0kq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339000kq7 {
    public static boolean LIZJ(Aweme aweme, String str) {
        if (aweme != null && TextUtils.equals(str, "collection_video") && aweme.isCollected()) {
            if (!aweme.isCanPlay() || C2026907q4.LIZIZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZIZ(Context context, NewFaceStickerBean newFaceStickerBean, String str) {
        String str2 = newFaceStickerBean.id;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty("")) {
            eventMapBuilderNewBuilder.appendParam("tab_name", "");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", "collection_prop");
        eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_CONTENT, "prop");
        eventMapBuilderNewBuilder.appendParam("prop_id", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_personal_collection", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "mobClickCollectionSticker", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        String str3 = newFaceStickerBean.id;
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty("")) {
            eventMapBuilderNewBuilder2.appendParam("tab_name", "");
        }
        eventMapBuilderNewBuilder2.appendParam("enter_from", "collection_prop");
        eventMapBuilderNewBuilder2.appendParam("enter_method", str);
        eventMapBuilderNewBuilder2.appendParam("prop_id", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_prop_detail", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "mobEnterCollectionPropDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", ProfileManager.VERSION);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://stickers/detail");
        smartRouteBuildRoute.withParam("extra_stickers", Lists.LIZ(newFaceStickerBean.id));
        smartRouteBuildRoute.withParam("previous_page", "collection_prop");
        smartRouteBuildRoute.withParam("shoot_previous_page", "collection_prop");
        smartRouteBuildRoute.withParam("enter_timestamp", System.currentTimeMillis());
        smartRouteBuildRoute.withParam("extra_features_json", DataConvertKt.LIZIZ(newFaceStickerBean.extra, "effect_vid_features"));
        smartRouteBuildRoute.open();
    }

    public static void LIZ(Context context, Music music, boolean z, String str) {
        if (music == null) {
            return;
        }
        if (music.getMusicStatus() == 0) {
            String offlineDesc = music.getOfflineDesc();
            if (TextUtils.isEmpty(offlineDesc)) {
                offlineDesc = context.getString(R.string.__res_0x7f11602a);
            }
            DmtToast.makeNeutralToast(context, offlineDesc).show();
            return;
        }
        if (!z) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("group_id", "");
            eventMapBuilder.appendParam("author_id", "");
            eventMapBuilder.appendParam("music_id", music.getMid());
            eventMapBuilder.appendParam("enter_from", "personal_homepage");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail_failed", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavouriteUtils", "com.ss.android.ugc.aweme.favorites.utils.FavouriteUtils", "jumpToMusicDetail", "(Landroid/content/Context;Lcom/ss/android/ugc/aweme/music/model/Music;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", ProfileManager.VERSION);
            return;
        }
        String string = UUID.randomUUID().toString();
        String mid = music.getMid();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (!TextUtils.isEmpty("")) {
            eventMapBuilderNewBuilder.appendParam("tab_name", "");
        }
        eventMapBuilderNewBuilder.appendParam("music_id", mid);
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("process_id", string);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam("ugc_to_pgc_meta", "0");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_music_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "mobEnterMusicDetail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", ProfileManager.VERSION);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "aweme://music/detail/");
        smartRouteBuildRoute.withParam("id", music.getMid());
        smartRouteBuildRoute.withParam("shoot_previous_page", "personal_homepage");
        smartRouteBuildRoute.withParam("previous_page", "personal_homepage");
        smartRouteBuildRoute.withParam("process_id", string);
        smartRouteBuildRoute.withParam("extra_music_from", "personal_homepage");
        smartRouteBuildRoute.withParam("multi_music", 1);
        smartRouteBuildRoute.open();
    }
}
