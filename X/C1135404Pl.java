package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.PlayerInnerDrawerConfig;

/* renamed from: X.04Pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1135404Pl extends SSettingKey<PlayerInnerDrawerConfig> {
    public static final C1135404Pl LIZ = new C1135404Pl();

    public C1135404Pl() {
        super("live_inner_draw_player_config", "内流播放器配置", new PlayerInnerDrawerConfig(true, true, 300L, true, true, true, true, false, true, true, true, true, true, true, true, true, -1, false, false, true, false, true, true), new PlayerInnerDrawerConfig(true, true, 300L, true, true, true, true, false, true, true, true, true, true, true, true, true, -1, false, false, true, false, true, true));
    }
}
