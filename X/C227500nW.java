package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("dynamic_patch_aweme_list_parse_opt")
/* renamed from: X.00nW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C227500nW {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "dynamic_patch_aweme_list_parse_opt", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
