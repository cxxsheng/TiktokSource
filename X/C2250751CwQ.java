package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.openplatform.settings.OpenPlatformShareGroupBean;

@SettingsKey("openplatform_join_group_config")
/* renamed from: X.1CwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250751CwQ {

    @Group(isDefault = true, value = "默认配置")
    public static final OpenPlatformShareGroupBean LIZ = new OpenPlatformShareGroupBean("/social/page/social_stable/pages/fan_group/index.html?disableBounces=1&hide_nav_bar=1&hide_loading=1&enter_from=dy_open&enter_method=click_inner_dy_open", "fe.amemv.com");

    public static String LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        OpenPlatformShareGroupBean openPlatformShareGroupBean = LIZ;
        OpenPlatformShareGroupBean openPlatformShareGroupBean2 = (OpenPlatformShareGroupBean) settingsManager.getValueSafely("openplatform_join_group_config", OpenPlatformShareGroupBean.class, openPlatformShareGroupBean);
        if (openPlatformShareGroupBean2 != null) {
            openPlatformShareGroupBean = openPlatformShareGroupBean2;
        }
        String fanGroupUrlHost = openPlatformShareGroupBean.getFanGroupUrlHost();
        if (fanGroupUrlHost == null) {
            return "fe.amemv.com";
        }
        return fanGroupUrlHost;
    }

    public static String LIZIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        OpenPlatformShareGroupBean openPlatformShareGroupBean = LIZ;
        OpenPlatformShareGroupBean openPlatformShareGroupBean2 = (OpenPlatformShareGroupBean) settingsManager.getValueSafely("openplatform_join_group_config", OpenPlatformShareGroupBean.class, openPlatformShareGroupBean);
        if (openPlatformShareGroupBean2 != null) {
            openPlatformShareGroupBean = openPlatformShareGroupBean2;
        }
        String fanGroupUrlPath = openPlatformShareGroupBean.getFanGroupUrlPath();
        if (fanGroupUrlPath == null) {
            return "/social/page/social_stable/pages/fan_group/index.html?disableBounces=1&hide_nav_bar=1&hide_loading=1&enter_from=dy_open&enter_method=click_inner_dy_open";
        }
        return fanGroupUrlPath;
    }
}
