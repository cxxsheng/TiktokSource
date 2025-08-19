package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.recuser.config.RecommendType;
import com.ss.android.ugc.aweme.recuser.service.downgrade.RecUserDowngradeSettingsModel;

/* renamed from: X.01Xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C390701Xa {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(@RecommendType int i) {
        RecUserDowngradeSettingsModel recUserDowngradeSettingsModel = C390801Xb.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        RecUserDowngradeSettingsModel recUserDowngradeSettingsModel2 = C390801Xb.LIZ;
        RecUserDowngradeSettingsModel recUserDowngradeSettingsModel3 = (RecUserDowngradeSettingsModel) settingsManager.getValueSafely("rec_user_downgrade", RecUserDowngradeSettingsModel.class, recUserDowngradeSettingsModel2);
        if (recUserDowngradeSettingsModel3 != null) {
            recUserDowngradeSettingsModel2 = recUserDowngradeSettingsModel3;
        }
        if (recUserDowngradeSettingsModel2.isDowngradeAll()) {
            return true;
        }
        return recUserDowngradeSettingsModel2.getRecommendTypes().contains(Integer.valueOf(i));
    }
}
