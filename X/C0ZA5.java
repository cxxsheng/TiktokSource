package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("user_personal_search_tab_config")
/* renamed from: X.0ZA5, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZA5 {
    public static final C0ZA5 LIZ = new C0ZA5();
    public static final List<TabFeedModel> LIZIZ;
    public static final List<TabFeedModel> LIZJ;
    public static final List<? extends TabFeedModel> LIZLLL;

    static {
        TabFeedModel tabFeedModel = new TabFeedModel("contents", "作品", 101);
        tabFeedModel.extra = MapsKt__MapsKt.hashMapOf(TuplesKt.to("search_channel", "aweme_personal_home_video"));
        TabFeedModel tabFeedModel2 = new TabFeedModel("liked", "喜欢", 102);
        tabFeedModel2.extra = MapsKt__MapsKt.hashMapOf(TuplesKt.to("search_channel", "aweme_favorite_video"));
        LIZIZ = CollectionsKt__CollectionsKt.mutableListOf(tabFeedModel, tabFeedModel2);
        TabFeedModel tabFeedModel3 = new TabFeedModel("history", "观看历史", 105);
        tabFeedModel3.extra = MapsKt__MapsKt.hashMapOf(TuplesKt.to("search_channel", "aweme_viewed_video"));
        LIZJ = CollectionsKt__CollectionsKt.mutableListOf(tabFeedModel3);
        List<? extends TabFeedModel> list = null;
        Object[] objArr = (Object[]) SettingsManager.getInstance().getValueSafely("user_personal_search_tab_config", TabFeedModel[].class, null);
        if (objArr != null) {
            list = ArraysKt___ArraysKt.toList(objArr);
        }
        LIZLLL = list;
    }

    public static List LIZ(boolean z) {
        if (!z) {
            return LIZIZ.subList(0, 1);
        }
        List<? extends TabFeedModel> list = LIZLLL;
        if (list != null) {
            Intrinsics.checkNotNull(list);
            if (true ^ list.isEmpty()) {
                Intrinsics.checkNotNull(list);
                return list;
            }
        }
        return LIZIZ;
    }

    public static String LIZIZ(String tabType) {
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        switch (tabType.hashCode()) {
            case -567321830:
                if (!tabType.equals("contents")) {
                    return "";
                }
                return "personal_homepage_work";
            case -314497661:
                if (!tabType.equals("private")) {
                    return "";
                }
                return "personal_homepage_private";
            case 102974381:
                if (!tabType.equals("liked")) {
                    return "";
                }
                return "personal_homepage_like";
            case 926934164:
                if (!tabType.equals("history")) {
                    return "";
                }
                return "personal_homepage_seen";
            case 949444906:
                if (!tabType.equals("collect")) {
                    return "";
                }
                return "personal_homepage_collect";
            default:
                return "";
        }
    }
}
