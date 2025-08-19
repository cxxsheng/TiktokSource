package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.WindowFpsConfig;

/* renamed from: X.19oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21694519oa extends SSettingKey<WindowFpsConfig> {
    public static final C21694519oa LIZ = new C21694519oa();

    public C21694519oa() {
        super("live_base_window_fps_opt", "直播base window帧率优化", new WindowFpsConfig(), new WindowFpsConfig());
    }
}
