package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NB5, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NB5 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Set<Integer> LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;

    public C0NB5() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), this.LJIIJ, Boolean.valueOf(this.LJIIJJI), Boolean.valueOf(this.LJIIL), Boolean.valueOf(this.LJIILIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0NB5) {
            return CheckNpe.checkEqual(((C0NB5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECLynxAnnieXExperiment$ECLynxAnnieXSettings:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0NB5(int i) {
        this(true, true, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), true, false, true, true, true, true, SetsKt__SetsKt.setOf((Object[]) new Integer[]{51006, 51007}), true, true, true);
    }

    public C0NB5(boolean z, boolean z2, List<String> allowTemplate, List<String> disallowTemplate, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, Set<Integer> allowOptItemType, boolean z9, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(allowTemplate, "allowTemplate");
        Intrinsics.checkNotNullParameter(disallowTemplate, "disallowTemplate");
        Intrinsics.checkNotNullParameter(allowOptItemType, "allowOptItemType");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = allowTemplate;
        this.LIZLLL = disallowTemplate;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = z5;
        this.LJII = z6;
        this.LJIIIIZZ = z7;
        this.LJIIIZ = z8;
        this.LJIIJ = allowOptItemType;
        this.LJIIJJI = z9;
        this.LJIIL = z10;
        this.LJIILIIL = z11;
    }
}
