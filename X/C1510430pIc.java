package X;

import android.webkit.ValueCallback;

/* renamed from: X.0pIc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1510430pIc<T> implements ValueCallback {
    public final /* synthetic */ InterfaceC1508420pFN<String> LIZ;

    public C1510430pIc(InterfaceC1508420pFN<String> interfaceC1508420pFN) {
        this.LIZ = interfaceC1508420pFN;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(Object obj) {
        InterfaceC1508420pFN<String> interfaceC1508420pFN = this.LIZ;
        if (interfaceC1508420pFN != null) {
            interfaceC1508420pFN.accept(obj);
        }
    }
}
