package X;

/* renamed from: X.19bJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21612219bJ extends C2244551CmQ<C410310FwA, InterfaceC21612419bL> {
    public final String a;
    public boolean b = true;
    public boolean c = true;

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        int awemeType;
        T t2;
        K k = this.mView;
        if (k != 0 && (t2 = this.mModel) != 0 && this.c) {
            t2.getData();
            ((InterfaceC21612419bL) k).oa();
        }
        if (getModel() != null && getModel().a != null) {
            awemeType = getModel().a.getAwemeType();
        } else {
            awemeType = -1;
        }
        C2178271A6s.LIZJ(awemeType, "feed_dislike_api_monitor", null, this.a, null);
    }

    public C21612219bJ(String str) {
        this.a = str;
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        int awemeType;
        K k = this.mView;
        if (k != 0 && this.b) {
            ((InterfaceC21612419bL) k).b4();
        }
        if (getModel() != null && getModel().a != null) {
            awemeType = getModel().a.getAwemeType();
        } else {
            awemeType = -1;
        }
        C2178271A6s.LIZJ(awemeType, "feed_dislike_api_monitor", C2178271A6s.LIZ(exc), this.a, exc);
    }
}
