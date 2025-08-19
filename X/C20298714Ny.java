package X;

import com.ss.android.ugc.aweme.services.AwemeSettingsMainServiceAwemeSettingsMainServiceImpl;
import com.ss.android.ugc.aweme.setting.SettingManager;
import com.ss.android.ugc.aweme.setting.model.AwemeSettings;

/* renamed from: X.14Ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public class C20298714Ny implements SettingManager.SetSettingCallback {
    @Override // com.ss.android.ugc.aweme.setting.SettingManager.SetSettingCallback
    public void setServerSetting(AwemeSettings awemeSettings) {
        AwemeSettingsMainServiceAwemeSettingsMainServiceImpl.createAwemeSettingsMainServicebyMonsterPlugin(false).updateSettings(awemeSettings);
    }
}
