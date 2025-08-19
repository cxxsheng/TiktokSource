package X;

import java.util.LinkedHashMap;

/* renamed from: X.0wUt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class BinderC1787120wUt extends AbstractBinderC1787140wUv {
    public final /* synthetic */ C1787160wUx b;

    public BinderC1787120wUt(C1787160wUx c1787160wUx) {
        this.b = c1787160wUx;
    }

    @Override // X.InterfaceC1787130wUu
    public final void onCancel(String str) {
        if (str == null) {
            return;
        }
        this.b.LJ.remove(str);
        InterfaceC1787130wUu interfaceC1787130wUu = this.b.LJI;
        if (interfaceC1787130wUu != null) {
            interfaceC1787130wUu.onCancel(str);
        }
    }

    @Override // X.InterfaceC1787130wUu
    public final void onError(String str, int i) {
        if (str != null && i != 0) {
            C1787110wUs c1787110wUs = (C1787110wUs) ((LinkedHashMap) this.b.LJ).get(str);
            if (c1787110wUs != null) {
                c1787110wUs.LIZIZ = i;
            }
            InterfaceC1787130wUu interfaceC1787130wUu = this.b.LJI;
            if (interfaceC1787130wUu != null) {
                interfaceC1787130wUu.onError(str, i);
            }
        }
    }

    @Override // X.InterfaceC1787130wUu
    public final void onSuccess(String str, String str2) {
        if (str != null && str2 != null) {
            C1787110wUs c1787110wUs = (C1787110wUs) ((LinkedHashMap) this.b.LJ).get(str);
            if (c1787110wUs != null) {
                c1787110wUs.LIZ = str2;
            }
            InterfaceC1787130wUu interfaceC1787130wUu = this.b.LJI;
            if (interfaceC1787130wUu != null) {
                interfaceC1787130wUu.onSuccess(str, str2);
            }
        }
    }
}
