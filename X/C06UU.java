package X;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.FirstScreenOptConfig;

/* renamed from: X.06UU, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06UU extends SSettingKey<FirstScreenOptConfig> {
    public static final C06UU LIZ = new C06UU();

    public C06UU() {
        super("live_first_screen_opt", "首屏组件加载优化", new FirstScreenOptConfig(), new FirstScreenOptConfig());
    }
}
