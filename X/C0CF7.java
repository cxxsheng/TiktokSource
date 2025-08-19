package X;

import Y.AConsumerS94S0100000_6;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS8S0101100_6;

/* renamed from: X.0CF7, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CF7 {
    public final InterfaceC639450Ovs LIZ;
    public Disposable LIZIZ;

    public final void LIZIZ() {
        if (!((Boolean) C0Q6W.LJIIL.getValue(null, C0Q6W.LIZ[11])).booleanValue()) {
            return;
        }
        InterfaceC639450Ovs interfaceC639450Ovs = this.LIZ;
        if (interfaceC639450Ovs != null && interfaceC639450Ovs.getLiveCore() != null) {
            this.LIZ.getLiveCore().addSeiField("source", null, -1);
            this.LIZ.getLiveCore().addSeiField("app_data", null, -1);
        }
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
    }

    public C0CF7(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.LIZ = interfaceC639450Ovs;
    }

    public final void LIZ(long j) {
        if (!((Boolean) C0Q6W.LJIIL.getValue(null, C0Q6W.LIZ[11])).booleanValue() || this.LIZ == null) {
            return;
        }
        LIZIZ();
        this.LIZIZ = Observable.interval(1000L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS8S0101100_6(this, 3, j, 1), 29));
    }
}
