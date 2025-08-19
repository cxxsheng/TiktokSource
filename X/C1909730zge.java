package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;

/* renamed from: X.0zge, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1909730zge {
    public final List<Pair<String, Object>> LIZ;
    public final List<Pair<String, Object>> LIZIZ;
    public final List<Pair<String, Object>> LIZJ;
    public final List<Pair<String, Object>> LIZLLL;
    public final List<Pair<String, Object>> LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public C1909730zge() {
        this(null);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1909730zge) {
            return CheckNpe.checkEqual(((C1909730zge) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DitoFinalUIConfig:%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1909730zge(Object obj) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = arrayList2;
        this.LIZJ = arrayList3;
        this.LIZLLL = arrayList4;
        this.LJ = arrayList5;
        this.LJFF = false;
        this.LJI = false;
        this.LJII = false;
        this.LJIIIIZZ = false;
    }
}
