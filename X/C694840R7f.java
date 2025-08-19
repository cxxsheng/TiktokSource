package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.AdvancedCameraSetting;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import com.ss.android.ugc.aweme.shortvideo.record.TakePhotoMode;
import com.ss.android.ugc.aweme.utils.RecordSettingPanelOption;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("camera_settings_options")
/* renamed from: X.0R7f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694840R7f {

    @Group(isDefault = true, value = "录制页高级设置配置")
    public static final AdvancedCameraSetting[] LIZ;

    @JvmStatic
    public static final AdvancedCameraSetting[] LIZIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        AdvancedCameraSetting[] advancedCameraSettingArr = LIZ;
        AdvancedCameraSetting[] advancedCameraSettingArr2 = (AdvancedCameraSetting[]) settingsManager.getValueSafely("camera_settings_options", AdvancedCameraSetting[].class, advancedCameraSettingArr);
        if (advancedCameraSettingArr2 != null) {
            return advancedCameraSettingArr2;
        }
        return advancedCameraSettingArr;
    }

    static {
        AdvancedCameraSetting advancedCameraSetting = new AdvancedCameraSetting();
        advancedCameraSetting.setId("camera_change_ratio");
        advancedCameraSetting.setDesc(C680100QfF.LIZ(R.string.__res_0x7f117486));
        advancedCameraSetting.setDefault(Ratio.RATIO_9_TO_16.toString());
        AdvancedCameraSetting advancedCameraSetting2 = new AdvancedCameraSetting();
        advancedCameraSetting2.setId("maximum_shooting_time");
        advancedCameraSetting2.setDesc(C680100QfF.LIZ(R.string.__res_0x7f117492));
        advancedCameraSetting2.setDefault("15");
        AdvancedCameraSetting advancedCameraSetting3 = new AdvancedCameraSetting();
        advancedCameraSetting3.setId("take_photo_mode");
        advancedCameraSetting3.setDesc(C680100QfF.LIZ(R.string.__res_0x7f117498));
        advancedCameraSetting3.setDefault(TakePhotoMode.TAKE_PHOTO_FAST.toString());
        AdvancedCameraSetting advancedCameraSetting4 = new AdvancedCameraSetting();
        advancedCameraSetting4.setId("use_volume_keys_to_shoot");
        advancedCameraSetting4.setDesc(C680100QfF.LIZ(R.string.__res_0x7f117499));
        advancedCameraSetting4.setDefault("false");
        AdvancedCameraSetting advancedCameraSetting5 = new AdvancedCameraSetting();
        advancedCameraSetting5.setId("front_camera_mirror");
        advancedCameraSetting5.setDesc(C680100QfF.LIZ(R.string.__res_0x7f11748b));
        advancedCameraSetting5.setDefault("true");
        AdvancedCameraSetting advancedCameraSetting6 = new AdvancedCameraSetting();
        advancedCameraSetting6.setId("multi_lens_zoom");
        advancedCameraSetting6.setDesc(C680100QfF.LIZ(R.string.__res_0x7f117493));
        advancedCameraSetting6.setDefault("false");
        AdvancedCameraSetting advancedCameraSetting7 = new AdvancedCameraSetting();
        advancedCameraSetting7.setId("camera_grid");
        advancedCameraSetting7.setDesc(C680100QfF.LIZ(R.string.__res_0x7f117494));
        advancedCameraSetting7.setDefault("false");
        LIZ = new AdvancedCameraSetting[]{advancedCameraSetting, advancedCameraSetting2, advancedCameraSetting3, advancedCameraSetting4, advancedCameraSetting5, advancedCameraSetting6, advancedCameraSetting7};
    }

    @JvmStatic
    public static final AdvancedCameraSetting LIZ(RecordSettingPanelOption option) {
        AdvancedCameraSetting advancedCameraSetting;
        Intrinsics.checkNotNullParameter(option, "option");
        int i = 0;
        switch (C694850R7g.LIZ[option.ordinal()]) {
            case 1:
                AdvancedCameraSetting[] advancedCameraSettingArrLIZIZ = LIZIZ();
                int length = advancedCameraSettingArrLIZIZ.length;
                while (i < length) {
                    advancedCameraSetting = advancedCameraSettingArrLIZIZ[i];
                    if (!Intrinsics.areEqual(advancedCameraSetting.getId(), "use_volume_keys_to_shoot")) {
                        i++;
                    } else {
                        return advancedCameraSetting;
                    }
                }
                return null;
            case 2:
                AdvancedCameraSetting[] advancedCameraSettingArrLIZIZ2 = LIZIZ();
                int length2 = advancedCameraSettingArrLIZIZ2.length;
                while (i < length2) {
                    advancedCameraSetting = advancedCameraSettingArrLIZIZ2[i];
                    if (!Intrinsics.areEqual(advancedCameraSetting.getId(), "front_camera_mirror")) {
                        i++;
                    } else {
                        return advancedCameraSetting;
                    }
                }
                return null;
            case 3:
                AdvancedCameraSetting[] advancedCameraSettingArrLIZIZ3 = LIZIZ();
                int length3 = advancedCameraSettingArrLIZIZ3.length;
                while (i < length3) {
                    advancedCameraSetting = advancedCameraSettingArrLIZIZ3[i];
                    if (!Intrinsics.areEqual(advancedCameraSetting.getId(), "camera_grid")) {
                        i++;
                    } else {
                        return advancedCameraSetting;
                    }
                }
                return null;
            case 4:
                AdvancedCameraSetting[] advancedCameraSettingArrLIZIZ4 = LIZIZ();
                int length4 = advancedCameraSettingArrLIZIZ4.length;
                while (i < length4) {
                    advancedCameraSetting = advancedCameraSettingArrLIZIZ4[i];
                    if (!Intrinsics.areEqual(advancedCameraSetting.getId(), "camera_change_ratio")) {
                        i++;
                    } else {
                        return advancedCameraSetting;
                    }
                }
                return null;
            case 5:
                AdvancedCameraSetting[] advancedCameraSettingArrLIZIZ5 = LIZIZ();
                int length5 = advancedCameraSettingArrLIZIZ5.length;
                while (i < length5) {
                    advancedCameraSetting = advancedCameraSettingArrLIZIZ5[i];
                    if (!Intrinsics.areEqual(advancedCameraSetting.getId(), "maximum_shooting_time")) {
                        i++;
                    } else {
                        return advancedCameraSetting;
                    }
                }
                return null;
            case 6:
                AdvancedCameraSetting[] advancedCameraSettingArrLIZIZ6 = LIZIZ();
                int length6 = advancedCameraSettingArrLIZIZ6.length;
                while (i < length6) {
                    advancedCameraSetting = advancedCameraSettingArrLIZIZ6[i];
                    if (!Intrinsics.areEqual(advancedCameraSetting.getId(), "multi_lens_zoom")) {
                        i++;
                    } else {
                        return advancedCameraSetting;
                    }
                }
                return null;
            case 7:
                AdvancedCameraSetting[] advancedCameraSettingArrLIZIZ7 = LIZIZ();
                int length7 = advancedCameraSettingArrLIZIZ7.length;
                while (i < length7) {
                    advancedCameraSetting = advancedCameraSettingArrLIZIZ7[i];
                    if (!Intrinsics.areEqual(advancedCameraSetting.getId(), "take_photo_mode")) {
                        i++;
                    } else {
                        return advancedCameraSetting;
                    }
                }
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
