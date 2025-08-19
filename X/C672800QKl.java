package X;

import Y.AConsumerS102S0100000_15;
import Y.AConsumerS183S0000000_20;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;

/* renamed from: X.0QKl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672800QKl implements InterfaceC637840OtH {
    public final /* synthetic */ C672760QKh LIZ;

    @Override // X.InterfaceC637840OtH
    public final void onError(int i, int i2) {
    }

    @Override // X.InterfaceC637840OtH
    public final void LIZ() {
        C672760QKh c672760QKh = this.LIZ;
        if (!c672760QKh.o) {
            c672760QKh.q = Observable.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15(this, 19), new AConsumerS183S0000000_20(0));
        }
    }

    public C672800QKl(C672760QKh c672760QKh) {
        this.LIZ = c672760QKh;
    }
}
