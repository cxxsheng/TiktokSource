package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_open_key_frame")
/* renamed from: X.014l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3164014l {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_open_key_frame", 31744, true);
    }
}
