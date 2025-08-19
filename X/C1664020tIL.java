package X;

/* renamed from: X.0tIL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664020tIL implements InterfaceC1663850tI4 {
    public final /* synthetic */ RunnableC1664030tIM LIZ;

    @Override // X.InterfaceC1663850tI4
    public final void LIZ() {
    }

    @Override // X.InterfaceC1663850tI4
    public final void onFailed() {
        RunnableC1664030tIM runnableC1664030tIM = this.LIZ;
        runnableC1664030tIM.b.remove(Integer.valueOf(runnableC1664030tIM.c));
        this.LIZ.a.getClass();
        this.LIZ.a.LJI.isEmpty();
    }

    @Override // X.InterfaceC1663850tI4
    public final void onComplete() {
        RunnableC1664030tIM runnableC1664030tIM = this.LIZ;
        runnableC1664030tIM.b.remove(Integer.valueOf(runnableC1664030tIM.c));
        RunnableC1664030tIM runnableC1664030tIM2 = this.LIZ;
        runnableC1664030tIM2.d.add(Integer.valueOf(runnableC1664030tIM2.c));
        this.LIZ.a.getClass();
        this.LIZ.a.LJI.isEmpty();
    }

    public C1664020tIL(RunnableC1664030tIM runnableC1664030tIM) {
        this.LIZ = runnableC1664030tIM;
    }
}
