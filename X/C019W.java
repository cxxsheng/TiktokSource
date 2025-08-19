package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_publish_declare_v2")
/* renamed from: X.019W, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019W {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_publish_declare_v2", 31744, false);
    }
}
