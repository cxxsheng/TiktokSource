package X;

import androidx.compose.foundation.lazy.layout.LazyAnimateScrollKt$animateScrollToItem$2;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* renamed from: X.0EzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C386770EzI {
    public static final float LIZ = 2500;
    public static final float LIZIZ = 1500;
    public static final float LIZJ = 50;

    public static final boolean LIZIZ(InterfaceC386780EzJ interfaceC386780EzJ, int i) {
        int iLIZJ = interfaceC386780EzJ.LIZJ();
        if (i > interfaceC386780EzJ.LIZLLL() || iLIZJ > i) {
            return false;
        }
        return true;
    }

    public static final Object LIZ(int i, InterfaceC371120Ea3 interfaceC371120Ea3, C386810EzM c386810EzM, Continuation continuation) {
        Object objLJI = c386810EzM.LJI(new LazyAnimateScrollKt$animateScrollToItem$2(i, interfaceC371120Ea3, c386810EzM, 0, 100, null), continuation);
        if (objLJI == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objLJI;
        }
        return Unit.INSTANCE;
    }
}
