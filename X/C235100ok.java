package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("life_share_reflow_to_nearby")
/* renamed from: X.00ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C235100ok {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getIntValue(true, "life_share_reflow_to_nearby", 31744, 0) == 1 || ABManager.getInstance().getIntValue(true, "life_share_reflow_to_nearby", 31744, 0) == 2) {
            return true;
        }
        return false;
    }
}
