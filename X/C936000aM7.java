package X;

import com.bytedance.android.live.core.privacy.av.api.PrivacyConfig;
import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0aM7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936000aM7 extends SSettingKey<PrivacyConfig> {
    public static final C936000aM7 LIZ = new C936000aM7();

    public C936000aM7() {
        super("live_audio_and_video_privacy_config", "音视频隐私开关", new PrivacyConfig(), new PrivacyConfig());
    }
}
