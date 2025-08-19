package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.im.core.opt.SDKHttpConfigExperiment;
import com.bytedance.ies.im.core.opt.SDKRetryConfigExperiment;
import com.ss.android.ugc.aweme.dislike.contentpref.ContentPrefNoticeAb;
import com.ss.android.ugc.aweme.dislike.contentpref.ContentPrefNoticeConfig;
import com.ss.android.ugc.aweme.experiment.ABGsonParcelOptAB;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayConfig;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autoplay.experiment.AutoPlayExperiment;
import com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings;
import com.ss.android.ugc.aweme.feed.settings.TabLandSettingConfig;
import com.ss.android.ugc.aweme.homepage.experiment.DoubleColorBallAnimExpConfig;
import com.ss.android.ugc.aweme.homepage.experiment.DoubleColorBallAnimExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCommonMonitorConfig;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImCommonMonitorSampleRate;
import com.ss.android.ugc.aweme.im.sdk.module.digg.DiggEmojiConfigStruct;
import com.ss.android.ugc.aweme.im.sdk.username.IMUserNameUseSettings;
import com.ss.android.ugc.aweme.im.sdk.username.ImMonitorUserNameModel;
import com.ss.android.ugc.aweme.image.experiment.ABReplaceImageHost;
import com.ss.android.ugc.aweme.image.experiment.ReplaceImageHostConfig;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSettingEntity;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import com.ss.android.ugc.aweme.utils.gecko.GeckoAIExperiment;
import com.ss.android.ugc.aweme.utils.gecko.GeckoExperiments;
import com.ss.android.ugc.aweme.utils.gecko.GeckoExperimentsType;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;

