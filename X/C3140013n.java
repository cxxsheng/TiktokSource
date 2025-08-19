package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.profile.experiment.PrivacyFavoriteSettingModel;
import kotlin.jvm.JvmStatic;

@SettingsKey("privacy_favorite_config")
/* renamed from: X.013n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3140013n {

    @Group
    public static PrivacyFavoriteSettingModel LIZ;

    @JvmStatic
    public static final PrivacyFavoriteSettingModel LIZ() {
        if (LIZ == null) {
            LIZ = (PrivacyFavoriteSettingModel) SettingsManager.getInstance().getValueSafely("privacy_favorite_config", PrivacyFavoriteSettingModel.class, LIZ);
        }
        return LIZ;
    }
}
