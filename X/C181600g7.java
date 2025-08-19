package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("advance_editor_support_seek_anr_opt")
/* renamed from: X.00g7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C181600g7 {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "advance_editor_support_seek_anr_opt", 31744, false);
    }
}
