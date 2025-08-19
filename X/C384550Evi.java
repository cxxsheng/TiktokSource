package X;

import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0Evi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C384550Evi implements ICommonOperationViewModel {
    public boolean LIZIZ;
    public Function0<Unit> LIZJ;
    public final MutableStateFlow<C384540Evh> LIZ = StateFlowKt.MutableStateFlow(new C384540Evh(0));
    public boolean LIZLLL = true;

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final MutableStateFlow<C384540Evh> t2() {
        return this.LIZ;
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final Function0<Unit> u2() {
        return this.LIZJ;
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final boolean y2() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final void z2() {
        ICommonOperationViewModel.DefaultImpls.LIZIZ(this);
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final void w2(int i) {
        ICommonOperationViewModel.DefaultImpls.LIZJ(this, i);
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final void x2(C384960EwN c384960EwN) {
        ICommonOperationViewModel.DefaultImpls.LIZ(this, c384960EwN);
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final void v2(int i, int i2) {
        ICommonOperationViewModel.DefaultImpls.LJFF(this, i, i2);
    }
}
