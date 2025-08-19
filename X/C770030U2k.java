package X;

import android.text.TextUtils;

/* renamed from: X.0U2k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770030U2k extends AbstractC770040U2l {
    public String e = "";

    @Override // X.AbstractC770040U2l
    public final void Yk1() {
        if (TextUtils.equals(this.e, this.c)) {
            return;
        }
        InterfaceC770140U2v interfaceC770140U2v = this.a;
        if (interfaceC770140U2v != null) {
            interfaceC770140U2v.request(this.c);
        }
        this.e = this.c;
    }
}
