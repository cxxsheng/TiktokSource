package X;

import com.example.ug.explore.api.widget.AppWidgetKey;
import java.util.EnumSet;
import java.util.Iterator;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0f5R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117860f5R {
    public static final AppWidgetKey LIZIZ(String str) {
        Object next;
        if (str != null) {
            EnumSet enumSetAllOf = EnumSet.allOf(AppWidgetKey.class);
            Intrinsics.checkNotNullExpressionValue(enumSetAllOf, "allOf(...)");
            Iterator it = enumSetAllOf.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((AppWidgetKey) next).getValue(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AppWidgetKey appWidgetKey = (AppWidgetKey) next;
            if (appWidgetKey != null) {
                return appWidgetKey;
            }
        }
        return null;
    }

    public static final AppWidgetKey LIZ(String clazzName) {
        Intrinsics.checkNotNullParameter(clazzName, "clazzName");
        String strSubstring = clazzName.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) clazzName, ".", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return (AppWidgetKey) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("TaskPageAppWidgetProvider", AppWidgetKey.TASK_PAGE_APP_WIDGET), TuplesKt.to("LiveSmallWidgetProvider", AppWidgetKey.LIVE_SMALL_APP_WIDGET), TuplesKt.to("LiveMediumWidgetProvider", AppWidgetKey.LIVE_MEDIUM_APP_WIDGET), TuplesKt.to("FriendFakeIconWidgetProvider", AppWidgetKey.FRIEND_WIDGET), TuplesKt.to("SearchWidgetWordWithToolsProvider", AppWidgetKey.SEARCH_WORDS_WITH_TOOLS_WIDGET), TuplesKt.to("SearchWidgetWordWithToolsProvider2", AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2), TuplesKt.to("SearchWidgetWordWithHotspotProvider", AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET), TuplesKt.to("SearchAiWidgetProvider", AppWidgetKey.SEARCH_AI_WIDGET_11), TuplesKt.to("CloseFriendsWidgetSmallProvider", AppWidgetKey.CLOSE_FRIEND_WIDGET), TuplesKt.to("ShoppingAppWidgetProvider", AppWidgetKey.SHOPPING_APP_WIDGET), TuplesKt.to("FakeIconWidgetProviderV2", AppWidgetKey.FAKE_ICON), TuplesKt.to("CameraAppWidgetProvider", AppWidgetKey.CAMERA_APP_WIDGET), TuplesKt.to("IMFriendsWidgetProvider", AppWidgetKey.IM_FRIEND_WIDGET), TuplesKt.to("FollowUpdateSmallWidgetProvider", AppWidgetKey.HOMEPAGE_FOLLOW_SMALL_WIDGET), TuplesKt.to("FollowUpdateBigWidgetProvider", AppWidgetKey.HOMEPAGE_FOLLOW_BIG_WIDGET), TuplesKt.to("MyCollectionWidgetProvider", AppWidgetKey.MY_COLLECTION_WIDGET), TuplesKt.to("PublishGuideWidgetProvider", AppWidgetKey.PUBLISH_GUIDE_WIDGET), TuplesKt.to("DesktopIconFollowProvider", AppWidgetKey.DESKTOP_ICON_FOLLOW), TuplesKt.to("DesktopIconMessageProvider", AppWidgetKey.DESKTOP_ICON_MESSAGE), TuplesKt.to("ShoppingIconWidgetProvider", AppWidgetKey.DESKTOP_ICON_SHOPPING), TuplesKt.to("DesktopIconLiveProvider", AppWidgetKey.DESKTOP_ICON_LIVE), TuplesKt.to("HangoutWidgetGuideProvider", AppWidgetKey.DESKTOP_ICON_HANGOUT), TuplesKt.to("HangoutWidgetEnhanceProvider", AppWidgetKey.DESKTOP_WIDGET_HANGOUT_22), TuplesKt.to("HangoutWidgetSummaryProvider", AppWidgetKey.DESKTOP_WIDGET_HANGOUT_42), TuplesKt.to("HangoutWidgetGalleryProvider", AppWidgetKey.DESKTOP_WIDGET_HANGOUT_44), TuplesKt.to("DesktopIconPlayletCenterProvider", AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER), TuplesKt.to("PlayletWidget22Provider", AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_22), TuplesKt.to("PlayletRankWidget42Provider", AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_RANK_42), TuplesKt.to("PlayletGoldCoinWidget42Provider", AppWidgetKey.DESKTOP_ICON_PLAYLET_CENTER_GOLD_COIN_42), TuplesKt.to("DesktopIconLifeGrouponProvider", AppWidgetKey.DESKTOP_ICON_LIFE_GROUPON), TuplesKt.to("SearchMiuiWidgetProvider", AppWidgetKey.SEARCH_MIUI_WIDGET), TuplesKt.to("MLVideoWidgetProvider", AppWidgetKey.ML_VIDEO_WIDGET_11), TuplesKt.to("MallXiaoMiWidgetProvider", AppWidgetKey.MALL_MIUI_WIDGET), TuplesKt.to("TaskPageMiuiWidgetProvider", AppWidgetKey.TASK_PAGE_MIUI_WIDGET), TuplesKt.to("TaskPageApp11WidgetProvider", AppWidgetKey.TASK_PAGE_APP_WIDGET_11), TuplesKt.to("TaskPageApp41WidgetProvider", AppWidgetKey.TASK_PAGE_APP_WIDGET_41), TuplesKt.to("TaskPageWeather22WidgetProvider", AppWidgetKey.TASK_PAGE_WEATHER_WIDGET_22), TuplesKt.to("DesktopIconCCMProvider", AppWidgetKey.DESKTOP_ICON_CCM), TuplesKt.to("LegoCoinWidgetProvider", AppWidgetKey.LEGO_COIN_WIDGET_22), TuplesKt.to("IMStreakPetWidgetProvider", AppWidgetKey.STREAK_PET_WIDGET), TuplesKt.to("DesktopIconMiniGameProvider", AppWidgetKey.MICRO_GAME_WIDGET_11), TuplesKt.to("DesktopIconMiniAppProvider", AppWidgetKey.MICRO_APP_WIDGET_11), TuplesKt.to("HotspotWidgetProvider", AppWidgetKey.HOTSOPT_SEARCH_WIDGET), TuplesKt.to("FeedMiuiWidgetProvider", AppWidgetKey.FEED_MIUI_WIDGET), TuplesKt.to("LiveMiuiSmallWidgetProvider", AppWidgetKey.LIVE_MIUI_SMALL_WPP_WIDGET), TuplesKt.to("UgAwemeWidget22Provider", AppWidgetKey.UG_AWEME_WIDGET_22), TuplesKt.to("UgAwemeWidget24Provider", AppWidgetKey.UG_AWEME_WIDGET_24)).get(strSubstring);
    }
}
