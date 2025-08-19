package X;

import Y.AConsumerS102S0100000_15;
import Y.AConsumerS180S0000000_15;
import com.bytedance.android.live.core.log.ALogger;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: X.0Pn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659500Pn7 implements InterfaceC637840OtH {
    public final /* synthetic */ C659490Pn6 LIZ;

    @Override // X.InterfaceC637840OtH
    public final void onError(int i, int i2) {
    }

    @Override // X.InterfaceC637840OtH
    public final void LIZ() {
        if (!this.LIZ.d) {
            ALogger.d("VoiceRoomVideoView", "COMPOSER INIT : camera state is ready(EFFECT_INIT_SUCCESS).");
            this.LIZ.e = Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15(this, 36), new AConsumerS180S0000000_15(4));
        }
    }

    public C659500Pn7(C659490Pn6 c659490Pn6) {
        this.LIZ = c659490Pn6;
    }
}
