package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.0QIs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672350QIs extends SSettingKey<Boolean> {
    public static final C672350QIs LIZ = new C672350QIs();

    /* JADX WARN: Illegal instructions before constructor call */
    public C672350QIs() {
        Boolean bool = Boolean.FALSE;
        super("live_broadcast_enable_work_thread_high_priority", "开播采集渲染线程优先级提升", bool, bool, true);
    }
}
