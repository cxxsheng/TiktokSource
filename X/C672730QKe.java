package X;

import Y.AConsumerS102S0100000_15;
import Y.AConsumerS180S0000000_15;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: X.0QKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672730QKe implements InterfaceC637840OtH {
    public final /* synthetic */ C672720QKd LIZ;

    @Override // X.InterfaceC637840OtH
    public final void onError(int i, int i2) {
    }

    @Override // X.InterfaceC637840OtH
    public final void LIZ() {
        C672720QKd c672720QKd = this.LIZ;
        if (!c672720QKd.l) {
            c672720QKd.f2020m = Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15(this, 22), new AConsumerS180S0000000_15(3));
        }
    }

    public C672730QKe(C672720QKd c672720QKd) {
        this.LIZ = c672720QKd;
    }
}
