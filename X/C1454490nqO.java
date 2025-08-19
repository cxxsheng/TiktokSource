package X;

import com.bytedance.android.livesdk.chatroom.model.AnchorApmMonitorConfig;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0nqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454490nqO extends SSettingKey<AnchorApmMonitorConfig> {
    public static final C1454490nqO LIZ = new C1454490nqO();

    public C1454490nqO() {
        super("live_anchor_apm_level_config", "主播性能状态组件阈值", new AnchorApmMonitorConfig(), new AnchorApmMonitorConfig());
    }
}
