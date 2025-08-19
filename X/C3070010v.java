package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("save_local_water_mask_enable")
/* renamed from: X.010v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3070010v {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "save_local_water_mask_enable", 31744, true);
    }
}
