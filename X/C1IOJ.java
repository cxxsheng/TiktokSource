package X;

import org.json.JSONException;

/* renamed from: X.1IOJ, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IOJ extends AbstractC1890700zBx {
    @Override // X.AbstractC1890700zBx
    public final int AdjustAnimBitmapMemoryCacheSize(int i) throws JSONException {
        C1IOI.LIZLLL = (long) (C1IOI.LIZ(0.2f) * C1IOI.LIZIZ().LIZ());
        C1IOI.LIZJ();
        return (int) C1IOI.LIZLLL;
    }

    @Override // X.AbstractC1890700zBx
    public final int AdjustBigBitmapMemoryCacheSize(int i) throws JSONException {
        C1IOI.LJ = (long) (C1IOI.LIZ(0.2f) * C1IOI.LIZIZ().LIZIZ());
        C1IOI.LIZJ();
        return (int) C1IOI.LJ;
    }

    @Override // X.AbstractC1890700zBx
    public final int AdjustEncodeMemoryCacheSize(int i) throws JSONException {
        C1IOI.LIZIZ = (long) (C1IOI.LIZ(0.2f) * C1IOI.LIZIZ().LIZLLL());
        C1IOI.LIZJ();
        return (int) C1IOI.LIZIZ;
    }

    @Override // X.AbstractC1890700zBx
    public final int AdjustNormalBitmapMemoryCacheSize(int i) throws JSONException {
        C1IOI.LIZJ = (long) (C1IOI.LIZ(0.2f) * C1IOI.LIZIZ().LIZJ());
        C1IOI.LIZJ();
        return (int) C1IOI.LIZJ;
    }

    @Override // X.AbstractC1890700zBx
    public final int AdjustPrefetchBitmapMemoryCacheSize(int i) throws JSONException {
        C1IOI.LJFF = (long) (C1IOI.LIZ(0.2f) * C1IOI.LIZIZ().LJFF());
        C1IOI.LIZJ();
        return (int) C1IOI.LJFF;
    }
}
