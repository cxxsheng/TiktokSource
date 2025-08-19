package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("studio_use_modern_autocaption")
/* renamed from: X.0S4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C719590S4k {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "studio_use_modern_autocaption", 31744, true);
    }
}
