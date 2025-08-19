package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("poi_local_res_upload_gecko")
/* renamed from: X.0198, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0198 {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "poi_local_res_upload_gecko", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
