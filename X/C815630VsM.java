package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;

@SettingsKey("listen_aweme_ui_config")
/* renamed from: X.0VsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815630VsM {
    public static final C815860Vsj LIZ = new C815860Vsj();

    public static C815860Vsj LIZ() {
        C815860Vsj c815860Vsj = (C815860Vsj) SettingsManager.getInstance().getValueSafely("listen_aweme_ui_config", C815860Vsj.class, null);
        if (c815860Vsj == null) {
            return LIZ;
        }
        return c815860Vsj;
    }

    public static String LIZIZ(String str) {
        if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return "播放列表";
        }
        String str2 = LIZ().LIZIZ().get(str);
        if (str2 == null && (str2 = LIZ().LIZIZ().get("default")) == null) {
            return "播放列表";
        }
        return str2;
    }
}
