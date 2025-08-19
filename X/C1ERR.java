package X;

import java.util.List;

/* renamed from: X.1ERR, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ERR {
    public final List<C1ERZ> LIZ;
    public final float[][][] LIZIZ;

    public C1ERR(List<C1ERZ> list, float[][][] fArr) {
        List<C1ERZ> listLIZ = C1ERX.LIZ(list);
        this.LIZ = listLIZ;
        C1ERJ.LIZ(fArr, "timing_curves", C1ERJ.LIZIZ(fArr, listLIZ.size()));
        this.LIZIZ = fArr;
    }
}
