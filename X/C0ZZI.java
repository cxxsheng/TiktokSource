package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.PlayerVrConfig;

/* renamed from: X.0ZZI, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZZI extends SSettingKey<PlayerVrConfig> {
    public static final C0ZZI LIZ = new C0ZZI();

    public C0ZZI() {
        super("live_player_vr_config", "播放器VR配置", new PlayerVrConfig(true, true, true, true, "", true, "", -1.0f), new PlayerVrConfig(true, true, true, true, "", true, "", -1.0f));
    }
}
