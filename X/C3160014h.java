package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("filter_refactor_ab")
/* renamed from: X.014h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3160014h {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "filter_refactor_ab", 31744, false);
    }
}
