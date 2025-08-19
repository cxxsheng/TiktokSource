package X;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DJ4, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DJ4 implements InterfaceC2257871DIw {
    public final ConcurrentHashMap<Long, C1DJ0> LIZ = new ConcurrentHashMap<>();

    public final List<C1DJ0> LIZIZ() {
        Collection<C1DJ0> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "registeredBusiness.values");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (!Intrinsics.areEqual(((C1DJ0) obj).LJIIJJI(), C1DKJ.LIZ)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final boolean LIZLLL() {
        Collection<C1DJ0> collectionValues = this.LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "registeredBusiness.values");
        if (!(collectionValues instanceof Collection) || !collectionValues.isEmpty()) {
            for (C1DJ0 c1dj0 : collectionValues) {
                if (Intrinsics.areEqual(c1dj0.LJIIJJI(), C1DKK.LIZ) || Intrinsics.areEqual(c1dj0.LJIIJJI(), C1DKI.LIZ)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC2257871DIw
    public final InterfaceC2257861DIv LIZ(long j) {
        C1DJ0 c1dj0LIZJ = LIZJ(j);
        if (c1dj0LIZJ != null) {
            return c1dj0LIZJ.f.LIZ();
        }
        return null;
    }

    public final C1DJ0 LIZJ(long j) {
        return this.LIZ.get(Long.valueOf(j));
    }
}
