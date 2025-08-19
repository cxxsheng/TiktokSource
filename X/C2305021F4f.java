package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.datetime.format.TimeFields;
import kotlinx.datetime.internal.format.DecimalFractionFieldFormatDirective;

/* renamed from: X.1F4f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305021F4f extends DecimalFractionFieldFormatDirective<InterfaceC2305051F4i> {
    public static final List<Integer> LJI = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final List<Integer> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 1, 0, 2, 1, 0, 2, 1, 0});
    public final int LJ;
    public final int LJFF;

    public C2305021F4f() {
        throw null;
    }

    public final int hashCode() {
        return (this.LJ * 31) + this.LJFF;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2305021F4f(int i) {
        List<Integer> zerosToAdd = LJI;
        Intrinsics.checkNotNullParameter(zerosToAdd, "zerosToAdd");
        super(TimeFields.LIZLLL, zerosToAdd);
        this.LJ = 1;
        this.LJFF = 9;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C2305021F4f) {
            C2305021F4f c2305021F4f = (C2305021F4f) obj;
            if (this.LJ == c2305021F4f.LJ && this.LJFF == c2305021F4f.LJFF) {
                return true;
            }
            return false;
        }
        return false;
    }
}
