package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.06ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1781506ra extends SSettingKey<Boolean> {
    public static final C1781506ra LIZ = new C1781506ra();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1781506ra() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_follow_status_use_local_db", "关注状态发生错误时是否使用兜底IM数据库", bool, bool);
    }
}
