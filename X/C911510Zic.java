package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ai.LiveAIConfig;

/* renamed from: X.0Zic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C911510Zic extends SSettingKey<LiveAIConfig> {
    public static final C911510Zic LIZ = new C911510Zic();

    public C911510Zic() {
        super("live_ai_config", "Client AI配置", new LiveAIConfig(), new LiveAIConfig());
    }
}
