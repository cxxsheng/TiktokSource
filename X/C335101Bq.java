package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("first_feed_jank_opt_enable")
/* renamed from: X.01Bq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C335101Bq {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "first_feed_jank_opt_enable", 31744, false);
    }
}
