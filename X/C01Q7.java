package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.browserecord.StyleConfig;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.mipush.sdk.Constants;

@SettingsKey("post_browse_record_style_enhance_settings")
/* renamed from: X.01Q7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Q7 {
    public static final StyleConfig LIZ;

    static {
        StyleConfig styleConfig = new StyleConfig(14, new Integer[]{100, Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT), 300, 400, Integer.valueOf(LivePhotoEditExperiments.DEFAULT), 600, 700, 800, 900, 1000, Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL), 3000, Integer.valueOf(ReportExperiment.REPORT_RANDOM_MAX), 5000, 10000, 50000, 100000, 500000, 1000000, 5000000, 10000000, 50000000});
        StyleConfig styleConfig2 = (StyleConfig) SettingsManager.getInstance().getValueSafely("post_browse_record_style_enhance_settings", StyleConfig.class, styleConfig);
        if (styleConfig2 != null) {
            styleConfig = styleConfig2;
        }
        LIZ = styleConfig;
    }
}
