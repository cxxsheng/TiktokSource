package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("show_longpress_benditui")
/* renamed from: X.014Y, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014Y {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "show_longpress_benditui", 31744, false)) {
            return true;
        }
        return false;
    }
}
