package X;

import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;

/* renamed from: X.0Fpn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406360Fpn extends SettingKey<C403880Fln> {
    public static final C406360Fpn LIZ = new C406360Fpn();

    public C406360Fpn() {
        super("live_gamecp_omni_cooperation_config", "全渠配置", new C403880Fln(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT), new C403880Fln(true, ImSdkSlowDbOpCostLimitSettings.DEFAULT));
    }
}
