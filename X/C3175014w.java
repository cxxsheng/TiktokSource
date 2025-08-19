package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("feed_dual_toal_count_limit")
/* renamed from: X.014w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3175014w {
    @JvmStatic
    public static final long LIZ() {
        return ABManager.getInstance().getLongValue(true, "feed_dual_toal_count_limit", 31744, 300L);
    }
}
