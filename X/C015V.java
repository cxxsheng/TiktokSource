package X;

import com.bytedance.ies.abmock.ABManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.015V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015V {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_use_new_widget", 31744, false);
    }
}
