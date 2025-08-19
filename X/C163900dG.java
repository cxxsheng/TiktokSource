package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("use_search_discuss_async_config")
/* renamed from: X.00dG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C163900dG {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "use_search_discuss_async_config", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
