package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.keva.Keva;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("disable_throwable_print_stack_trace_ab")
/* renamed from: X.0ijd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1258100ijd {
    public static boolean LIZ;

    static {
        new C1258100ijd();
    }

    @JvmStatic
    public static final void LIZ(Keva keva) {
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("disable_throwable_print_stack_trace", ABManager.getInstance().getBooleanValue(true, "disable_throwable_print_stack_trace_ab", 31744, false));
    }
}
