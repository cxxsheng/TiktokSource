package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;

/* renamed from: X.11S6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11S6 extends SettingKey<C11S9> {
    public static final C11S6 LIZ = new C11S6();

    public C11S6() {
        super("live_gamecp_download_pause_config", "暂停挽回弹窗配置", new C11S9(0, 0, 0, true, 8.5f, ImSdkSlowDbOpCostLimitSettings.DEFAULT, false, 500L, false, 1500L), new C11S9(0, 0, 0, true, 8.5f, ImSdkSlowDbOpCostLimitSettings.DEFAULT, false, 500L, false, 1500L));
    }
}
