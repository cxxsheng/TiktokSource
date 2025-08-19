package X;

/* renamed from: X.19bK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21612319bK extends C2244551CmQ<C410330FwC, InterfaceC21612419bL> {
    public final String a;
    public boolean b = true;
    public boolean c = true;

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        K k = this.mView;
        if (k != 0 && this.mModel != 0 && this.c) {
            ((InterfaceC21612419bL) k).oa();
        }
        C2178271A6s.LJ("feed_dislike_api_monitor", null, null, this.a, 0, null, null, 112);
    }

    public C21612319bK(String str) {
        this.a = str;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        K k = this.mView;
        if (k != 0 && this.b) {
            ((InterfaceC21612419bL) k).b4();
        }
        C2178271A6s.LJ("feed_dislike_api_monitor", exc, C2178271A6s.LIZ(exc), this.a, 0, null, null, 112);
    }
}
