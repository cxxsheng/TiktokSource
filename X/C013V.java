package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("groupon_diamond_searchbar_opt")
/* renamed from: X.013V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013V {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "groupon_diamond_searchbar_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
