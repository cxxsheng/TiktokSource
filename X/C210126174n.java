package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS17S0001000_19;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;

/* renamed from: X.174n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210126174n extends AbstractC210125174m {
    public Disposable LIZLLL;

    @Override // X.AbstractC210125174m
    public final void LJ() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public C210126174n(AbstractC210127174o abstractC210127174o) {
        super(abstractC210127174o);
    }

    @Override // X.AbstractC210125174m
    public final void LJFF(int i) {
        this.LIZLLL = ((InterfaceC918970Zue) C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(i + 1).map(new AFunctionS17S0001000_19(i, 0)).observeOn(AndroidSchedulers.mainThread()).as(this.LIZJ.uV())).LIZJ(new AConsumerS130S0100000_43(this, 429), new AConsumerS130S0100000_43(this, 430));
    }
}
