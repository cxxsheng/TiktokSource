package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.ARunnableS379S0100000_43;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17BL, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BL {
    public final C17E7 LIZ;
    public Disposable LIZIZ;

    public final void LIZ() {
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZIZ = null;
    }

    public final void LIZIZ() {
        if (!this.LIZ.LIZIZ()) {
            return;
        }
        ARunnableS379S0100000_43 aRunnableS379S0100000_43 = new ARunnableS379S0100000_43(this, 37);
        Disposable disposable = this.LIZIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        C21000716zy c21000716zy = C21000716zy.LIZ;
        c21000716zy.getClass();
        this.LIZIZ = Observable.timer(((Number) C21000716zy.LJIIIZ.getValue(c21000716zy, C21000716zy.LIZIZ[7])).longValue(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(aRunnableS379S0100000_43, this, 106), 998));
    }

    public C17BL(C17E7 machine) {
        Intrinsics.checkNotNullParameter(machine, "machine");
        this.LIZ = machine;
    }
}
