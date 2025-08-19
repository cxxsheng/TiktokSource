package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_tea_image_quality_report")
/* renamed from: X.010w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3071010w {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_tea_image_quality_report", 31744, false);
    }
}
