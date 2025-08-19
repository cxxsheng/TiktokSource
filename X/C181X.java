package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.181X, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C181X extends C181T<AbstractC212594181l<Object>, C0EV9<? extends Object>> implements C0FRQ {
    public static final C181X d;

    @Override // X.C181T
    /* renamed from: LIZLLL */
    public final C181Z<AbstractC212594181l<Object>, C0EV9<? extends Object>> builder() {
        return new C181Y(this);
    }

    @Override // X.C181T, X.InterfaceC212591181i
    /* renamed from: builder, reason: avoid collision after fix types in other method */
    public final C181W<AbstractC212594181l<Object>, C0EV9<? extends Object>> builder2() {
        return new C181Y(this);
    }

    static {
        C212583181a c212583181a = C212583181a.LJ;
        Intrinsics.checkNotNull(c212583181a, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<androidx.compose.runtime.CompositionLocal<kotlin.Any?>, androidx.compose.runtime.State<kotlin.Any?>>");
        d = new C181X(c212583181a, 0);
    }

    @Override // X.C181T, X.InterfaceC212591181i
    public final C181W<AbstractC212594181l<Object>, C0EV9<? extends Object>> builder() {
        return new C181Y(this);
    }

    @Override // X.C0FKW
    public final Object LIZ(C0FH9 c0fh9) {
        return C212592181j.LIZ(this, c0fh9);
    }

    @Override // X.C181T, kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (!(obj instanceof AbstractC212594181l)) {
            return false;
        }
        return super.containsKey(obj);
    }

    @Override // kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (!(obj instanceof C0EV9)) {
            return false;
        }
        return super.containsValue(obj);
    }

    @Override // X.C181T, kotlin.collections.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (!(obj instanceof AbstractC212594181l)) {
            return null;
        }
        return super.get(obj);
    }

    public C181X(C212583181a<AbstractC212594181l<Object>, C0EV9<Object>> c212583181a, int i) {
        super(c212583181a, i);
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        if (!(obj instanceof AbstractC212594181l)) {
            return obj2;
        }
        return super.getOrDefault(obj, obj2);
    }

    @Override // X.C0FRQ
    public final C181X LJII(AbstractC212594181l abstractC212594181l, C0EV9 c0ev9) {
        C181U c181uLJIJJ = this.a.LJIJJ(abstractC212594181l.hashCode(), abstractC212594181l, 0, c0ev9);
        if (c181uLJIJJ == null) {
            return this;
        }
        return new C181X(c181uLJIJJ.LIZ, size() + c181uLJIJJ.LIZIZ);
    }
}
