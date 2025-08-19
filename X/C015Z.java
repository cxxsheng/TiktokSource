package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_moment_publish_text")
/* renamed from: X.015Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C015Z {
    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_moment_publish_text", 31744, false);
    }
}
