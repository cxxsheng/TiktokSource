package X;

import Y.AObjectS332S0100000_43;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20975516vu {
    public final Function1<AbstractC909830Zfu<? extends AbstractC20979716wa, ? extends AbstractC20975816vx, ? extends AbstractC20977216wB>, Unit> LIZ;
    public final C909840Zfv<AbstractC20979716wa, AbstractC20975816vx, AbstractC20977216wB> LIZIZ;

    public final void LIZ(AbstractC20975816vx event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C909840Zfv.LIZJ(this.LIZIZ, event);
    }

    public C20975516vu(AObjectS332S0100000_43 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = C909880Zfz.LIZ(new AObjectS332S0100000_43(this, 418));
    }
}
