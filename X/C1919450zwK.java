package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.recuser.RecUserRefactorSettingsModel;

@SettingsKey("rec_user_refactor")
/* renamed from: X.0zwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919450zwK {

    @Group(isDefault = true)
    public static final RecUserRefactorSettingsModel LIZ = new RecUserRefactorSettingsModel(3, false, true);

    public static RecUserRefactorSettingsModel LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        RecUserRefactorSettingsModel recUserRefactorSettingsModel = LIZ;
        RecUserRefactorSettingsModel recUserRefactorSettingsModel2 = (RecUserRefactorSettingsModel) settingsManager.getValueSafely("rec_user_refactor", RecUserRefactorSettingsModel.class, recUserRefactorSettingsModel);
        if (recUserRefactorSettingsModel2 != null) {
            return recUserRefactorSettingsModel2;
        }
        return recUserRefactorSettingsModel;
    }
}
