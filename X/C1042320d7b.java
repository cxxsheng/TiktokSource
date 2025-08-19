package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("comment_list_layout_redesign_divider")
/* renamed from: X.0d7b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1042320d7b {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "comment_list_layout_redesign_divider", 31744, 0);

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZ == 1) {
            return true;
        }
        return false;
    }
}
