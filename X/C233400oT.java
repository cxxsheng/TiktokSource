package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_private_account_switch_dialog_text_config")
/* renamed from: X.00oT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C233400oT {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_private_account_switch_dialog_text_config", 31744, false);
    }
}
