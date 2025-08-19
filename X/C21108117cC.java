package X;

import com.bytedance.android.anya.MVIState;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17cC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21108117cC {
    public final MVIState<?> LIZ;
    public final C21108117cC LIZIZ;

    public final C21108217cD LIZLLL(InterfaceC21118617dt interfaceC21118617dt) {
        return new C21108217cD(new ALambdaS874S0100000_43(interfaceC21118617dt, 11));
    }

    public final C21108317cE LIZJ(Class cls) {
        for (C21108117cC c21108117cC = this.LIZIZ; c21108117cC != null; c21108117cC = c21108117cC.LIZIZ) {
            MVIState<?> mVIState = c21108117cC.LIZ;
            if (Intrinsics.areEqual(mVIState.getClass(), cls)) {
                return new C21108317cE(new ALambdaS874S0100000_43(mVIState, 10));
            }
        }
        return new C21108317cE(AFLambdaS341S0000000_43.get$arr$(3));
    }

    public C21108117cC(MVIState<?> mVIState, C21108117cC c21108117cC) {
        this.LIZ = mVIState;
        this.LIZIZ = c21108117cC;
    }

    public final C21108217cD LIZ(InterfaceC21108417cF interfaceC21108417cF, Function1 function1) {
        return new C21108217cD(new ALambdaS568S0200000_43(interfaceC21108417cF, function1, 4));
    }

    public final C21108217cD LIZIZ(C21108317cE c21108317cE, Function1 function1) {
        return new C21108217cD(new ALambdaS568S0200000_43(c21108317cE, function1, 5));
    }
}
