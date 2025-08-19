package X;

import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;

/* renamed from: X.0Ntj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C612640Ntj<T> extends C612650Ntk<T> {
    public final InterfaceC612660Ntl<T> LIZLLL;

    @Override // X.C612650Ntk
    public final InterfaceC612660Ntl<T> LJFF() {
        return this.LIZLLL;
    }

    public C612640Ntj() {
        InterfaceC612660Ntl<T> c982803m3;
        super(7, false);
        if (((Boolean) WindowConstDef.LJIILL.getValue()).booleanValue()) {
            c982803m3 = new C982703m2<>();
        } else {
            c982803m3 = new C982803m3<>();
        }
        this.LIZLLL = c982803m3;
    }
}
