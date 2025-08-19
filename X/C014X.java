package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("image_load_complete_delay_ab")
/* renamed from: X.014X, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014X {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "image_load_complete_delay_ab", 31744, false);
    }
}
