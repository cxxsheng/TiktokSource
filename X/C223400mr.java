package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_paragraph_component_comment")
/* renamed from: X.00mr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C223400mr {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_paragraph_component_comment", 31744, 1) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
