package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("creation_edit_diary_bottom_style_v2")
/* renamed from: X.0TQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750690TQa {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "creation_edit_diary_bottom_style_v2", 31744, 0) != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (ABManager.getInstance().getIntValue(true, "creation_edit_diary_bottom_style_v2", 31744, 0) == 3) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        if (ABManager.getInstance().getIntValue(true, "creation_edit_diary_bottom_style_v2", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
