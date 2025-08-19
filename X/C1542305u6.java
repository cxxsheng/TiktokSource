package X;

import com.bytedance.android.livesdk.config.LiveGestureConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import kotlin.Lazy;

/* renamed from: X.05u6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1542305u6 extends SSettingKey<LiveGestureConfig> {
    public static final C1542305u6 LIZ = new C1542305u6();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1542305u6() {
        super("live_gesture_config", "直播内流操作手势配置", LiveGestureConfig.LIZLLL.getValue(), LiveGestureConfig.LJ.getValue());
        Lazy<LiveGestureConfig> lazy = LiveGestureConfig.LIZLLL;
    }
}
