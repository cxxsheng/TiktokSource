package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("remove_familiar_panel_settings")
/* renamed from: X.10Vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19300310Vy {
    public static final C19300210Vx LIZ;

    static {
        C19300210Vx c19300210Vx = new C19300210Vx("将 Ta 从朋友中移除", "移除后你不会在朋友页看到 Ta，Ta 不会收到通知。你可以继续在关注页查看 Ta 的内容，也可以在 Ta 的主页中重新添加为朋友。");
        C19300210Vx c19300210Vx2 = (C19300210Vx) SettingsManager.getInstance().getValueSafely("remove_familiar_panel_settings", C19300210Vx.class, c19300210Vx);
        if (c19300210Vx2 != null) {
            c19300210Vx = c19300210Vx2;
        }
        LIZ = c19300210Vx;
    }
}
