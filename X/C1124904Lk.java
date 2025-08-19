package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04Lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1124904Lk extends SSettingKey<Boolean> {
    public static final C1124904Lk LIZ = new C1124904Lk();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1124904Lk() {
        Boolean bool = Boolean.TRUE;
        super("fix_destroy_live_play_heap_leak_opt", "解决退房拦截造成的泄漏问题", bool, bool, true);
    }
}
