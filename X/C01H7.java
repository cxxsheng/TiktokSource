package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01H7, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01H7 {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01H7) {
            return CheckNpe.checkEqual(((C01H7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DebugMsg:%s,%s,%s", LIZ());
    }

    public C01H7(String Type, String value, boolean z) {
        Intrinsics.checkNotNullParameter(Type, "Type");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = Type;
        this.LIZIZ = value;
        this.LIZJ = z;
    }
}
