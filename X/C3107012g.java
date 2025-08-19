package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("use_platform_guide_enter_widget")
/* renamed from: X.012g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3107012g {
    public static final boolean LIZ;

    static {
        new C3107012g();
        LIZ = ABManager.getInstance().getBooleanValue(true, "use_platform_guide_enter_widget", 31744, false);
    }
}
