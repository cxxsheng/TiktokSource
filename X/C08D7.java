package X;

import Y.ACallableS392S0100000_4;
import bolts.Task;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("im_first_frame_opt")
/* renamed from: X.08D7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08D7 {
    public static final int LIZ = C1863950yUo.LIZ.getInt("im_first_frame_opt", 0);
    public static final Map<Float, Float> LIZIZ = new LinkedHashMap();

    @JvmStatic
    public static final void LIZ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if ((LIZ & 8) == 8) {
            Task.callInBackground(new ACallableS392S0100000_4(runnable, 32));
        } else {
            runnable.run();
        }
    }
}
