package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ai.LiveAIOptConfig;

/* renamed from: X.0Zjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912260Zjp extends SSettingKey<LiveAIOptConfig> {
    public static final C912260Zjp LIZ = new C912260Zjp();

    public C912260Zjp() {
        super("live_ai_opt_config", "Client AI优化配置", new LiveAIOptConfig(), new LiveAIOptConfig());
    }
}
