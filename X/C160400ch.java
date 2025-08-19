package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("use_title_instead_desc")
/* renamed from: X.00ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C160400ch {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "use_title_instead_desc", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
