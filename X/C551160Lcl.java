package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C551160Lcl {
    public C551180Lcn LIZ = new C551180Lcn();
    public C546390LOg LIZIZ = new C546390LOg();
    public AbstractC546470LOo LIZJ = new C546550LOw();
    public C565270LzW LIZLLL = new C565270LzW(false, null, null, 7);

    public final void LIZ(Function1<? super C546400LOh, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C546400LOh c546400LOh = new C546400LOh();
        block.invoke(c546400LOh);
        this.LIZIZ = new C546390LOg(false, c546400LOh.LIZJ, c546400LOh.LIZIZ, c546400LOh.LIZLLL, c546400LOh.LIZ);
    }

    public final void LIZIZ(Function1<? super C551170Lcm, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C551170Lcm c551170Lcm = new C551170Lcm();
        block.invoke(c551170Lcm);
        this.LIZ = new C551180Lcn(c551170Lcm.LIZ, c551170Lcm.LIZIZ, c551170Lcm.LJII, c551170Lcm.LIZLLL, c551170Lcm.LJ, c551170Lcm.LIZJ, c551170Lcm.LJI, c551170Lcm.LJFF, c551170Lcm.LJIIIIZZ, c551170Lcm.LJIIIZ);
    }
}
