package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LUN, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LUN<DataType> {
    public final C0LUP<DataType> LIZ;
    public final C0LU9<DataType> LIZIZ;
    public final C0LUE<DataType> LIZJ;
    public final C0LUB<DataType, C1842120xvb> LIZLLL;
    public final int LJ;

    public C0LUN() {
        throw null;
    }

    public C0LUN(C0LUP searchSource, C0LU9 c0lu9, C0LUB converter, int i) {
        int i2;
        c0lu9 = (i & 2) != 0 ? null : c0lu9;
        if ((i & 16) != 0) {
            i2 = -1;
        } else {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        Intrinsics.checkNotNullParameter(converter, "converter");
        this.LIZ = searchSource;
        this.LIZIZ = c0lu9;
        this.LIZJ = null;
        this.LIZLLL = converter;
        this.LJ = i2;
    }
}
