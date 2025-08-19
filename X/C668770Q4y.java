package X;

import java.util.List;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Q4y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C668770Q4y {
    public final int LIZ;
    public final int LIZIZ;
    public final C0Q5F LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final C0CD0 LJI;
    public final Triple<Integer, Integer, String> LJII;
    public final List<Integer> LJIIIIZZ;
    public final Long LJIIIZ;

    public List<Integer> LIZ() {
        return this.LJIIIIZZ;
    }

    public C668770Q4y(int i, int i2, C0Q5F traceInfo, boolean z, int i3, boolean z2, C0CD0 c0cd0, Triple<Integer, Integer, String> absContainerWHAndReason, List<Integer> list, Long l) {
        Intrinsics.checkNotNullParameter(traceInfo, "traceInfo");
        Intrinsics.checkNotNullParameter(absContainerWHAndReason, "absContainerWHAndReason");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = traceInfo;
        this.LIZLLL = z;
        this.LJ = i3;
        this.LJFF = z2;
        this.LJI = c0cd0;
        this.LJII = absContainerWHAndReason;
        this.LJIIIIZZ = list;
        this.LJIIIZ = l;
    }

    public /* synthetic */ C668770Q4y(int i, int i2, C0Q5F c0q5f, boolean z, int i3, boolean z2, C0CD0 c0cd0, Triple triple, List list, Long l, int i4) {
        this(i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? new C0Q5F(new StringBuilder()) : c0q5f, (i4 & 8) != 0 ? true : z, (i4 & 16) != 0 ? 0 : i3, (i4 & 32) != 0 ? false : z2, (i4 & 64) != 0 ? null : c0cd0, triple, (i4 & 256) != 0 ? null : list, (i4 & 512) == 0 ? l : null);
    }
}
