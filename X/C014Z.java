package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("AWENLEPublicEnableHotUpdate")
/* renamed from: X.014Z, reason: invalid class name */
/* loaded from: classes.dex */
public final class C014Z {
    @JvmStatic
    public static final boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "AWENLEPublicEnableHotUpdate", 31744, false);
    }
}
