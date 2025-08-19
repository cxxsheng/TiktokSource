package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("enable_pitaya_pre_publish")
/* renamed from: X.014b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3154014b {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_pitaya_pre_publish", 31744, false);
    }
}
