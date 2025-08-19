package X;

import android.view.View;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.livesdk.dslservice.lynxair.LynxViewUtilKt;
import com.lynx.tasm.LynxViewClient;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2323701Fqn extends AbstractC2323761Fqt {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final AnnieXLynxView LIZJ;
    public final C2323751Fqs LIZLLL;
    public C955860as9 LJ;
    public C1510030pHy LJFF;
    public LynxViewClient LJI;
    public String LJII;

    @Override // X.InterfaceC956240asl
    public final View getView() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC956240asl
    public final void release() {
        C02ZC.LIZ(this.LIZJ);
        this.LIZJ.destroy();
        Function2<? super C2323751Fqs, ? super InterfaceC956240asl, Unit> function2 = this.LIZ;
        if (function2 != null) {
            function2.invoke(this.LIZLLL, this);
        }
        this.LJ = null;
        this.LJFF = null;
    }

    @Override // X.InterfaceC956240asl
    public final void LIZ(C956350asw c956350asw) {
        C1510030pHy c1510030pHy = this.LJFF;
        if (c1510030pHy != null) {
            c1510030pHy.LIZIZ = c956350asw;
        }
    }

    public C2323701Fqn(AnnieXLynxView lynxView, C2323751Fqs key) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZJ = lynxView;
        this.LIZLLL = key;
    }

    @Override // X.InterfaceC956240asl
    public final void LIZIZ(AbstractC2323771Fqu lifeType, boolean z) {
        Intrinsics.checkNotNullParameter(lifeType, "lifeType");
        C955860as9 c955860as9 = this.LJ;
        if (((c955860as9 != null && c955860as9.LIZIZ) || z) && !Intrinsics.areEqual(lifeType, C2323901Fr7.LIZIZ)) {
            if (Intrinsics.areEqual(lifeType, C2323691Fqm.LIZIZ)) {
                this.LIZJ.onShow();
            } else {
                if (Intrinsics.areEqual(lifeType, C2323841Fr1.LIZIZ)) {
                    this.LIZJ.onHide();
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    @Override // X.InterfaceC956240asl
    public final void LIZJ(int i, String str, Map map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        LynxViewUtilKt.LIZ(this.LIZJ, str, map, i);
        if (C2323881Fr5.LIZ.getValue().booleanValue()) {
            C2323651Fqi.LIZLLL.LJIIIIZZ(System.currentTimeMillis() - jCurrentTimeMillis, this.LIZLLL.LIZ, "bindData");
        }
    }
}
