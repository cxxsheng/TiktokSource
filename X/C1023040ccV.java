package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023040ccV extends AbstractC1023050ccW {
    public InterfaceC1023030ccU LJFF;

    @Override // X.AbstractC1023050ccW
    public final void LIZJ() {
        super.LIZJ();
        InterfaceC1023030ccU interfaceC1023030ccU = this.LJFF;
        if (interfaceC1023030ccU != null) {
            interfaceC1023030ccU.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1023040ccV(String pipeLineName) {
        super(pipeLineName);
        Intrinsics.checkNotNullParameter(pipeLineName, "pipeLineName");
        new ConcurrentHashMap();
    }
}
