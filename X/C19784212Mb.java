package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.model.NetworkApmSetting;

/* renamed from: X.12Mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19784212Mb extends SSettingKey<NetworkApmSetting> {
    public static final C19784212Mb LIZ = new C19784212Mb();

    public C19784212Mb() {
        super("live_network_apm_config", (Class<NetworkApmSetting>) NetworkApmSetting.class, "网络APM开关配置", new NetworkApmSetting(), new NetworkApmSetting());
    }
}
