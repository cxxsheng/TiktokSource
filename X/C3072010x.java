package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_sub_title_rotate_and_horizonal_movement")
/* renamed from: X.010x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3072010x {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_sub_title_rotate_and_horizonal_movement", 31744, false);
    }
}
