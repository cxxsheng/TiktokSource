package X;

import com.ss.ugc.live.barrage.barrage.AbsBarrage;

/* renamed from: X.07Sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final /* synthetic */ class C1907407Sj implements C07T6 {
    public final /* synthetic */ C07SR LIZ;
    public final /* synthetic */ float LIZIZ;
    public final /* synthetic */ float LIZJ;

    public /* synthetic */ C1907407Sj(C07SR c07sr, float f, float f2) {
        this.LIZ = c07sr;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }

    public final float LIZ(AbsBarrage absBarrage) {
        C07SR c07sr = this.LIZ;
        float f = this.LIZIZ;
        float f2 = this.LIZJ;
        c07sr.getClass();
        float fMin = 1.0f;
        if (absBarrage instanceof C07T7) {
            float fWidth = absBarrage.LJFF.width();
            if (fWidth > f) {
                fMin = Math.min((((fWidth - f) / f2) * 0.05f) + 1.0f, 1.2f);
            }
        }
        C07SV c07sv = c07sr.j;
        if (c07sv != null) {
            return fMin * c07sv.LJ.getFactor();
        }
        return fMin;
    }
}
