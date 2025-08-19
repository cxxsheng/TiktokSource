package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_record_boost")
/* renamed from: X.019G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C019G {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_record_boost", 31744, false);
    }
}
