package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sJB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1626100sJB implements InterfaceC1626220sJN {
    public final DataCenter LIZ;
    public final Long LIZIZ;
    public final int LIZJ;
    public Disposable LIZLLL;
    public final CompositeDisposable LJ = new CompositeDisposable();
    public InterfaceC1626180sJJ LJFF;

    @Override // X.InterfaceC1626220sJN
    public void startObserve() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJ.clear();
    }

    @Override // X.InterfaceC1626220sJN
    public final void reset() {
        Disposable disposable = this.LIZLLL;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.LJ.clear();
    }

    @Override // X.InterfaceC1626220sJN
    public final void LIZIZ(AbstractC1626110sJC commonCardObserver) {
        Intrinsics.checkNotNullParameter(commonCardObserver, "commonCardObserver");
        this.LJFF = commonCardObserver;
    }

    public final void LIZJ(int i) {
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            C1624220sG9 c1624220sG9 = new C1624220sG9("livesdk_common_card_trigger");
            c1624220sG9.LIZIZ(Integer.valueOf(i), "card_type");
            c1624220sG9.LIZIZ(LIZ().getDesc(), "trigger_name");
            c1624220sG9.LIZIZ(this.LIZIZ, "trigger_value");
            interfaceC1623900sFdLIZ.LJ(c1624220sG9.LIZ());
        }
        InterfaceC1626180sJJ interfaceC1626180sJJ = this.LJFF;
        if (interfaceC1626180sJJ != null) {
            interfaceC1626180sJJ.LIZ(Integer.valueOf(i));
        }
    }

    public AbstractC1626100sJB(DataCenter dataCenter, Long l, int i) {
        this.LIZ = dataCenter;
        this.LIZIZ = l;
        this.LIZJ = i;
    }
}
