package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ucH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714820ucH implements InterfaceC1715150uco {
    public InterfaceC1715150uco LIZ;
    public InterfaceC1715900ue1 LIZIZ;
    public final ConcurrentHashMap<String, C20429614q3> LIZJ = new ConcurrentHashMap<>();
    public Pair<Integer, Long> LIZLLL;

    @Override // X.InterfaceC1715150uco
    public final void LIZ(String conversationId, String reason) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(reason, "reason");
        InterfaceC1715150uco interfaceC1715150uco = this.LIZ;
        if (interfaceC1715150uco != null) {
            interfaceC1715150uco.LIZ(conversationId, reason);
        }
    }
}
