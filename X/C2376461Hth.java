package X;

/* renamed from: X.1Hth, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2376461Hth extends AbstractC2376471Hti {
    public final int e;

    @Override // X.AbstractC2376471Hti
    public final Object LIZIZ() {
        return Integer.valueOf(this.e);
    }

    @Override // X.AbstractC2376471Hti
    /* renamed from: LIZJ, reason: merged with bridge method [inline-methods] */
    public final C2376461Hth clone() {
        C2376461Hth c2376461Hth;
        if (this.a) {
            c2376461Hth = new C2376461Hth(this.b, this.e);
        } else {
            c2376461Hth = new C2376461Hth(this.b);
        }
        c2376461Hth.d = this.d;
        return c2376461Hth;
    }

    public C2376461Hth(float f) {
        this.b = f;
        this.c = Integer.TYPE;
    }

    public C2376461Hth(float f, int i) {
        this.b = f;
        this.e = i;
        this.c = Integer.TYPE;
        this.a = true;
    }
}
