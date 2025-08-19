package X;

/* renamed from: X.0jKV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1280960jKV<RES> implements InterfaceC1280970jKW<RES> {
    public RES mResult;
    public InterfaceC1280970jKW<RES> redirectCallback;

    public InterfaceC1280970jKW<RES> createCallback() {
        return null;
    }

    @Override // X.InterfaceC1280970jKW
    public RES onVerifyFail() {
        return null;
    }

    @Override // X.InterfaceC1280970jKW
    public RES onVerifySuccess() {
        return null;
    }

    public RES getResult() {
        return this.mResult;
    }

    public C1280960jKV() {
        this(null);
        this.redirectCallback = createCallback();
    }

    public C1280960jKV(InterfaceC1280970jKW<RES> interfaceC1280970jKW) {
        this.redirectCallback = interfaceC1280970jKW;
    }
}
