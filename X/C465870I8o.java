package X;

/* renamed from: X.0I8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465870I8o implements InterfaceC465830I8k<String> {
    public final /* synthetic */ AbstractC465820I8j LIZ;

    @Override // X.InterfaceC465830I8k
    public final String getCache() {
        return this.LIZ.LIZ("udid");
    }

    public C465870I8o(AbstractC465820I8j abstractC465820I8j) {
        this.LIZ = abstractC465820I8j;
    }

    @Override // X.InterfaceC465830I8k
    public final boolean LIZ(String str) {
        return C440250H8a.LJII(str);
    }

    @Override // X.InterfaceC465830I8k
    public final void LIZJ(String str) {
        this.LIZ.LIZIZ("udid", str);
    }

    @Override // X.InterfaceC465830I8k
    public final boolean LIZIZ(String str, String str2) {
        return C440250H8a.LJFF(str, str2);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.lang.String] */
    @Override // X.InterfaceC465830I8k
    public final String LIZLLL(String str, String str2, AbstractC465820I8j abstractC465820I8j) {
        return abstractC465820I8j.LJI(str, str2, new C465870I8o(abstractC465820I8j));
    }
}
