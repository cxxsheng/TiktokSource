package X;

/* renamed from: X.1Htj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2376481Htj extends AbstractC2376471Hti {
    public final Object e;

    @Override // X.AbstractC2376471Hti
    public final Object LIZIZ() {
        return this.e;
    }

    @Override // X.AbstractC2376471Hti
    /* renamed from: LIZ */
    public final AbstractC2376471Hti clone() {
        Object obj;
        float f = this.b;
        if (this.a) {
            obj = this.e;
        } else {
            obj = null;
        }
        C2376481Htj c2376481Htj = new C2376481Htj(f, obj);
        c2376481Htj.d = this.d;
        return c2376481Htj;
    }

    @Override // X.AbstractC2376471Hti
    public final Object clone() {
        Object obj;
        float f = this.b;
        if (this.a) {
            obj = this.e;
        } else {
            obj = null;
        }
        C2376481Htj c2376481Htj = new C2376481Htj(f, obj);
        c2376481Htj.d = this.d;
        return c2376481Htj;
    }

    public C2376481Htj(float f, Object obj) {
        boolean z;
        Class<?> cls;
        this.b = f;
        this.e = obj;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
        if (z) {
            cls = obj.getClass();
        } else {
            cls = Object.class;
        }
        this.c = cls;
    }
}
