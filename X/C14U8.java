package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14U8, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14U8 {
    public final Class<? extends C20517915Ag> LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C14U8) {
            return CheckNpe.checkEqual(((C14U8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopCornerEntranceRegistry$EntranceInfo:%s,%s", LIZ());
    }

    public C14U8(Class<? extends C20517915Ag> entranceClass, int i) {
        Intrinsics.checkNotNullParameter(entranceClass, "entranceClass");
        this.LIZ = entranceClass;
        this.LIZIZ = i;
    }
}
