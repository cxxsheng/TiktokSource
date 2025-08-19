package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20972816vT implements InterfaceC1643260skr, C07VH {
    public final InterfaceC20901816k1 a;

    @Override // X.InterfaceC1643260skr
    public final void dismissNativePanel(int i) {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1643260skr
    public final void openPanel(int i) {
    }

    public C20972816vT(InterfaceC20901816k1 interfaceC20901816k1) {
        this.a = interfaceC20901816k1;
    }

    @Override // X.InterfaceC1643260skr
    public final void showTipsOnPkIcon(String tipString) {
        InterfaceC20983416xB interfaceC20983416xBLLZZJLIL;
        Intrinsics.checkNotNullParameter(tipString, "tipString");
        InterfaceC20901816k1 interfaceC20901816k1 = this.a;
        if (interfaceC20901816k1 != null && (interfaceC20983416xBLLZZJLIL = interfaceC20901816k1.LLZZJLIL()) != null) {
            interfaceC20983416xBLLZZJLIL.u3(tipString);
        }
    }
}
