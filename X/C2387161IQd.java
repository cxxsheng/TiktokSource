package X;

import Y.AConsumerS150S0300000_52;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1IQd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2387161IQd extends AbstractC2387241IQl {
    public final Map<String, Disposable> LIZ = new HashMap();

    @Override // X.AbstractC2387241IQl
    public final int LIZIZ() {
        return 1;
    }

    @Override // X.AbstractC2387241IQl
    public final void LJ(String str) {
        Disposable disposable = (Disposable) ((HashMap) this.LIZ).get(str);
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.AbstractC2387241IQl
    public final void LIZJ(AbstractC2387201IQh abstractC2387201IQh, C2387261IQn c2387261IQn) {
        if (LIZLLL(c2387261IQn.LIZ.getRetryReasons())) {
            ((HashMap) this.LIZ).put(c2387261IQn.LIZ.getIdentifier(), Flowable.LJIJJ(c2387261IQn.LIZ.getBaseBackoffDuration() * (c2387261IQn.LIZIZ + 1), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).LJJIJ(new AConsumerS150S0300000_52(this, c2387261IQn, abstractC2387201IQh, 3)));
        }
    }
}
