package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.06rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1781606rb extends SettingKey<Boolean> {
    public static final C1781606rb LIZ = new C1781606rb();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1781606rb() {
        Boolean bool = Boolean.FALSE;
        super("live_enable_follow_status_use_local_db", "关注状态发生错误时是否使用兜底IM数据库", bool, bool);
    }
}
