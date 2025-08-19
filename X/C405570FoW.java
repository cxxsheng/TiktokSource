package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FoW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405570FoW {
    public final Object LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405570FoW) {
            return CheckNpe.checkEqual(((C405570FoW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TimeStatistics$ValueModel:%s,%s", LIZ());
    }

    public C405570FoW(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = value;
        this.LIZIZ = true;
    }
}
