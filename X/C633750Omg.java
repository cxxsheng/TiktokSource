package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0Omg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C633750Omg extends SSettingKey<Boolean> {
    public static final C633750Omg LIZ = new C633750Omg();

    /* JADX WARN: Illegal instructions before constructor call */
    public C633750Omg() {
        Boolean bool = Boolean.FALSE;
        super("live_prefetch_avoid_thread_switching", "避免 prefetch 回调线程切换", bool, bool);
    }
}
