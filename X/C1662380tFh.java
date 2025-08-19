package X;

import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.viewmodel.CommonHorizonItemViewModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662380tFh extends C1662590tG2 {
    public final CommonHorizonParams E;
    public final CommonHorizonItemViewModel F;

    @Override // X.AbstractC1662360tFf
    public final void LJJIJIIJI() {
    }

    @Override // X.AbstractC1662360tFf
    public final void LJJIJIIJIL() {
    }

    @Override // X.AbstractC1662360tFf, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        super.onViewHolderUnSelected();
        this.v = -1L;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1662380tFh(C1662890tGW vhContext) {
        CommonHorizonItemViewModel commonHorizonItemViewModelLIZJ;
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        HorizonParams horizonParams = this.f3593m;
        Intrinsics.checkNotNull(horizonParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams");
        CommonHorizonParams commonHorizonParams = (CommonHorizonParams) horizonParams;
        this.E = commonHorizonParams;
        InterfaceC1660360tCR interfaceC1660360tCR = commonHorizonParams.LJJ;
        if (interfaceC1660360tCR != null) {
            commonHorizonItemViewModelLIZJ = interfaceC1660360tCR.LIZJ();
        } else {
            commonHorizonItemViewModelLIZJ = null;
        }
        this.F = commonHorizonItemViewModelLIZJ;
    }

    @Override // X.AbstractC1662360tFf, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        Long lInvoke;
        long jLJJIIZ;
        Function0<Long> function0;
        CommonHorizonItemViewModel commonHorizonItemViewModel = this.F;
        if (commonHorizonItemViewModel != null && (function0 = commonHorizonItemViewModel.j) != null) {
            lInvoke = function0.invoke();
        } else {
            lInvoke = null;
        }
        long jLIZIZ = NullableExtensionsKt.LIZIZ(lInvoke);
        InterfaceC1661310tDy horizonListPlayer = this.a.getHorizonListPlayer();
        Intrinsics.checkNotNull(horizonListPlayer);
        float speed = horizonListPlayer.getSpeed();
        if (jLIZIZ > 0) {
            jLJJIIZ = (long) (jLIZIZ / this.g);
        } else {
            IPlayerContext playerContext = this.E.getPlayerContext();
            if (playerContext != null && playerContext.isInFastSpeedMode()) {
                jLJJIIZ = this.f3593m.LIZIZ().LJIIL;
            } else {
                jLJJIIZ = LJJIIZ();
            }
        }
        this.v = (long) (jLJJIIZ / speed);
        LogLevel logLevel = LogLevel.VERBOSE;
        super.onViewHolderSelected(i);
    }
}
