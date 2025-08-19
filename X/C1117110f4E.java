package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.ugc.aweme.following.ui.widget.WidgetsInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f4E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117110f4E {
    public static final Keva LIZ = Keva.getRepo("follow_widget_guide_repo");

    public static void LIZ(List list) {
        Set<Integer> linkedHashSet;
        Set<Integer> widgetsInstalled;
        if (list == null) {
            return;
        }
        Keva keva = LIZ;
        try {
            WidgetsInfo widgetsInfo = (WidgetsInfo) GsonUtil.fromJson(keva.getString("follow_update_widgets_store", ""), WidgetsInfo.class);
            WidgetsInfo widgetsInfo2 = new WidgetsInfo();
            if (widgetsInfo == null || (widgetsInstalled = widgetsInfo.getWidgetsInstalled()) == null || (linkedHashSet = CollectionsKt___CollectionsKt.toMutableSet(widgetsInstalled)) == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            linkedHashSet.removeAll(list);
            widgetsInfo2.setWidgetsInstalled(linkedHashSet);
            keva.storeString("follow_update_widgets_store", GsonUtil.toJson(widgetsInfo2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ui.w.fol30", "remsto4widid", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.log("FollowWidgetKevaUtil", "remove widgetsStore failed");
        }
    }

    public static boolean LIZIZ(String str) {
        Keva keva = LIZ;
        long j = keva.getLong("follow_feed_last_show_time", -1L);
        long j2 = keva.getLong("following_list_last_show_time", -1L);
        if (Intrinsics.areEqual(str, "homepage_follow")) {
            if ((j == -1 || System.currentTimeMillis() - j > 1123200000) && keva.getInt("follow_widget_showed_times_in_feed", 0) < C2074407xj.LIZ) {
                return true;
            }
            return false;
        }
        if (Intrinsics.areEqual(str, "following")) {
            AppWidgetUtils.LIZ.getRomStatus().getClass();
            if (RomStatusUtil.LJI()) {
                return false;
            }
            if ((j2 == -1 || System.currentTimeMillis() - j2 > 1123200000) && keva.getInt("follow_widget_showed_times_in_list", 0) < C2074407xj.LIZIZ) {
                return true;
            }
            return false;
        }
        return false;
    }
}
