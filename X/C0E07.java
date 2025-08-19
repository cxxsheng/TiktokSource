package X;

import com.bytedance.android.shopping.orderlist.list.container.OrderListRequestType;
import com.bytedance.retrofit2.SsResponse;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E07, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E07 {
    public final OrderListRequestType LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final Function0<Unit> LJFF;
    public final Function1<? super SsResponse<String>, Unit> LJI;
    public InterfaceC359500DwP LJII;

    public C0E07() {
        throw null;
    }

    public C0E07(OrderListRequestType type, int i, boolean z, boolean z2, boolean z3, InterfaceC359500DwP interfaceC359500DwP, int i2) {
        i = (i2 & 2) != 0 ? 1 : i;
        z = (i2 & 4) != 0 ? false : z;
        z2 = (i2 & 8) != 0 ? true : z2;
        z3 = (i2 & 16) != 0 ? false : z3;
        interfaceC359500DwP = (i2 & 128) != 0 ? null : interfaceC359500DwP;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = interfaceC359500DwP;
    }
}
