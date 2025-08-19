package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.0mno, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1414450mno extends SettingKey<Boolean> {
    public static final C1414450mno LIZ = new C1414450mno();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1414450mno() {
        Boolean bool = Boolean.TRUE;
        super("live_announce_red_package_opt", "宠粉红包与预告结合的端上兜底开关，开关关闭后会无视 server 下发将所有端上改动进行回滚", bool, bool);
    }
}
