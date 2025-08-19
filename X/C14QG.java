package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.openplatform.settings.OpenPlatformAuthBackBean;

@SettingsKey("openplatform_auth_back_config")
/* renamed from: X.14QG, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14QG {

    @Group(isDefault = true, value = "默认配置")
    public static final OpenPlatformAuthBackBean LIZ = new OpenPlatformAuthBackBean(0, 0);

    public static boolean LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        OpenPlatformAuthBackBean openPlatformAuthBackBean = LIZ;
        OpenPlatformAuthBackBean openPlatformAuthBackBean2 = (OpenPlatformAuthBackBean) settingsManager.getValueSafely("openplatform_auth_back_config", OpenPlatformAuthBackBean.class, openPlatformAuthBackBean);
        if (openPlatformAuthBackBean2 != null) {
            openPlatformAuthBackBean = openPlatformAuthBackBean2;
        }
        Integer num = openPlatformAuthBackBean.getNative();
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }
}
