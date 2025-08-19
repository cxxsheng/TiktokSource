package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17BM, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17BM {
    public final String LIZ;
    public final C17ER LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public Disposable LJ;

    public final void LIZ() {
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = null;
        this.LIZJ = -1;
        this.LIZLLL = false;
    }

    public final void LIZIZ(long j) {
        if (j < 0) {
            return;
        }
        this.LIZJ = (int) j;
        Disposable disposable = this.LJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 575), 995));
        String str = this.LIZ;
        int i = this.LIZJ;
        if (this.LIZLLL) {
            this.LIZIZ.LJ(i, str);
        }
    }

    public C17BM(String name, C17ER listener) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = name;
        this.LIZIZ = listener;
        this.LIZJ = -1;
    }
}
