package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315550CIk extends C0CHR {
    public final InterfaceC315330CHo b;
    public final C315540CIj c = new C315300CHl() { // from class: X.0CIj
        @Override // X.C315300CHl, X.C0CLD
        public final void LJ(String str) {
            super.LJ(str);
            if (!C309430Bxq.LJJI()) {
                C315550CIk c315550CIk = this.LIZ;
                c315550CIk.e = true;
                c315550CIk.LIZ().LIZLLL(true);
                this.LIZ.LJ();
            }
        }
    };
    public Disposable d;
    public boolean e;

    @Override // X.C0CHV
    public final void detach() {
        InterfaceC315330CHo interfaceC315330CHo = this.b;
        if (interfaceC315330CHo != null) {
            interfaceC315330CHo.LJJIIJZLJL(this.c);
        }
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C0CHV
    public final void LIZIZ() {
        InterfaceC315330CHo interfaceC315330CHo = this.b;
        if (interfaceC315330CHo != null) {
            interfaceC315330CHo.LJJJZ(this.c);
        }
        if (C309430Bxq.LJJI()) {
            Observable<Long> observableTimer = Observable.timer(C0Q6W.LJJJJZ(), TimeUnit.SECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.d = observableTimer.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 274), 126));
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0CIj] */
    public C315550CIk(C0CBI c0cbi) {
        this.b = c0cbi;
    }

    @Override // X.C0CHR, X.C0CHV
    public final C315210CHc LIZJ(List<C0CI6> oldMergeDataList) {
        Intrinsics.checkNotNullParameter(oldMergeDataList, "oldMergeDataList");
        boolean z = this.e;
        if (z) {
            this.e = false;
        }
        return new C315210CHc(z, oldMergeDataList, null);
    }
}
