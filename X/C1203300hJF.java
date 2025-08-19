package X;

import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* renamed from: X.0hJF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1203300hJF extends AbstractC1203350hJK {
    public boolean LIZLLL;

    @Override // X.AbstractC1203350hJK
    public void LIZJ() {
        this.LIZLLL = true;
    }

    @Override // X.AbstractC1203350hJK
    public boolean LJII() {
        return false;
    }

    @Override // X.AbstractC1203350hJK
    public void LJIIIIZZ() {
    }

    @Override // X.AbstractC1203350hJK
    public void LJIIIZ() {
    }

    @Override // X.InterfaceC895730YyG
    public Map LIZIZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.AbstractC1203350hJK
    public C1205260hMP LIZLLL() {
        return new C1205260hMP();
    }

    @Override // X.InterfaceC895730YyG
    public Map<String, Object> LIZ(DynamicCardData dynamicCardData) {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.AbstractC1203350hJK
    public Object LJI(boolean z, boolean z2, boolean z3, Continuation<? super Unit> continuation) {
        InterfaceC1201560hGR interfaceC1201560hGRLJIIJ;
        if ((LJFF().LIZIZ.LIZ() || this.LIZLLL) && (interfaceC1201560hGRLJIIJ = LJ().LJIIJ()) != null) {
            Object objLLJILJILJ = interfaceC1201560hGRLJIIJ.LLJILJILJ(z, z2, z3, continuation);
            if (objLLJILJILJ != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return Unit.INSTANCE;
            }
            return objLLJILJILJ;
        }
        return Unit.INSTANCE;
    }
}
