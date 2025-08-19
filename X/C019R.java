package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("sticker_debug_ab")
/* renamed from: X.019R, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019R {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "sticker_debug_ab", 31744, false);
    }
}
