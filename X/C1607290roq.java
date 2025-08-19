package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0roq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607290roq implements InterfaceC1620630sAM {
    public final InterfaceC1620450sA4 LIZ;
    public final PropertyOwner<C1594080rTX> LIZIZ;

    @Override // X.InterfaceC1620630sAM
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1620630sAM
    public final InterfaceC1620450sA4 getStrategy() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1620630sAM
    public final void LIZ(C1594080rTX state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZIZ.LIZJ(state);
    }

    @Override // X.InterfaceC1620630sAM
    public final void LIZIZ(C1594080rTX state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZIZ.LIZJ(state);
    }

    public C1607290roq(InterfaceC1620450sA4 strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LIZ = strategy;
        this.LIZIZ = new PropertyOwner<>(new C1594080rTX(strategy.LIZJ(), true));
    }
}
