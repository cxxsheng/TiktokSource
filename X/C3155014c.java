package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("poi_router_params_verify")
/* renamed from: X.014c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3155014c {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "poi_router_params_verify", 31744, 0) == 1) {
            return true;
        }
        return false;
    }
}
