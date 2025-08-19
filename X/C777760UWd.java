package X;

import Y.ACallableS219S0000000_19;
import Y.AObjectS28S0000000_19;
import bolts.Task;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;

@ABKey("applog_attribution")
/* renamed from: X.0UWd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777760UWd {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new AObjectS28S0000000_19(9));

    @JvmStatic
    public static final boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public static void LIZIZ() {
        Task.callInBackground(new ACallableS219S0000000_19(3));
    }
}
