package X;

import com.ss.android.ugc.aweme.compat.nullable.Observer;

/* renamed from: X.0khF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1333500khF implements Observer<Integer> {
    public InterfaceC1333550khK a;
    public boolean b = true;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 0) {
                if (this.b) {
                    this.b = false;
                    return;
                }
                InterfaceC1333550khK interfaceC1333550khK = this.a;
                if (interfaceC1333550khK == null) {
                    return;
                }
                interfaceC1333550khK.LIZ(true);
                return;
            }
            InterfaceC1333550khK interfaceC1333550khK2 = this.a;
            if (interfaceC1333550khK2 == null) {
                return;
            }
            interfaceC1333550khK2.LIZ(false);
        }
    }
}
