package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("GameWsConfig")
/* renamed from: X.12Dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19762212Dp {
    public static final C19762312Dq LIZ;

    static {
        C19762312Dq c19762312Dq = new C19762312Dq(true, true, 10, true, 10);
        C19762312Dq c19762312Dq2 = (C19762312Dq) SettingsManager.getInstance().getValueSafely("GameWsConfig", C19762312Dq.class, c19762312Dq);
        if (c19762312Dq2 != null) {
            c19762312Dq = c19762312Dq2;
        }
        LIZ = c19762312Dq;
    }
}
