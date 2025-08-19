package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0Aka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C275730Aka extends SSettingKey<C275960Akx> {
    public static final C275730Aka LIZ = new C275730Aka();

    public C275730Aka() {
        super("live_audio_fader_opt_config", "直播音频淡入淡出实验配置", new C275960Akx(false, 0.0f, 1.0f, 400, false, "default"), new C275960Akx(false, 0.0f, 1.0f, 400, false, "default"));
    }
}
