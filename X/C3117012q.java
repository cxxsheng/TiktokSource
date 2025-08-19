package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("related_mix_search_entrance_enable")
/* renamed from: X.012q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3117012q {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "related_mix_search_entrance_enable", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
