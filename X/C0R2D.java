package X;

import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R2D, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R2D implements InterfaceC696770REq {
    public final InterfaceC700130RRo a;
    public final int b;
    public final Function1<Integer, Boolean> c;
    public boolean d;

    public C0R2D(InterfaceC700130RRo stickerDataManager) {
        int iLIZJ = C701110RVi.LIZJ(stickerDataManager);
        AFLambdaS353S0000000_1 externalCondition = AFLambdaS353S0000000_1.get$arr$(423);
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(externalCondition, "externalCondition");
        this.a = stickerDataManager;
        this.b = iLIZJ;
        this.c = externalCondition;
    }

    @Override // X.InterfaceC696770REq
    public final boolean LLJLIL(int i, int i2, Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (this.d || this.a.getCurrentEffect() != null || i != this.b || !this.c.invoke(Integer.valueOf(i2)).booleanValue()) {
            return false;
        }
        this.d = true;
        return true;
    }
}
