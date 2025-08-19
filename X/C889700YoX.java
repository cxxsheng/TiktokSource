package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("waterfall_layout_config")
/* renamed from: X.0YoX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889700YoX {
    public static final C889940Yov LIZ;

    static {
        C889940Yov c889940Yov = new C889940Yov();
        C889940Yov c889940Yov2 = (C889940Yov) SettingsManager.getInstance().getValueSafely("waterfall_layout_config", C889940Yov.class, c889940Yov);
        if (c889940Yov2 != null) {
            c889940Yov = c889940Yov2;
        }
        LIZ = c889940Yov;
    }
}
