package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.06ZY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06ZY extends SSettingKey<Boolean> {
    public static final C06ZY LIZ = new C06ZY();

    /* JADX WARN: Illegal instructions before constructor call */
    public C06ZY() {
        Boolean bool = Boolean.TRUE;
        super("live_fix_pinch_no_move", "修复pinch放大模式双指点击只接收到down和up事件导致的异常bug", bool, bool);
    }
}
