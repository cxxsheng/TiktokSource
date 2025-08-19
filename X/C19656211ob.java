package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19656211ob {
    public final boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public C19656211ob() {
        this(false, null, 0, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19656211ob) {
            return CheckNpe.checkEqual(((C19656211ob) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ColListStyle:%s,%s,%s", LIZ());
    }

    public C19656211ob(boolean z, String backgroundColor, int i, int i2) {
        z = (i2 & 1) != 0 ? false : z;
        backgroundColor = (i2 & 2) != 0 ? "#FFFFFFFF" : backgroundColor;
        i = (i2 & 4) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(backgroundColor, "backgroundColor");
        this.LIZ = z;
        this.LIZIZ = backgroundColor;
        this.LIZJ = i;
    }
}
