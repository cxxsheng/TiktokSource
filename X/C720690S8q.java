package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("show_privacy_settings_in_edit")
/* renamed from: X.0S8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720690S8q {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "show_privacy_settings_in_edit", 31744, false);
    }
}
