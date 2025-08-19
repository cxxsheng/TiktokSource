package Y;

import X.C1620950sAs;
import X.C670730QCm;
import X.C926190a6I;
import X.InterfaceC1611180rv7;
import X.InterfaceC1628400sMt;
import com.bytedance.android.live.context.NewExpContext;
import com.bytedance.android.live.observer.ExpBizPerfObserver;
import com.bytedance.keva.Keva;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;

/* loaded from: classes27.dex */
public class AActionS80S0400000_32 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public static final void run$1(AActionS80S0400000_32 aActionS80S0400000_32) {
        InterfaceC1628400sMt interfaceC1628400sMt = (InterfaceC1628400sMt) aActionS80S0400000_32.l0;
        CompositeDisposable compositeDisposable = (CompositeDisposable) aActionS80S0400000_32.l1;
        interfaceC1628400sMt.VS(new AObjectS199S0200000_32((C926190a6I) aActionS80S0400000_32.l2, (C670730QCm) aActionS80S0400000_32.l3, 12));
        compositeDisposable.dispose();
    }

    public static final void run$2(AActionS80S0400000_32 aActionS80S0400000_32) {
        ObservableEmitter observableEmitter = (ObservableEmitter) aActionS80S0400000_32.l0;
        CompositeDisposable compositeDisposable = (CompositeDisposable) aActionS80S0400000_32.l1;
        Disposable disposable = (Disposable) aActionS80S0400000_32.l2;
        Disposable disposable2 = (Disposable) aActionS80S0400000_32.l3;
        observableEmitter.onComplete();
        compositeDisposable.delete(disposable);
        compositeDisposable.delete(disposable2);
    }

    public static final void run$0(AActionS80S0400000_32 aActionS80S0400000_32) {
        ((NewExpContext) aActionS80S0400000_32.l0).Zk1((ExpBizPerfObserver) aActionS80S0400000_32.l1);
        ((Disposable) aActionS80S0400000_32.l2).dispose();
        ((NewExpContext) aActionS80S0400000_32.l0).j.remove((InterfaceC1611180rv7) aActionS80S0400000_32.l3);
        Keva keva = C1620950sAs.LIZ;
        C1620950sAs.LIZLLL((InterfaceC1611180rv7) aActionS80S0400000_32.l3);
    }

    public AActionS80S0400000_32(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
