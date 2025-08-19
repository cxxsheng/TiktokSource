package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("advance_editor_show_hide_animation_opt")
/* renamed from: X.010j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3058010j {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "advance_editor_show_hide_animation_opt", 31744, true);
    }
}