/* renamed from: X.14ta, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20451514ta {
    @JvmStatic
    public static final void LIZ() {
        Pair pair;
        Pair pair2;
        Pair pair3;
        Pair pair4;
        Pair pair5;
        Pair pair6;
        Pair pair7;
        Pair pair8;
        Pair pair9;
        Pair pair10;
        if (!ABGsonParcelOptAB.LIZ()) {
            return;
        }
        C887703Se c887703Se = IABParcelWrapperService.LIZ;
        ABManager aBManager = ABManager.getInstance();
        DoubleColorBallAnimExpConfig doubleColorBallAnimExpConfig = DoubleColorBallAnimExperiment.LIZIZ;
        Object valueSafely = aBManager.getValueSafely(true, "dux_double_color_ball_new_style_v2", 31744, DoubleColorBallAnimExpConfig.class, doubleColorBallAnimExpConfig);
        DoubleColorBallAnimExperiment.LIZ.getClass();
        if (valueSafely != null && doubleColorBallAnimExpConfig == valueSafely) {
            pair = new Pair(Boolean.TRUE, valueSafely);
        } else {
            pair = new Pair(Boolean.FALSE, valueSafely);
        }
        c887703Se.getClass();
        C887703Se.LIZ().LIZJ(DoubleColorBallAnimExperiment.class, DoubleColorBallAnimExpConfig.class, pair.getSecond(), ((Boolean) pair.getFirst()).booleanValue());
        Object valueSafely2 = ABManager.getInstance().getValueSafely(true, "feed_auto_play_config", 31744, AutoPlayConfig.class, AutoPlayExperiment.LIZJ);
        AutoPlayExperiment.LIZ.getClass();
        AutoPlayConfig autoPlayConfig = AutoPlayExperiment.LIZIZ;
        if (valueSafely2 != null && autoPlayConfig == valueSafely2) {
            pair2 = new Pair(Boolean.TRUE, valueSafely2);
        } else {
            pair2 = new Pair(Boolean.FALSE, valueSafely2);
        }
        C887703Se.LIZ().LIZJ(AutoPlayExperiment.class, AutoPlayConfig.class, pair2.getSecond(), ((Boolean) pair2.getFirst()).booleanValue());
        SettingsManager settingsManager = SettingsManager.getInstance();
        TabLandSettingConfig tabLandSettingConfig = TabLandGuideSettings.LIZIZ;
        Object valueSafely3 = settingsManager.getValueSafely("tabland_guide_setting_config", TabLandSettingConfig.class, tabLandSettingConfig);
        TabLandGuideSettings.LIZ.getClass();
        if (valueSafely3 != null && tabLandSettingConfig == valueSafely3) {
            pair3 = new Pair(Boolean.TRUE, valueSafely3);
        } else {
            pair3 = new Pair(Boolean.FALSE, valueSafely3);
        }
        C887703Se.LIZ().LIZJ(TabLandGuideSettings.class, TabLandSettingConfig.class, pair3.getSecond(), ((Boolean) pair3.getFirst()).booleanValue());
        Boolean bool = Boolean.FALSE;
        SettingsManager settingsManager2 = SettingsManager.getInstance();
        PoiVideoSetting poiVideoSetting = PoiVideoSetting.LIZ;
        Pair pair11 = new Pair(bool, settingsManager2.getValueSafely("poi_video_settings", PoiVideoSettingEntity.class, null));
        C887703Se.LIZ().LIZJ(PoiVideoSetting.class, PoiVideoSettingEntity.class, pair11.getSecond(), ((Boolean) pair11.getFirst()).booleanValue());
        ABManager aBManager2 = ABManager.getInstance();
        GeckoAIExperiment.GeckoAIExperimentType geckoAIExperimentType = InterfaceC399880FfL.LIZ;
        Object valueSafely4 = aBManager2.getValueSafely(true, "gecko_user_access_on_demand", 31744, GeckoAIExperiment.GeckoAIExperimentType.class, geckoAIExperimentType);
        if (valueSafely4 != null && geckoAIExperimentType == valueSafely4) {
            pair4 = new Pair(Boolean.TRUE, valueSafely4);
        } else {
            pair4 = new Pair(bool, valueSafely4);
        }
        C887703Se.LIZ().LIZJ(InterfaceC399880FfL.class, GeckoAIExperiment.GeckoAIExperimentType.class, pair4.getSecond(), ((Boolean) pair4.getFirst()).booleanValue());
        SettingsManager settingsManager3 = SettingsManager.getInstance();
        DiggEmojiConfigStruct diggEmojiConfigStruct = C1731720v3X.LIZIZ;
        Object valueSafely5 = settingsManager3.getValueSafely("msg_emoji_config", DiggEmojiConfigStruct.class, diggEmojiConfigStruct);
        C1731720v3X.LIZ.getClass();
        if (valueSafely5 != null && diggEmojiConfigStruct == valueSafely5) {
            pair5 = new Pair(Boolean.TRUE, valueSafely5);
        } else {
            pair5 = new Pair(bool, valueSafely5);
        }
        C887703Se.LIZ().LIZJ(C1731720v3X.class, DiggEmojiConfigStruct.class, pair5.getSecond(), ((Boolean) pair5.getFirst()).booleanValue());
        SettingsManager settingsManager4 = SettingsManager.getInstance();
        ImCommonMonitorConfig imCommonMonitorConfig = ImCommonMonitorSampleRate.LIZIZ;
        Object valueSafely6 = settingsManager4.getValueSafely("im_common_monitor_config", ImCommonMonitorConfig.class, imCommonMonitorConfig);
        ImCommonMonitorSampleRate.LIZ.getClass();
        if (valueSafely6 != null && imCommonMonitorConfig == valueSafely6) {
            pair6 = new Pair(Boolean.TRUE, valueSafely6);
        } else {
            pair6 = new Pair(bool, valueSafely6);
        }
        C887703Se.LIZ().LIZJ(ImCommonMonitorSampleRate.class, ImCommonMonitorConfig.class, pair6.getSecond(), ((Boolean) pair6.getFirst()).booleanValue());
        SettingsManager settingsManager5 = SettingsManager.getInstance();
        IMUserNameUseSettings iMUserNameUseSettings = IMUserNameUseSettings.LIZ;
        Pair pair12 = new Pair(bool, settingsManager5.getValueSafely("im_monitor_user_name", ImMonitorUserNameModel.class, null));
        C887703Se.LIZ().LIZJ(IMUserNameUseSettings.class, ImMonitorUserNameModel.class, pair12.getSecond(), ((Boolean) pair12.getFirst()).booleanValue());
        ABManager aBManager3 = ABManager.getInstance();
        ContentPrefNoticeConfig contentPrefNoticeConfig = ContentPrefNoticeAb.LIZIZ;
        Object valueSafely7 = aBManager3.getValueSafely(true, "content_pref_notice_config", 31744, ContentPrefNoticeConfig.class, contentPrefNoticeConfig);
        ContentPrefNoticeAb.LIZ.getClass();
        if (valueSafely7 != null && contentPrefNoticeConfig == valueSafely7) {
            pair7 = new Pair(Boolean.TRUE, valueSafely7);
        } else {
            pair7 = new Pair(bool, valueSafely7);
        }
        C887703Se.LIZ().LIZJ(ContentPrefNoticeAb.class, ContentPrefNoticeConfig.class, pair7.getSecond(), ((Boolean) pair7.getFirst()).booleanValue());
        ABManager aBManager4 = ABManager.getInstance();
        ReplaceImageHostConfig replaceImageHostConfig = ABReplaceImageHost.LIZIZ;
        Object valueSafely8 = aBManager4.getValueSafely(true, "replace_image_host", 31744, ReplaceImageHostConfig.class, replaceImageHostConfig);
        ABReplaceImageHost.LIZ.getClass();
        if (valueSafely8 != null && replaceImageHostConfig == valueSafely8) {
            pair8 = new Pair(Boolean.TRUE, valueSafely8);
        } else {
            pair8 = new Pair(bool, valueSafely8);
        }
        C887703Se.LIZ().LIZJ(ABReplaceImageHost.class, ReplaceImageHostConfig.class, pair8.getSecond(), ((Boolean) pair8.getFirst()).booleanValue());
        Object valueSafely9 = ABManager.getInstance().getValueSafely(true, "gecko_user_access_on_demand", 31744, GeckoAIExperiment.GeckoAIExperimentType.class, geckoAIExperimentType);
        if (valueSafely9 != null && geckoAIExperimentType == valueSafely9) {
            pair9 = new Pair(Boolean.TRUE, valueSafely9);
        } else {
            pair9 = new Pair(bool, valueSafely9);
        }
        C887703Se.LIZ().LIZJ(InterfaceC399880FfL.class, GeckoAIExperiment.GeckoAIExperimentType.class, pair9.getSecond(), ((Boolean) pair9.getFirst()).booleanValue());
        ABManager aBManager5 = ABManager.getInstance();
        GeckoExperimentsType geckoExperimentsType = GeckoExperiments.LIZIZ;
        Object valueSafely10 = aBManager5.getValueSafely(true, "gecko_experiments", 31744, GeckoExperimentsType.class, geckoExperimentsType);
        GeckoExperiments.LIZ.getClass();
        if (valueSafely10 != null && geckoExperimentsType == valueSafely10) {
            pair10 = new Pair(Boolean.TRUE, valueSafely10);
        } else {
            pair10 = new Pair(bool, valueSafely10);
        }
        C887703Se.LIZ().LIZJ(GeckoExperiments.class, GeckoExperimentsType.class, pair10.getSecond(), ((Boolean) pair10.getFirst()).booleanValue());
        SDKHttpConfigExperiment.update();
        SDKRetryConfigExperiment.update();
        C887703Se.LIZ().update();
    }
}
