package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04M7, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04M7 extends SSettingKey<C04MG> {
    public static final C04M7 LIZ = new C04M7();

    public C04M7() {
        super("live_minimize_config", "直播挂起最小化配置", new C04MG(false, 5, true, 300), new C04MG(false, 5, true, 300));
    }
}
