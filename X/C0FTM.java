package X;

import androidx.compose.runtime.internal.ComposableLambdaImpl;
import java.util.ArrayList;
import java.util.List;
import kotlin.Function;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTM, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FTM {
    public static final int LIZ(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final boolean LIZJ(C0FTN c0ftn, C0FTN c0ftn2) {
        if (c0ftn != null) {
            if ((c0ftn instanceof C1IOV) && (c0ftn2 instanceof C1IOV)) {
                C1IOV c1iov = (C1IOV) c0ftn;
                if (!c1iov.LIZ() || Intrinsics.areEqual(c0ftn, c0ftn2) || Intrinsics.areEqual(c1iov.LIZJ, ((C1IOV) c0ftn2).LIZJ)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public static final ComposableLambdaImpl LIZIZ(C0F5S c0f5s, int i, Function function) {
        ComposableLambdaImpl composableLambdaImpl;
        boolean z = true;
        c0f5s.LJIILJJIL(Integer.rotateLeft(i, 1));
        Object objLJII = c0f5s.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            composableLambdaImpl = new ComposableLambdaImpl(i, function, true);
            c0f5s.LJIILIIL(composableLambdaImpl);
        } else {
            Intrinsics.checkNotNull(objLJII, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            composableLambdaImpl = (ComposableLambdaImpl) objLJII;
            if (!Intrinsics.areEqual(composableLambdaImpl.c, function)) {
                if (composableLambdaImpl.c != null) {
                    z = false;
                }
                composableLambdaImpl.c = function;
                if (!z && composableLambdaImpl.b) {
                    C0FTN c0ftn = composableLambdaImpl.d;
                    if (c0ftn != null) {
                        c0ftn.invalidate();
                        composableLambdaImpl.d = null;
                    }
                    List<C0FTN> list = composableLambdaImpl.e;
                    if (list != null) {
                        ArrayList arrayList = (ArrayList) list;
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((C0FTN) arrayList.get(i2)).invalidate();
                        }
                        arrayList.clear();
                    }
                }
            }
        }
        c0f5s.LJJIJIIJI();
        return composableLambdaImpl;
    }
}
