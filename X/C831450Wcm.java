package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.controller.PadGameSkyLightController;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSLGameShowOrClick;
import com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightOpenMethod;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wcm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C831450Wcm {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_game");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightMobHelper", "mobSkyLightClose", "()V", "0");
    }

    public static void LIZJ(PadGameSkyLightOpenMethod openType) {
        String str;
        Intrinsics.checkNotNullParameter(openType, "openType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_pad_game");
        int i = C0ULG.LIZ[openType.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str = "auto_show";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str = "manual_click";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        Lazy lazy = PadGameSkyLightController.LIZ;
        eventMapBuilderNewBuilder.appendParam("recent_cell_num", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_open", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightMobHelper", "mobSkyLightOpen", "(Lcom/ss/android/ugc/aweme/pad_impl/channel/game/skylight/mob/PadGameSkyLightOpenMethod;)V", "0");
    }

    public static void LIZ(PadGameSLGameShowOrClick interact, String str, String str2) {
        String str3;
        Intrinsics.checkNotNullParameter(interact, "interact");
        int i = C0ULG.LIZIZ[interact.ordinal()];
        if (i != 1) {
            if (i == 2) {
                str3 = "mp_show";
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            str3 = "mp_click";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_game");
        eventMapBuilderNewBuilder.appendParam("mp_id", str);
        eventMapBuilderNewBuilder.appendParam("mp_name", str2);
        eventMapBuilderNewBuilder.appendParam("launch_from", "homepage_pad_game");
        eventMapBuilderNewBuilder.appendParam("location", "game_area");
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "21047");
        eventMapBuilderNewBuilder.appendParam("mp_gid", "");
        eventMapBuilderNewBuilder.appendParam("group_id", "");
        eventMapBuilderNewBuilder.appendParam("if_dou", 0);
        eventMapBuilderNewBuilder.appendParam("ad_id", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str3, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightMobHelper", "com.ss.android.ugc.aweme.pad_impl.channel.game.skylight.mob.PadGameSkyLightMobHelper", "mobMPShowOrClick", "(Lcom/ss/android/ugc/aweme/pad_impl/channel/game/skylight/mob/PadGameSLGameShowOrClick;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
