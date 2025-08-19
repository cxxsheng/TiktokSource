package X;

import Y.AConsumerS130S0100000_43;
import Y.AFunctionS473S0100000_41;
import Y.AObjectS332S0100000_43;
import Y.AObjectS4S0001000_41;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17G1, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17G1 {
    public final String LIZ;
    public final C17G2 LIZIZ;
    public int LIZJ;
    public Disposable LIZLLL;

    public final void LIZ() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = null;
    }

    public final void LIZJ() {
        Disposable disposable = this.LIZLLL;
        if (disposable == null) {
            return;
        }
        disposable.dispose();
        this.LIZLLL = null;
        this.LIZJ = 0;
        this.LIZIZ.LJI(0, this.LIZ);
    }

    public final void LIZIZ(long j) {
        if (j <= 0) {
            return;
        }
        long j2 = 1000;
        int i = (int) (j / j2);
        int i2 = (int) (j % j2);
        int i3 = i + 1;
        this.LIZJ = i3;
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZLLL = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(i3).delay(i2, TimeUnit.MILLISECONDS).map(new AFunctionS473S0100000_41((Object) new AObjectS4S0001000_41(i, 1), 8)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 576), 996), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 577), 997));
        this.LIZIZ.LJI(this.LIZJ, this.LIZ);
    }

    public C17G1(String name, C17G2 listener) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = name;
        this.LIZIZ = listener;
    }
}
