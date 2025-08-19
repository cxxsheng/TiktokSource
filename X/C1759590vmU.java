package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vmU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759590vmU implements InterfaceC1756320vhD {
    public final /* synthetic */ InterfaceC1759540vmP LIZ;

    public C1759590vmU(InterfaceC1759540vmP interfaceC1759540vmP) {
        this.LIZ = interfaceC1759540vmP;
    }

    @Override // X.InterfaceC1756320vhD
    public final void LIZ(HashMap<String, String> map) {
        InterfaceC1759540vmP interfaceC1759540vmP = this.LIZ;
        if (interfaceC1759540vmP != null) {
            Intrinsics.checkNotNull(map);
            interfaceC1759540vmP.LIZ(map);
        }
    }
}
