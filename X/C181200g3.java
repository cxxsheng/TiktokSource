package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("fix_switch_tag_to_keyboard_input_text_sticker")
/* renamed from: X.00g3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C181200g3 {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "tools_new_text_sticker_preview_plan_opt", 31744, false);
    }
}
