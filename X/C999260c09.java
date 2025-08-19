package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c09, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999260c09 {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C999260c09) {
            return CheckNpe.checkEqual(((C999260c09) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbySkylightViewModel$SkylightModeChangeEvent:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C999260c09(int i, int i2) {
        this(i, i2, "default");
    }

    public C999260c09(int i, int i2, String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = enterMethod;
    }
}
