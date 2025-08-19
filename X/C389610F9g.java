package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389610F9g {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final Map<String, Object> LIZLLL;
    public InterfaceC389710F9q LJ;
    public Long LJFF;

    public final void LIZ(int i, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC389710F9q interfaceC389710F9q = this.LJ;
        if (interfaceC389710F9q != null) {
            interfaceC389710F9q.onFailure(i, msg);
        }
        this.LJ = null;
    }

    public C389610F9g(String popId, String enterFrom, boolean z, Map<String, ? extends Object> map, InterfaceC389710F9q interfaceC389710F9q) {
        Intrinsics.checkNotNullParameter(popId, "popId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = popId;
        this.LIZIZ = enterFrom;
        this.LIZJ = z;
        this.LIZLLL = map;
        this.LJ = interfaceC389710F9q;
    }
}
