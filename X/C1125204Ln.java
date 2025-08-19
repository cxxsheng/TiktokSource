package X;

import com.bytedance.android.livesdk.config.SSettingKey;

/* renamed from: X.04Ln, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1125204Ln extends SSettingKey<Boolean> {
    public static final C1125204Ln LIZ = new C1125204Ln();

    /* JADX WARN: Illegal instructions before constructor call */
    public C1125204Ln() {
        Boolean bool = Boolean.TRUE;
        super("fix_live_inner_leak_gray_config", "修复rx内存泄漏问题", bool, bool, true);
    }
}
