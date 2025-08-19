package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("search_synthesis_open_app_white_list")
/* renamed from: X.00oD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C231800oD {
    public static final String[] LIZ = (String[]) SettingsManager.getInstance().getValueSafely("search_synthesis_open_app_white_list", String[].class, new String[]{"alipays://platformapi/startApp", "weixin://", "mqqopensdkapi://", "pinduoduo://", "pddopen://"});
}
