package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("not_show_retain_popup_window_without_operation_before_n_second")
/* renamed from: X.00kH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C207400kH {
    @JvmStatic
    public static final int LIZ() {
        return ABManager.getInstance().getIntValue(true, "not_show_retain_popup_window_without_operation_before_n_second", 31744, 3);
    }
}
