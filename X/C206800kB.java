package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("aweme_manager_cache_opt_enable")
/* renamed from: X.00kB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C206800kB {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "aweme_manager_cache_opt_enable", 31744, true);
    }
}
