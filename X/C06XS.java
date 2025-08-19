package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.06XS, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06XS extends SettingKey<Boolean> {
    public static final C06XS LIZ = new C06XS();

    /* JADX WARN: Illegal instructions before constructor call */
    public C06XS() {
        Boolean bool = Boolean.FALSE;
        super("live_ban_user_list_when_unlogin", "未登录情况下禁止打开观众榜单", bool, bool);
    }
}
