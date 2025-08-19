package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.PreConnectConfig;

/* renamed from: X.0AkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275690AkW extends SSettingKey<PreConnectConfig> {
    public static final C275690AkW LIZ = new C275690AkW();

    public C275690AkW() {
        super("live_preconnect_config", "内流预建联配置", new PreConnectConfig(), new PreConnectConfig());
    }
}
