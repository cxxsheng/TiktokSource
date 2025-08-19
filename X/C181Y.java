package X;

/* renamed from: X.181Y, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181Y extends C181Z<AbstractC212594181l<Object>, C0EV9<? extends Object>> {
    public C181X g;

    @Override // X.C181Z, X.C181W
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public final C181X build() {
        Object obj = this.c;
        C181X c181x = this.g;
        if (obj != c181x.a) {
            this.b = new C181L();
            c181x = new C181X(this.c, size());
        }
        this.g = c181x;
        return c181x;
    }

    public C181Y(C181X c181x) {
        super(c181x);
        this.g = c181x;
    }

    @Override // X.C181Z, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof AbstractC212594181l)) {
            return false;
        }
        return super.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof C0EV9)) {
            return false;
        }
        return super.containsValue(obj);
    }

    @Override // X.C181Z, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof AbstractC212594181l)) {
            return null;
        }
        return super.get(obj);
    }

    @Override // X.C181Z, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (!(obj instanceof AbstractC212594181l)) {
            return null;
        }
        return super.remove(obj);
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof AbstractC212594181l)) {
            return obj2;
        }
        return super.getOrDefault(obj, obj2);
    }
}
