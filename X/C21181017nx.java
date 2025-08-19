package X;

import Y.AFunctionS475S0100000_43;
import Y.AObjectS332S0100000_43;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21181017nx implements InterfaceC21183217oJ {
    public final InterfaceC21181217nz LIZ;

    @Override // X.InterfaceC21183217oJ
    public final Observable<C21180917nw> observeExchangeInfo() {
        Observable<C21180917nw> map = this.LIZ.LIZJ(C21188917pE.LIZ).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 373), 94));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public final C21180917nw LIZ() {
        C21180917nw c21180917nw = new C21180917nw();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long lLIZIZ = this.LIZ.LIZIZ(C21178417nX.LIZ());
        if (lLIZIZ != null) {
            linkedHashMap.put("", C21191317pc.LIZ(lLIZIZ.longValue()));
        }
        Long lLIZIZ2 = this.LIZ.LIZIZ(C21188917pE.LIZ);
        if (lLIZIZ2 != null) {
            linkedHashMap.put("gem", C21191317pc.LIZ(lLIZIZ2.longValue()));
        }
        c21180917nw.LIZ(linkedHashMap);
        return c21180917nw;
    }

    public C21181017nx(InterfaceC21181217nz balanceRepository) {
        Intrinsics.checkNotNullParameter(balanceRepository, "balanceRepository");
        this.LIZ = balanceRepository;
    }

    @Override // X.InterfaceC21183217oJ
    public final Observable<C21180917nw> LJFF(C21190417pT request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Observable map = this.LIZ.LJFF(C21188917pE.LIZ, request).map(new AFunctionS475S0100000_43((Object) new AObjectS332S0100000_43(this, 374), 95));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
