package X;

/* renamed from: X.1751, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1751 implements InterfaceC311580C3d {
    public final /* synthetic */ AnonymousClass1753 LIZ;

    @Override // X.InterfaceC311580C3d
    public final void onSuccess() {
        this.LIZ.onSuccess();
    }

    public AnonymousClass1751(AnonymousClass1753 anonymousClass1753) {
        this.LIZ = anonymousClass1753;
    }

    @Override // X.InterfaceC311580C3d
    public final void onFailed(int i) {
        this.LIZ.onFailed(i);
    }
}
