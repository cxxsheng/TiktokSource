package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.06HD, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06HD extends SettingKey<Boolean> {
    public static final C06HD LIZ = new C06HD();

    /* JADX WARN: Illegal instructions before constructor call */
    public C06HD() {
        Boolean bool = Boolean.TRUE;
        super("live_anchor_close_live_btn_bugfix", "解决关播按钮popup在local_test环境crash的端上兜底开关", bool, bool);
    }
}
