package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.android.editor.base.theme.IconPosition;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01GP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GP {
    public final int LIZ;
    public final IconPosition LIZIZ;
    public final boolean LIZJ;

    public C01GP() {
        this(0, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01GP) {
            return CheckNpe.checkEqual(((C01GP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlipIconConfig:%s,%s,%s", LIZ());
    }

    public C01GP(int i, IconPosition position, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        position = (i2 & 2) != 0 ? IconPosition.NONE : position;
        boolean z = (i2 & 4) != 0;
        Intrinsics.checkNotNullParameter(position, "position");
        this.LIZ = i;
        this.LIZIZ = position;
        this.LIZJ = z;
    }
}
