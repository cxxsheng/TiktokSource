package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_snapboost")
/* renamed from: X.00bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C155100bq {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_snapboost", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
