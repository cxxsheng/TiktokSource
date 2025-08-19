package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0twp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1689120twp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJFF(Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) extra);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("selection_button_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.panel.mob.LvpMobHelper", "com.ss.android.ugc.aweme.ml.video.panel.mob.LvpMobHelper", "selectBtnShow", "(Ljava/util/Map;)V", "0");
    }

    public static void LIZ(String str, Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) extra);
        C1697090u9g.LJIILJJIL(str, "purchase_full_episode_click", eventMapBuilder.builder(), aweme, null);
    }

    public static void LIZIZ(String str, Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) extra);
        eventMapBuilder.appendParam("enter_method", "select_panel");
        C1697090u9g.LJIILJJIL(str, "lv_member_btn_click", eventMapBuilder.builder(), aweme, null);
    }

    public static void LIZJ(String str, Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) extra);
        C1697090u9g.LJIILJJIL(str, "purchase_full_episode_show", eventMapBuilder.builder(), aweme, null);
    }

    public static void LJ(String str, Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) extra);
        C1697090u9g.LJIILJJIL(str, "selection_button_click", eventMapBuilder.builder(), aweme, null);
    }

    public static void LJI(Aweme aweme, String str, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) extra);
        eventMapBuilder.appendParam("enter_method", "auto");
        C1697090u9g.LJIILJJIL(str, "selection_panel_show", eventMapBuilder.builder(), aweme, null);
    }

    public static void LJII(String str, Aweme aweme, Map extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) extra);
        eventMapBuilder.appendParam("enter_method", "select_panel");
        C1697090u9g.LJIILJJIL(str, "lv_member_btn_show", eventMapBuilder.builder(), aweme, null);
    }

    public static void LIZLLL(Aweme aweme, String str, Map extra, boolean z) {
        String str2;
        String imprId;
        Intrinsics.checkNotNullParameter(extra, "extra");
        String str3 = "favourite_selection";
        if (z) {
            str2 = "favourite_selection";
        } else {
            str2 = "cancel_favourite_selection";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_panel_button");
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) extra);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (c882420Ycn.LIZJ(str) != null && (imprId = c882420Ycn.LIZJ(str).getImprId()) != null && imprId.length() != 0) {
            eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZJ(str));
        }
        if (aweme != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            if (!z) {
                str3 = "cancel_favourite_selection";
            }
            C1697090u9g.LIZJ(eventMapBuilderNewBuilder, aweme, null, str3);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.panel.mob.LvpMobHelper", "com.ss.android.ugc.aweme.ml.video.panel.mob.LvpMobHelper", "logCollectClick", "(Ljava/lang/String;ZLjava/util/Map;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }
}
