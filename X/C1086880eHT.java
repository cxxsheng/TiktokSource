package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_photos_one_key_add_compilation")
/* renamed from: X.0eHT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1086880eHT {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "enable_photos_one_key_add_compilation", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
