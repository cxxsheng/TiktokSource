package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_use_location_info")
/* renamed from: X.014q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3169014q {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_use_location_info", 31744, true);
    }
}
