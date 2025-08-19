package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaScene;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1AvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199171AvQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        String strLIZJ = C459410HtA.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCpuAbi(...)");
        if (!StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) "arm64-v8a", false, 2, (Object) null)) {
            return false;
        }
        new C459410HtA();
        if (!Intrinsics.areEqual("arm64-v8a", C459410HtA.LIZLLL())) {
            return false;
        }
        return true;
    }

    public static GuideUseLunaScene LIZ(GuideUseLunaScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        int intValue = ABManager.getInstance().getIntValue(true, "luna_diversion_small_package_v2_ab", 31744, 0);
        if (MusicABTest.createIMusicABTestbyMonsterPlugin(false).isLunaDownloadSmallPkgV2Opt()) {
            C2199801AwR c2199801AwR = GuideUseLunaScene.Companion;
            boolean zLIZIZ = LIZIZ();
            c2199801AwR.getClass();
            switch (C2196371Aqu.LIZ[scene.ordinal()]) {
                case 1:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.MUSIC_DETAIL_SMALL_PACKAGE_64_V2;
                    }
                    return GuideUseLunaScene.MUSIC_DETAIL_SMALL_PACKAGE_32_V2;
                case 2:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.COMMENT_TOP_BAR_SMALL_PACKAGE_64_V2;
                    }
                    return GuideUseLunaScene.COMMENT_TOP_BAR_SMALL_PACKAGE_32_V2;
                case 3:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.FEED_GUIDE_DIALOG_SMALL_PACKAGE_64_V2;
                    }
                    return GuideUseLunaScene.FEED_GUIDE_DIALOG_SMALL_PACKAGE_32_V2;
                case 4:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST_SMALL_PACKAGE_64_V2;
                    }
                    return GuideUseLunaScene.ANCHOR_DETAIL_PLAYLIST_FROM_PLAYLIST_SMALL_PACKAGE_32_V2;
                case 5:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.MINI_LUNA_PLAYER_DIVERSION_BOTTOM_BAR_SMALL_PACKAGE_64_V2;
                    }
                    return GuideUseLunaScene.MINI_LUNA_PLAYER_DIVERSION_BOTTOM_BAR_SMALL_PACKAGE_32_V2;
                case 6:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.PROFILE_BUTTON_GUIDE_DIALOG_SMALL_PACKAGE_64_V2;
                    }
                    return GuideUseLunaScene.PROFILE_BUTTON_GUIDE_DIALOG_SMALL_PACKAGE_32_V2;
                case 7:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.PROFILE_COLLECT_SMALL_PACKAGE_64_V2;
                    }
                    return GuideUseLunaScene.PROFILE_COLLECT_SMALL_PACKAGE_32_V2;
                case 8:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.AWEME_TREND_DETAIL_BTN_64_V2;
                    }
                    return GuideUseLunaScene.AWEME_TREND_DETAIL_BTN_32_V2;
                case 9:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.MINI_BAR_GUIDE_BTN_64_V2;
                    }
                    return GuideUseLunaScene.MINI_BAR_GUIDE_BTN_32_V2;
                case 10:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.MUSIC_CARD_DAILY_PLAYLIST_64_V2;
                    }
                    return GuideUseLunaScene.MUSIC_CARD_DAILY_PLAYLIST_32_V2;
                case 11:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.DY_LITE_EXCITATION_TASK_64;
                    }
                    return GuideUseLunaScene.DY_LITE_EXCITATION_TASK_32;
                case 12:
                    if (zLIZIZ) {
                        return GuideUseLunaScene.DY_LITE_EXCITATION_WITHOUT_COIN_TASK_64;
                    }
                    return GuideUseLunaScene.DY_LITE_EXCITATION_WITHOUT_COIN_TASK_32;
                default:
                    return C2199801AwR.LIZ(scene, zLIZIZ);
            }
        }
        if (intValue != 1) {
            return scene;
        }
        C2199801AwR c2199801AwR2 = GuideUseLunaScene.Companion;
        boolean zLIZIZ2 = LIZIZ();
        c2199801AwR2.getClass();
        return C2199801AwR.LIZ(scene, zLIZIZ2);
    }

    public static void LIZJ(GuideUseLunaScene guideUseLunaScene, C12X8 c12x8) {
        String channelName;
        if (guideUseLunaScene != null) {
            c12x8 = C12XE.LIZLLL(guideUseLunaScene);
        } else if (c12x8 == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (guideUseLunaScene == null || (channelName = guideUseLunaScene.getChannelName()) == null) {
            channelName = "";
        }
        eventMapBuilderNewBuilder.appendParam("channel", channelName);
        eventMapBuilderNewBuilder.appendParam("zlink_id", c12x8.LIZ);
        eventMapBuilderNewBuilder.appendParam("gd_label", c12x8.LIZIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("luna_small_package_ab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.utils.DiversionChannelUtil", "com.ss.android.ugc.aweme.utils.DiversionChannelUtil", "logDiversionInfo", "(Lcom/ss/android/ugc/aweme/dsp/luna/GuideUseLunaScene;Lcom/ss/android/ugc/aweme/dsp/luna/ZLinkParams;)V", "0");
    }
}
