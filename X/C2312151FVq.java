package X;

import java.util.Arrays;

/* renamed from: X.1FVq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312151FVq {
    public final Boolean LIZ;
    public final Integer LIZIZ;
    public final Float LIZJ;
    public final Integer LIZLLL;
    public final Float LJ;
    public final Boolean LJFF;
    public final float[] LJI;

    public C2312151FVq(Boolean bool, Float f, Integer num, Float f2, int i) {
        bool = (i & 1) != 0 ? null : bool;
        f = (i & 4) != 0 ? null : f;
        num = (i & 8) != 0 ? null : num;
        f2 = (i & 128) != 0 ? null : f2;
        this.LIZ = bool;
        this.LIZIZ = null;
        this.LIZJ = f;
        this.LIZLLL = num;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        if (f2 != null) {
            float[] fArr = new float[8];
            this.LJI = fArr;
            Arrays.fill(fArr, f2.floatValue());
        }
    }
}
