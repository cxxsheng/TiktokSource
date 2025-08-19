package X;

import com.bytedance.android.live.commonui.LIVE_SCROLL_SWITCH_CONFIG;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LIVE_AUDIENCE_DEVICE_OVERALL_SCORE;
import com.bytedance.android.live.core.setting.LIVE_COMPONENT_STRATEGY_DETAIL;
import com.bytedance.android.live.core.setting.LIVE_DESCRIPTOR_LOAD_CONFIG;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.livesdk.LIVE_PLAYER_VIEW_LAYOUT_CONFIG;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_PERFTOOL_SETTING;
import com.bytedance.android.livesdk.config.FASTMATCH_OPTIMIZE_V2_ENABLE;
import com.bytedance.android.livesdk.config.INTERACT_REQUEST_MONITOR_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_ANIMATION_CENTER_CONTROLLER;
import com.bytedance.android.livesdk.config.LIVE_FEED_DRAWER_INTER_KEY;
import com.bytedance.android.livesdk.config.LIVE_FINISH_AUTO_PAGE_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_LINKMIC_DYNAMIC_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_SMOOTH_ENTER_ROOM;
import com.bytedance.android.livesdk.config.LIVE_WELFARE_CONFIG;
import com.bytedance.android.livesdk.config.LIVE_WORMHOLE_CONFIG;
import com.bytedance.android.livesdk.config.LiveSettingUnloginSceneGuide;
import com.bytedance.android.livesdk.config.SCHEMA_ENTRY;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.setting.SlowFuncOpt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Zo4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914890Zo4 {
    public static void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadLaunchSetting  cache = ");
        sb.append(SlowFuncOpt.isEnableSettingPreload());
        ALogger.i("LiveSettingPreloadUtils", StringBuilderCache.release(sb));
        InterfaceC917980Zt3.LIZ.getValue();
        C278180AoX.LIZ.getValue();
        C910490Zgy.LIZ.getValue();
        LIVE_AUDIENCE_DEVICE_OVERALL_SCORE.INSTANCE.getValue();
        C277960AoB.LIZ.getValue();
        LiveInfraSettingKeys.PLAYER_MODULARIZATION_CONFIG.getValue();
        LiveInfraSettingKeys.LIVE_PLAYER_OPTIMIZE_CONFIG.getValue();
        LiveInfraSettingKeys.LIVE_PLAYER_EXTRA_RENDER_CONFIG.getValue();
        C277980AoD.LIZ.getValue();
        LiveConfigSettingKeysCollection$LIVE_PERFTOOL_SETTING.INSTANCE.getValue();
        LIVE_PLAYER_VIEW_LAYOUT_CONFIG.INSTANCE.getValue();
        LiveInfraSettingKeys.LIVE_WIDGET_MONITOR_CONFIG.getValue();
        LIVE_PLAYER_SMOOTH_ENTER_ROOM.INSTANCE.getValue();
        C0ZN2.LIZ.getValue();
        FASTMATCH_OPTIMIZE_V2_ENABLE.INSTANCE.getValue();
        C914900Zo5 c914900Zo5 = C914900Zo5.LIZ;
        c914900Zo5.getValue();
        C915000ZoF.LIZ.getValue();
        LIVE_ANIMATION_CENTER_CONTROLLER.INSTANCE.getValue();
        C917970Zt2.LJIIIIZZ.getValue();
        LiveInfraSettingKeys.LIVE_LAYER_FRAMEWORK_OPT.getValue();
        LiveInfraSettingKeys.LIVE_PLAYER_APPLOG_CONFIG.getValue();
        c914900Zo5.getValue();
        C914980ZoD.LIZ.getValue();
        C914960ZoB.LIZ.getValue();
        C1646530sq8.LIZ.getValue();
        C277920Ao7.LIZ.getValue();
        C1697906e6.LIZ.getValue();
        LiveSettingUnloginSceneGuide.INSTANCE.getValue();
        LIVE_LINKMIC_DYNAMIC_CONFIG.INSTANCE.getValue();
        C1697806e5.LIZ.getValue();
        C918000Zt5.LIZ.getValue();
        C914920Zo7.LIZ.getValue();
        LiveInfraSettingKeys.LIVE_WIDGET_FRAMEWORK_OPT.getValue();
        C277940Ao9.LIZ.getValue();
        C914940Zo9.LIZ.getValue();
        LIVE_FEED_DRAWER_INTER_KEY.INSTANCE.getValue();
        LiveInfraSettingKeys.LIVE_SDK_FAST_OPEN_DISABLE.getValue();
        LIVE_WELFARE_CONFIG.INSTANCE.getValue();
        C07HV.LIZ.getValue();
        C277900Ao5.LIZ.getValue();
        LIVE_MULTI_SCENE_PLAY_MODE_FROM_ENTER_INFO.INSTANCE.getValue();
        LIVE_FINISH_AUTO_PAGE_CONFIG.INSTANCE.getValue();
        LIVE_WORMHOLE_CONFIG.INSTANCE.getValue();
        LIVE_SCROLL_SWITCH_CONFIG.INSTANCE.getValue();
    }

    @JvmStatic
    public static final void LIZIZ() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (SlowFuncOpt.isEnableSettingOpt()) {
                LIZ();
            }
            LIVE_COMPONENT_STRATEGY_DETAIL.INSTANCE.getValue();
            C21202317rO.LIZ.getValue();
            C917970Zt2.LJI.getValue();
            C465001kj.LIZ.getValue();
            new SSettingKey<C19611211hL>() { // from class: X.0sqH
                {
                    new C19611211hL();
                    new C19611211hL();
                }
            }.getValue();
            C935500aLJ.LIZ.getValue();
            C908210ZdI.LIZ.getValue();
            C911510Zic.LIZ.getValue();
            C914760Znr.LIZ.getValue();
            C936000aM7.LIZ.getValue();
            C273750AhO.LIZ.getValue();
            C19784212Mb.LIZ.getValue();
            C1135404Pl.LIZ.getValue();
            SCHEMA_ENTRY.INSTANCE.getValue();
            LiveInfraSettingKeys.LIVE_PLAYER_MONITOR_LOG.getValue();
            C919040Zul.LIZ.getValue();
            LiveInfraSettingKeys.PLAYER_CONFIG.getValue();
            C277940Ao9.LIZ.getValue();
            C914950ZoA.LIZ.getValue();
            LiveInfraSettingKeys.LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.getValue();
            C708602iv.LIZ.getValue();
            INTERACT_REQUEST_MONITOR_CONFIG.INSTANCE.getValue();
            C935970aM4.LIZ.getValue();
            C914930Zo8.LIZ.getValue();
            LiveInfraSettingKeys.PLAYER_SPM_LOGGER.getValue();
            C917970Zt2.LIZ.getValue();
            C907840Zch.LIZ.getValue();
            C0ZZI.LIZ.getValue();
            LiveInfraSettingKeys.LIVE_PLAYER_BLACK_SCREEN_MONITOR_CONFIG.getValue();
            C284470Ayg.LJFF();
            C935570aLQ.LIZ.getValue();
            LIVE_DESCRIPTOR_LOAD_CONFIG.INSTANCE.getValue();
            C279700Aqz.LIZ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preloadSetting cost = ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            ALogger.i("LiveSettingPreloadUtils", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.set.liv694", "preset", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
