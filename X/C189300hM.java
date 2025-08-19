package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("localtest_effect_inhouse_property")
/* renamed from: X.00hM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C189300hM {
    static {
        new C189300hM();
    }

    @JvmStatic
    public static final String LIZ() {
        return ABManager.getInstance().getStringValue(true, "localtest_effect_inhouse_property", 31744, "1,2,3,4,5");
    }
}
