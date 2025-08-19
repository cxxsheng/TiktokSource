package X;

/* renamed from: X.13t3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20193413t3 implements InterfaceC20193313t2 {
    public static final C20193413t3 LIZ = new C20193413t3();
    public static boolean LIZIZ;

    @Override // X.InterfaceC20193313t2
    public final void onShow() {
        LIZIZ = true;
    }

    @Override // X.InterfaceC20193313t2
    public final boolean canShow() {
        return !LIZIZ;
    }
}
