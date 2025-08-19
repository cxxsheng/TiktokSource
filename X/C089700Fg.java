package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("scan_tab_center_hint_config")
/* renamed from: X.00Fg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C089700Fg {
    public static final String LIZ;

    static {
        String str = "识万物";
        String stringValue = ABManager.getInstance().getStringValue(true, "scan_tab_center_hint_config", 31744, "识万物");
        if (stringValue != null) {
            str = stringValue;
        }
        LIZ = str;
    }
}
