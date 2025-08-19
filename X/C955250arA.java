package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.0arA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C955250arA extends SettingKey<Boolean> {
    public static final C955250arA LIZ = new C955250arA();

    /* JADX WARN: Illegal instructions before constructor call */
    public C955250arA() {
        Boolean bool = Boolean.TRUE;
        super("live_my_live_all_use_new_layout", "true - 如果用户命中了我的直播实验，所有视角都用新布局; false - 仅isMyLive模式使用新布局", bool, bool);
    }
}
