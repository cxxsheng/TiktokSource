package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.bytertc.engine.data.Position;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2Y, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2Y {
    public String LIZ;
    public final Position LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0P2Y) {
            return CheckNpe.checkEqual(((C0P2Y) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChorusPosition:%s,%s,%s", LIZ());
    }

    public C0P2Y(Position positon) {
        Intrinsics.checkNotNullParameter(positon, "positon");
        this.LIZ = "#";
        this.LIZIZ = positon;
        this.LIZJ = false;
    }
}
