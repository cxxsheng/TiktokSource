package X;

/* renamed from: X.1BFi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2205991BFi implements InterfaceC202449143g {
    public final InterfaceC202449143g LIZ;

    @Override // X.InterfaceC202449143g
    public final /* synthetic */ void LIZ(boolean z) {
    }

    public boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC202449143g
    public void onRefreshFinish() {
        InterfaceC202449143g interfaceC202449143g = this.LIZ;
        if (interfaceC202449143g != null && LIZIZ()) {
            interfaceC202449143g.onRefreshFinish();
        }
    }

    @Override // X.InterfaceC202449143g
    public void onRefreshStartManually() {
        InterfaceC202449143g interfaceC202449143g = this.LIZ;
        if (interfaceC202449143g != null && LIZIZ()) {
            interfaceC202449143g.onRefreshStartManually();
        }
    }

    @Override // X.InterfaceC202449143g
    public void onReleaseAndRefresh() {
        InterfaceC202449143g interfaceC202449143g = this.LIZ;
        if (interfaceC202449143g != null && LIZIZ()) {
            interfaceC202449143g.onReleaseAndRefresh();
        }
    }

    @Override // X.InterfaceC202449143g
    public final void onReleaseAndScrollBack() {
        InterfaceC202449143g interfaceC202449143g = this.LIZ;
        if (interfaceC202449143g != null && LIZIZ()) {
            interfaceC202449143g.onReleaseAndScrollBack();
        }
    }

    public C2205991BFi(InterfaceC202449143g interfaceC202449143g) {
        this.LIZ = interfaceC202449143g;
    }

    @Override // X.InterfaceC202449143g
    public void onOverScroll(float f, float f2) {
        InterfaceC202449143g interfaceC202449143g = this.LIZ;
        if (interfaceC202449143g != null && LIZIZ()) {
            interfaceC202449143g.onOverScroll(f, f2);
        }
    }
}
