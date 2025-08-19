package X;

import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0get, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1178280get implements InterfaceC1178290geu {
    public final WeakReference<InterfaceC1178290geu> a;

    public C1178280get(InterfaceC1178290geu realListener) {
        Intrinsics.checkNotNullParameter(realListener, "realListener");
        this.a = new WeakReference<>(realListener);
    }

    @Override // X.InterfaceC1178290geu
    public final void onResponse(String str, String str2) {
        InterfaceC1178290geu interfaceC1178290geu = this.a.get();
        if (interfaceC1178290geu != null) {
            interfaceC1178290geu.onResponse(str, str2);
        }
    }
}
