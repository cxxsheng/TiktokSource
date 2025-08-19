package X;

import com.bytedance.android.window.shop.innerflow.widget.ControllerState;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nug, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C613230Nug {
    public static ControllerState LIZ(ControllerState oldState) {
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        int i = C613220Nuf.LIZ[oldState.ordinal()];
        if (i != 1) {
            if (i == 2) {
                return ControllerState.ENABLED;
            }
            throw new NoWhenBranchMatchedException();
        }
        return ControllerState.DISABLED;
    }
}
