package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.experiment.PrivacyFavoriteSettingModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Kd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C357201Kd {
    public static final String LIZ;

    static {
        String string;
        Integer privacyFavoriteIntervalDays;
        Integer privacyFavoriteMaxShowTimes;
        PrivacyFavoriteSettingModel privacyFavoriteSettingModelLIZ = C3140013n.LIZ();
        if (privacyFavoriteSettingModelLIZ != null && (privacyFavoriteMaxShowTimes = privacyFavoriteSettingModelLIZ.getPrivacyFavoriteMaxShowTimes()) != null) {
            privacyFavoriteMaxShowTimes.intValue();
        }
        PrivacyFavoriteSettingModel privacyFavoriteSettingModelLIZ2 = C3140013n.LIZ();
        if (privacyFavoriteSettingModelLIZ2 != null && (privacyFavoriteIntervalDays = privacyFavoriteSettingModelLIZ2.getPrivacyFavoriteIntervalDays()) != null) {
            privacyFavoriteIntervalDays.intValue();
        }
        PrivacyFavoriteSettingModel privacyFavoriteSettingModelLIZ3 = C3140013n.LIZ();
        if (privacyFavoriteSettingModelLIZ3 == null || (string = privacyFavoriteSettingModelLIZ3.getPrivacyFavoriteStyleA2Text()) == null) {
            string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11701c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        LIZ = string;
    }
}
