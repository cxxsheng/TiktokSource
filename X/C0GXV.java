package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GXV, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GXV {
    public final C0GXT LIZ;
    public final C0GXQ LIZIZ;
    public final C0GXQ LIZJ;

    public static C0GXV LIZ(C0GXT instantProperty, C0GXQ reliableProperty, C0GXQ reliablePropertyForKeyboard) {
        Intrinsics.checkNotNullParameter(instantProperty, "instantProperty");
        Intrinsics.checkNotNullParameter(reliableProperty, "reliableProperty");
        Intrinsics.checkNotNullParameter(reliablePropertyForKeyboard, "reliablePropertyForKeyboard");
        return new C0GXV(instantProperty, reliableProperty, reliablePropertyForKeyboard);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0GXV) {
            return CheckNpe.checkEqual(((C0GXV) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CreateObjectAreaProperty:%s,%s,%s", LIZIZ());
    }

    public C0GXV(C0GXT instantProperty, C0GXQ reliableProperty, C0GXQ reliablePropertyForKeyboard) {
        Intrinsics.checkNotNullParameter(instantProperty, "instantProperty");
        Intrinsics.checkNotNullParameter(reliableProperty, "reliableProperty");
        Intrinsics.checkNotNullParameter(reliablePropertyForKeyboard, "reliablePropertyForKeyboard");
        this.LIZ = instantProperty;
        this.LIZIZ = reliableProperty;
        this.LIZJ = reliablePropertyForKeyboard;
    }
}
