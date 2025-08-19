package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.LiveMatchMessageDegradeConfig;

/* renamed from: X.0rso, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609750rso extends SettingKey<LiveMatchMessageDegradeConfig> {
    public static final C1609750rso LIZ = new C1609750rso();

    public C1609750rso() {
        super("live_match_message_config", "节目聚合、对抗消息降级配置", new LiveMatchMessageDegradeConfig(), new LiveMatchMessageDegradeConfig());
    }
}
