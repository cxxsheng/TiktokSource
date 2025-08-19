package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Ca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19248510Ca {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String moduleName, int i) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_play_game");
        eventMapBuilderNewBuilder.appendParam("module_name", moduleName);
        eventMapBuilderNewBuilder.appendParam("section_index", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_module_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "moduleShow", "(Ljava/lang/String;ILjava/lang/String;)V", "0");
    }

    public static void LIZJ(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_game");
        eventMapBuilderNewBuilder.appendParam("mp_id", str2);
        eventMapBuilderNewBuilder.appendParam("mp_name", str3);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "21042");
        eventMapBuilderNewBuilder.appendParam("launch_from", "homepage_pad_play_game");
        eventMapBuilderNewBuilder.appendParam("location", "homepage");
        eventMapBuilderNewBuilder.appendParam("biz_location", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "mpClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZLLL(String str, String str2, String str3) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_game");
        eventMapBuilderNewBuilder.appendParam("mp_id", str2);
        eventMapBuilderNewBuilder.appendParam("mp_name", str3);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "21042");
        eventMapBuilderNewBuilder.appendParam("launch_from", "homepage_pad_play_game");
        eventMapBuilderNewBuilder.appendParam("location", "homepage");
        eventMapBuilderNewBuilder.appendParam("biz_location", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("mp_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "mpShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(int i, String str, String clickPosition, String str2, String str3) {
        Intrinsics.checkNotNullParameter(clickPosition, "clickPosition");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_play_game");
        eventMapBuilderNewBuilder.appendParam("module_name", str);
        eventMapBuilderNewBuilder.appendParam("section_index", i);
        eventMapBuilderNewBuilder.appendParam("click_position", clickPosition);
        eventMapBuilderNewBuilder.appendParam("mp_id", str2);
        eventMapBuilderNewBuilder.appendParam("mp_name", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_module_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.game.mob.PadMiniGameMobHelper", "moduleClick", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
