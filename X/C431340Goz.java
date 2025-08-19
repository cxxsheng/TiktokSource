package X;

import com.bytedance.ies.fluent.net.RequestType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Goz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431340Goz<Item, Response> {
    public final int LIZ;
    public final List<Item> LIZIZ;
    public final RequestType LIZJ;
    public final Response LIZLLL;
    public final List<InterfaceC431330Goy<Item, Response>> LJ;
    public final C2180431AFa<Item> LJFF;
    public final boolean LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public final List<Item> LIZ(List<? extends Item> list) {
        List<InterfaceC431330Goy<Item, Response>> list2 = this.LJ;
        if (list2 == null || this.LIZ >= list2.size()) {
            return list;
        }
        return this.LJ.get(this.LIZ).LIZ(new C431340Goz(this.LIZ + 1, list, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C431340Goz(int i, List<? extends Item> list, RequestType rawRequestType, Response response, List<? extends InterfaceC431330Goy<Item, Response>> list2, C2180431AFa<Item> manager, boolean z) {
        Intrinsics.checkNotNullParameter(rawRequestType, "rawRequestType");
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = rawRequestType;
        this.LIZLLL = response;
        this.LJ = list2;
        this.LJFF = manager;
        this.LJI = z;
    }
}
