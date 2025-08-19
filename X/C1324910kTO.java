package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.experiment.VideoCutPageSettingData;

@SettingsKey("jianying_landing_page")
/* renamed from: X.0kTO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324910kTO {
    public static final String[] LIZ;

    @Group(isDefault = true, value = "默认数据")
    public static final VideoCutPageSettingData LIZIZ;

    public static String LIZIZ() {
        String videoCutVersion;
        VideoCutPageSettingData videoCutPageSettingDataLIZ = LIZ();
        if (videoCutPageSettingDataLIZ == null || (videoCutVersion = videoCutPageSettingDataLIZ.getVideoCutVersion()) == null) {
            return "100.0.0";
        }
        return videoCutVersion;
    }

    static {
        String[] strArr = {"6904952459471392007", "6908625446498323719", "6908626291562532110", "6908627221116685581", "6908635788473339149"};
        LIZ = strArr;
        LIZIZ = new VideoCutPageSettingData(strArr, "https://zlink.toutiao.com/Uxv5", "https://d.toutiao.com/JTHK", "100.0.0", "6904959288876322056");
    }

    public static VideoCutPageSettingData LIZ() {
        return (VideoCutPageSettingData) SettingsManager.getInstance().getValueSafely("jianying_landing_page", VideoCutPageSettingData.class, LIZIZ);
    }
}
