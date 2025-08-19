package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708420Rjp extends AbstractC708340Rjh {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C708420Rjp(C708410Rjo data) {
        super(data);
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.InterfaceC708230RjW
    public final void LIZ(Object obj) {
        this.LIZJ.LIZIZ();
        C1AOH c1aohLJLJLLL = C2268221DjV.LIZ().LJLJLLL();
        if (c1aohLJLJLLL != null && this.LIZ.LJ != null) {
            C2199891Awa c2199891AwaLJJJJJL = c1aohLJLJLLL.LJJJJJL();
            C708410Rjo c708410Rjo = this.LIZ;
            c2199891AwaLJJJJJL.LJFF(c708410Rjo.LJFF, new C11HA("", true, false, 0L, 0L, true, 60), c708410Rjo.LJIIJ);
        } else {
            this.LIZJ.LIZ("upload pictures", "failed.");
            InterfaceC708530Rk0 interfaceC708530Rk0 = this.LIZ.LIZLLL;
            if (interfaceC708530Rk0 != null) {
                interfaceC708530Rk0.onFailed();
            }
        }
    }
}
