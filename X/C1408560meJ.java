package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0meJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408560meJ extends SSettingKey<Boolean> {
    public static final C1408560meJ LIZ = new C1408560meJ();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1408560meJ() {
        Boolean bool = Boolean.TRUE;
        super("live_avoid_npe_when_sdk_not_ready_on_restore", "规避恢复场景下，sdk未初始化完成时，使用 userapi npe的问题", bool, bool);
    }
}
