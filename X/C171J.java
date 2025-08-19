package X;

import Y.AObjectS180S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.171J, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C171J {
    public final InterfaceC20968816up LIZ;
    public final C171M LIZIZ;
    public final Function0<Unit> LIZJ;
    public final CompositeDisposable LIZLLL;
    public C170D LJ;
    public final AObjectS180S0100000_43 LJFF;

    public final void LIZ(C171K lynxViewParams, C17MI c17mi) {
        int iLJIIZILJ;
        int iLIZIZ;
        int iLJIIIIZZ;
        int iLJIIL;
        int iLJIIJ;
        int iLJI;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(lynxViewParams, "lynxViewParams");
        C170D c170d = this.LJ;
        if (c170d == null) {
            return;
        }
        if (lynxViewParams.LJIILLIIL() > 0) {
            iLJIIZILJ = C1641050shI.LIZIZ(lynxViewParams.LJIILLIIL());
        } else {
            iLJIIZILJ = (int) (lynxViewParams.LJIIZILJ() * c170d.LIZ);
        }
        if (lynxViewParams.LIZ() > 0) {
            iLIZIZ = C1641050shI.LIZIZ(lynxViewParams.LIZ());
        } else {
            iLIZIZ = (int) (lynxViewParams.LIZIZ() * c170d.LIZIZ);
        }
        if (lynxViewParams.LJII() > 0) {
            iLJIIIIZZ = C1641050shI.LIZIZ(lynxViewParams.LJII());
        } else {
            iLJIIIIZZ = lynxViewParams.LJIIIIZZ() * c170d.LIZ;
        }
        if (lynxViewParams.LJIIJJI() > 0) {
            iLJIIL = C1641050shI.LIZIZ(lynxViewParams.LJIIJJI());
        } else {
            iLJIIL = lynxViewParams.LJIIL() * c170d.LIZIZ;
        }
        if (lynxViewParams.LJIIIZ() > 0) {
            iLJIIJ = C1641050shI.LIZIZ(lynxViewParams.LJIIIZ());
        } else {
            iLJIIJ = lynxViewParams.LJIIJ() * c170d.LIZ;
        }
        if (lynxViewParams.LJFF() > 0) {
            iLJI = C1641050shI.LIZIZ(lynxViewParams.LJFF());
        } else {
            iLJI = lynxViewParams.LJI() * c170d.LIZIZ;
        }
        int i3 = c170d.LIZJ;
        int i4 = c170d.LIZ + i3;
        int iLIZJ = lynxViewParams.LIZJ();
        if (iLIZJ != 2) {
            if (iLIZJ != 3) {
                i = i3 + iLJIIIIZZ;
            } else {
                i = (i4 - iLJIIJ) - iLJIIZILJ;
            }
        } else {
            i = i3 + (((i4 - i3) - iLJIIZILJ) / 2);
        }
        int i5 = c170d.LIZLLL;
        int i6 = c170d.LIZIZ + i5;
        int iLJIILL = lynxViewParams.LJIILL();
        if (iLJIILL != 2) {
            if (iLJIILL != 3) {
                i2 = i5 + iLJIIL;
            } else {
                i2 = (i6 - iLJI) - iLIZIZ;
            }
        } else {
            i2 = i5 + (((i6 - i5) - iLIZIZ) / 2);
        }
        C170D c170d2 = new C170D(iLJIIZILJ, iLIZIZ, i, i2, lynxViewParams.LJIJ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLynxViewLayout with param: ");
        sb.append(lynxViewParams);
        sb.append(" and lynxCard: ");
        sb.append(c17mi);
        sb.append(" and lynxLayout: ");
        sb.append(c170d2);
        C21223317um.LIZJ(4, "MultiDynamicLayoutManager", StringBuilderCache.release(sb), null);
        this.LIZ.LIZIZ(c170d2, c17mi, lynxViewParams.LJIILJJIL());
    }

    public C171J(InterfaceC20968816up linkLynxCentralService, C171M c171m, Function0<Unit> notifyLayoutUpdate) {
        Intrinsics.checkNotNullParameter(linkLynxCentralService, "linkLynxCentralService");
        Intrinsics.checkNotNullParameter(notifyLayoutUpdate, "notifyLayoutUpdate");
        this.LIZ = linkLynxCentralService;
        this.LIZIZ = c171m;
        this.LIZJ = notifyLayoutUpdate;
        this.LIZLLL = new CompositeDisposable();
        this.LJFF = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 128);
    }
}
