package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUG, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LUG<DataType> {
    public final C0LU6<DataType> LIZ;
    public final C0LU9<DataType> LIZIZ;
    public final C0LUE<? super DataType> LIZJ;
    public final C0LUB<DataType, C1842120xvb> LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final boolean LJI;

    public C0LUG() {
        throw null;
    }

    public C0LUG(C0LU6 dataSource, C0LU9 c0lu9, C0LUE c0lue, C0LUB converter, int i, int i2, int i3) {
        c0lu9 = (i3 & 2) != 0 ? null : c0lu9;
        c0lue = (i3 & 4) != 0 ? null : c0lue;
        i = (i3 & 16) != 0 ? -1 : i;
        i2 = (i3 & 32) != 0 ? i : i2;
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.LIZ = dataSource;
        this.LIZIZ = c0lu9;
        this.LIZJ = c0lue;
        this.LIZLLL = converter;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = false;
    }
}
