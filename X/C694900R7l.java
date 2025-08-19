package X;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.camera.PageCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureCamera;
import com.ss.android.ugc.aweme.services.composer.feature.camera.features.FeatureLivePhoto;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;

/* renamed from: X.0R7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694900R7l {
    public static final C694900R7l LIZ = new C694900R7l();

    public static boolean LIZ() {
        ISettingsItem settingItem;
        C2311801FUh c2311801FUhLIZIZ = C2311791FUg.LIZIZ();
        if (c2311801FUhLIZIZ != null && (settingItem = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.LivePhotoDefaultOpen)) != null) {
            return ((Boolean) ISettingsItem.DefaultImpls.getValue$default(settingItem, null, 1, null)).booleanValue();
        }
        return false;
    }

    public static void LIZLLL(boolean z) {
        ISettingsItem settingItem;
        C2311801FUh c2311801FUhLIZIZ = C2311791FUg.LIZIZ();
        if (c2311801FUhLIZIZ != null && (settingItem = c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.LivePhotoDefaultOpen)) != null) {
            ISettingsItem.DefaultImpls.saveValue$default(settingItem, Boolean.valueOf(z), null, 2, null);
        }
    }

    public static boolean LIZIZ(Creation creation) {
        FeatureConfig featureConfig;
        PageCamera pageCamera;
        FeatureCamera feature;
        FeatureLivePhoto livePhoto;
        Boolean rememberLast;
        if (creation != null && (featureConfig = creation.getFeatureConfig()) != null && (pageCamera = featureConfig.getPageCamera()) != null && (feature = pageCamera.getFeature()) != null && (livePhoto = feature.getLivePhoto()) != null && (rememberLast = livePhoto.getRememberLast()) != null) {
            return rememberLast.booleanValue();
        }
        return false;
    }

    public static boolean LIZJ(boolean z, boolean z2) {
        boolean fistStartValue;
        C1FUT c1fut;
        C2311801FUh c2311801FUhLIZIZ = C2311791FUg.LIZIZ();
        if (c2311801FUhLIZIZ != null && (c1fut = (C1FUT) c2311801FUhLIZIZ.getSettingItem(CameraSettingsKey.LivePhotoDefaultOpen)) != null) {
            fistStartValue = c1fut.getFistStartValue(z);
        } else {
            fistStartValue = false;
        }
        if (!fistStartValue || !ABManager.getInstance().getBooleanValue(true, "tool_record_live_photo_first_enter_auto_open", 31744, false)) {
            if (!LIZ()) {
                return false;
            }
            if (!ABManager.getInstance().getBooleanValue(true, "tool_record_live_photo_state_remember", 31744, false) && !z2) {
                return false;
            }
        }
        return true;
    }
}
