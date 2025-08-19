package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.GameOpenPanelContentAdapterConfig;

/* renamed from: X.1HHA, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HHA extends SSettingKey<GameOpenPanelContentAdapterConfig> {
    public static final C1HHA LIZ = new C1HHA();

    public C1HHA() {
        super("live_gcm_open_panel_content_adapter", "游戏直播面板展开画面自适应配置", new GameOpenPanelContentAdapterConfig(), new GameOpenPanelContentAdapterConfig());
    }
}
