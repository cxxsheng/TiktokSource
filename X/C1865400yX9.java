package X;

import androidx.lifecycle.LifecycleOwner;
import com.im.platform.PlatformAbility;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yX9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1865400yX9 {
    public static final boolean LIZ() {
        return !PlatformAbility.LIZIZ.getAwemeMain().isDialogShowing();
    }

    public static final boolean LIZIZ(int i) {
        int i2 = C159900cc.LIZ;
        if (i == C159900cc.LIZ) {
            return true;
        }
        return false;
    }

    public static final AbstractC1866010yY8 LIZJ(C112J c112j) {
        Intrinsics.checkNotNullParameter(c112j, "<this>");
        LifecycleOwner lifecycleOwner = c112j.LIZIZ;
        if (lifecycleOwner instanceof AbstractC1866010yY8) {
            return (AbstractC1866010yY8) lifecycleOwner;
        }
        return null;
    }
}
