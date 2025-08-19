package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16aA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20840716aA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map map) {
        Map<? extends String, ? extends String> extraMap = MapsKt__MapsKt.emptyMap();
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        eventMapBuilderNewBuilder.appendParam(extraMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_add_success", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "mobAddCompilationSuccess", "(Ljava/util/Map;Ljava/util/Map;)V", "0");
    }

    public static void LIZLLL(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_compilation_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "mobCompilationPanelShow", "(Ljava/lang/String;)V", "0");
    }

    public static void LIZJ(String enterFrom, String compilationId) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(compilationId, "compilationId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("compilation_id", compilationId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_compilation_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "mobCompilationPanelClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String enterFrom, Map map, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (z) {
            str = "create_compilation";
        } else {
            str = "add_compilation";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_banned_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "mobBannedToastShow", "(Ljava/lang/String;ZLjava/util/Map;)V", "0");
    }

    public static void LJ(String enterFrom, Map extraMap, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (z) {
            str = "create_compilation_cell_click";
        } else {
            str = "add_compilation_cell_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) extraMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "mobSettingClick", "(Ljava/lang/String;ZLjava/util/Map;)V", "0");
    }

    public static void LJI(String enterFrom, Map extraMap, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(extraMap, "extraMap");
        if (z) {
            str = "create_compilation_cell_show";
        } else {
            str = "add_compilation_cell_show";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) extraMap);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "com.ss.android.ugc.aweme.mix.mob.AddCompilationMobHelper", "mobSettingShow", "(Ljava/lang/String;ZLjava/util/Map;)V", "0");
    }
}
