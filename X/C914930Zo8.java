package X;

import com.bytedance.android.livesdk.config.OtherwiseKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ThenKt;

/* renamed from: X.0Zo8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914930Zo8 extends SSettingKey<C1GKH> {
    public static final C914930Zo8 LIZ = new C914930Zo8();

    public C914930Zo8() {
        super("live_logsdk_config", (Class<C1GKH>) C1GKH.class, "日志sdk开关配置", (C1GKH) OtherwiseKt.otherwise(ThenKt.then(Boolean.FALSE, C1GKH.LJFF()), new C1GKH()), C1GKH.LJ());
    }
}
