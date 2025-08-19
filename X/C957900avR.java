package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.0avR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957900avR extends SettingKey<Boolean> {
    public static final C957900avR LIZ = new C957900avR();

    /* JADX WARN: Illegal instructions before constructor call */
    public C957900avR() {
        Boolean bool = Boolean.TRUE;
        super("live_enable_follow_status_write_back", "从IM数据库查询之后，是否把关注状态写回数据源", bool, bool);
    }
}
