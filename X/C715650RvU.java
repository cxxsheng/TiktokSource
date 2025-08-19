package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_edit_page_reverse_add_music")
/* renamed from: X.0RvU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715650RvU {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "studio_edit_page_reverse_add_music", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
