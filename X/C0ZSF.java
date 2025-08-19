package X;

import com.bytedance.android.live.base.FeedbackActionConfig;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0ZSF, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZSF extends SSettingKey<FeedbackActionConfig> {
    public static final C0ZSF LIZ = new C0ZSF();

    public C0ZSF() {
        super("feedback_positvie_negative_config", "反馈问卷自动进行", new FeedbackActionConfig(), new FeedbackActionConfig());
    }
}
