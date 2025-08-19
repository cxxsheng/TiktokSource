package X;

/* renamed from: X.0qg8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1563450qg8 implements InterfaceC1563890qgq {
    public String LIZ = "hybridkit_default_bid";

    @Override // X.InterfaceC1563890qgq
    public void onUnRegister() {
    }

    public final String getBid() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1563890qgq
    public final void onRegister(String str) {
        this.LIZ = str;
    }
}
