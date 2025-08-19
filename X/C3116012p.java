package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_create_compilation_in_publish_page")
/* renamed from: X.012p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3116012p {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_create_compilation_in_publish_page", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
