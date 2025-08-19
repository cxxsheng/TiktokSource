package X;

import com.relax.relaxframework.EffectComputed;
import com.relax.relaxframework.OwnerImpl;
import com.relax.relaxframework.RelaxInstance;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ags, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948870ags extends OwnerImpl {
    public boolean LJI;
    public Function0<Unit> LJII;
    public InterfaceC949650ai8 LJIIIIZZ;
    public EffectComputed LJIIIZ;

    public final void LIZIZ() {
        if (this.LJIIIZ == null) {
            return;
        }
        OwnerImpl ownerImpl = OwnerImpl.LJFF;
        C949380ahh c949380ahh = RelaxInstance.Companion;
        c949380ahh.getClass();
        RelaxInstance relaxInstance = RelaxInstance.currentInstance;
        OwnerImpl.LJFF = this;
        RelaxInstance relaxInstance2 = this.LIZIZ;
        c949380ahh.getClass();
        RelaxInstance.currentInstance = relaxInstance2;
        EffectComputed effectComputed = this.LJIIIZ;
        Intrinsics.checkNotNull(effectComputed);
        effectComputed.LJII();
        OwnerImpl.LJFF = ownerImpl;
        c949380ahh.getClass();
        RelaxInstance.currentInstance = relaxInstance;
    }

    @Override // com.relax.relaxframework.OwnerImpl, X.InterfaceC949780aiL
    public final void dispose() {
        if (!this.LJI) {
            this.LJI = true;
            this.LJII = null;
            InterfaceC949650ai8 interfaceC949650ai8 = this.LJIIIIZZ;
            if (interfaceC949650ai8 != null) {
                Intrinsics.checkNotNull(interfaceC949650ai8);
                EffectComputed effectComputed = this.LJIIIZ;
                Intrinsics.checkNotNull(effectComputed);
                interfaceC949650ai8.LIZ(effectComputed);
                this.LJIIIIZZ = null;
            }
            this.LJIIIZ = null;
        }
        super.dispose();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C948870ags(Function0<Unit> cb) {
        super(OwnerImpl.LJFF, false);
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.LJII = cb;
    }
}
