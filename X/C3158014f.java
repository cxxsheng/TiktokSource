package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("images_mvp_enable_publish")
/* renamed from: X.014f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3158014f {
    @JvmStatic
    public static final boolean LIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "images_mvp_enable_publish", 31744, true)) {
            return true;
        }
        return false;
    }
}
