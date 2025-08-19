package X;

import Y.AConsumerS102S0100000_15;
import Y.AConsumerS180S0000000_15;
import com.bytedance.android.live.core.log.ALogger;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: X.0QBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C670520QBr implements InterfaceC637840OtH {
    public final /* synthetic */ C670490QBo LIZ;

    @Override // X.InterfaceC637840OtH
    public final void onError(int i, int i2) {
    }

    @Override // X.InterfaceC637840OtH
    public final void LIZ() {
        if (!this.LIZ.d) {
            ALogger.d("LinkVideo2View", "COMPOSER INIT : camera state is ready(EFFECT_INIT_SUCCESS).");
            this.LIZ.e = Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15(this, 42), new AConsumerS180S0000000_15(7));
        }
    }

    public C670520QBr(C670490QBo c670490QBo) {
        this.LIZ = c670490QBo;
    }
}
