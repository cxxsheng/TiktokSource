package X;

/* renamed from: X.1Htg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2376451Htg extends AbstractC2376471Hti {
    public final float e;

    @Override // X.AbstractC2376471Hti
    public final Object LIZIZ() {
        return Float.valueOf(this.e);
    }

    @Override // X.AbstractC2376471Hti
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final C2376451Htg clone() {
        C2376451Htg c2376451Htg;
        if (this.a) {
            c2376451Htg = new C2376451Htg(this.b, this.e);
        } else {
            c2376451Htg = new C2376451Htg(this.b);
        }
        c2376451Htg.d = this.d;
        return c2376451Htg;
    }

    public C2376451Htg(float f) {
        this.b = f;
        this.c = Float.TYPE;
    }

    public C2376451Htg(float f, float f2) {
        this.b = f;
        this.e = f2;
        this.c = Float.TYPE;
        this.a = true;
    }
}
