package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_lens_enhancement")
/* renamed from: X.019V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019V {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_lens_enhancement", 31744, false);
    }
}
