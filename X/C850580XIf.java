package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.noties.markwon.html.customdata.ICustomDataWidget;
import java.util.Objects;

/* renamed from: X.0XIf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850580XIf {
    public final int LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final ICustomDataWidget LJI;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C850580XIf) {
            return CheckNpe.checkEqual(((C850580XIf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CachedWidget:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C850580XIf(int i, int i2, String str, String str2, String str3, String str4, ICustomDataWidget iCustomDataWidget) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = iCustomDataWidget;
    }
}
