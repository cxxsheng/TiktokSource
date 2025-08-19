package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("use_effectcam_key")
/* renamed from: X.014t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3172014t {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "use_effectcam_key", 31744, false);
    }
}
