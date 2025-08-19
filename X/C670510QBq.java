package X;

import Y.AConsumerS102S0100000_15;
import Y.AConsumerS180S0000000_15;
import com.bytedance.android.live.core.log.ALogger;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: X.0QBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C670510QBq implements InterfaceC637840OtH {
    public final /* synthetic */ C670480QBn LIZ;

    @Override // X.InterfaceC637840OtH
    public final void onError(int i, int i2) {
    }

    @Override // X.InterfaceC637840OtH
    public final void LIZ() {
        if (!this.LIZ.d) {
            ALogger.d("VideoTalkLinkView", "COMPOSER INIT : camera state is ready(EFFECT_INIT_SUCCESS).");
            this.LIZ.e = Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15(this, 38), new AConsumerS180S0000000_15(5));
        }
    }

    public C670510QBq(C670480QBn c670480QBn) {
        this.LIZ = c670480QBn;
    }
}
