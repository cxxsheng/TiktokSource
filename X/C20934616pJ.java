package X;

import Y.AObjectS180S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkReserveBattleDataContext;
import com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage;
import com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20934616pJ {
    public final InterfaceC1487320ohL LIZ;
    public final InterfaceC1641590siA LIZIZ;
    public final InterfaceC20896516jA LIZJ;
    public final InterfaceC1644100smD LIZLLL;
    public final InterfaceC20901816k1 LJ;
    public final Function2<IBattleReserveReserveSettleMessage, PkReserveBattleDataContext, Unit> LJFF;
    public final Function2<IBattleReserveInviteMessage, PkReserveBattleDataContext, Unit> LJI;
    public final CompositeDisposable LJII;
    public final PkReserveBattleDataContext LJIIIIZZ;
    public final AObjectS180S0100000_43 LJIIIZ;
    public final AObjectS180S0100000_43 LJIIJ;

    public final void LIZ() {
        MutableLiveData<IBattleReserveInviteMessage> mutableLiveData;
        MutableLiveData<IBattleReserveReserveSettleMessage> mutableLiveData2;
        this.LJII.dispose();
        PkReserveBattleDataContext pkReserveBattleDataContext = this.LJIIIIZZ;
        if (pkReserveBattleDataContext != null && (mutableLiveData2 = pkReserveBattleDataContext.k) != null) {
            mutableLiveData2.removeObserver(this.LJIIIZ);
        }
        PkReserveBattleDataContext pkReserveBattleDataContext2 = this.LJIIIIZZ;
        if (pkReserveBattleDataContext2 != null && (mutableLiveData = pkReserveBattleDataContext2.l) != null) {
            mutableLiveData.removeObserver(this.LJIIJ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20934616pJ(InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20896516jA interfaceC20896516jA, InterfaceC1644100smD interfaceC1644100smD, InterfaceC20901816k1 interfaceC20901816k1, Function2<? super IBattleReserveReserveSettleMessage, ? super PkReserveBattleDataContext, Unit> showReserveDialog, Function2<? super IBattleReserveInviteMessage, ? super PkReserveBattleDataContext, Unit> showReserveBeInviteDialog) {
        Intrinsics.checkNotNullParameter(showReserveDialog, "showReserveDialog");
        Intrinsics.checkNotNullParameter(showReserveBeInviteDialog, "showReserveBeInviteDialog");
        this.LIZ = interfaceC1487320ohL;
        this.LIZIZ = interfaceC1641590siA;
        this.LIZJ = interfaceC20896516jA;
        this.LIZLLL = interfaceC1644100smD;
        this.LJ = interfaceC20901816k1;
        this.LJFF = showReserveDialog;
        this.LJI = showReserveBeInviteDialog;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJII = compositeDisposable;
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 143);
        this.LJIIIZ = aObjectS180S0100000_43;
        AObjectS180S0100000_43 aObjectS180S0100000_432 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 142);
        this.LJIIJ = aObjectS180S0100000_432;
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 227));
        PkReserveBattleDataContext pkReserveBattleDataContext = (PkReserveBattleDataContext) pairLIZ.getFirst();
        this.LJIIIIZZ = pkReserveBattleDataContext;
        C183Q.LIZ("IPkBattleReserveService", (C1627510sLS) pairLIZ.getFirst());
        DisposableKt.bind((Disposable) pairLIZ.getSecond(), compositeDisposable);
        if (pkReserveBattleDataContext != null) {
            MutableLiveData<IBattleReserveReserveSettleMessage> mutableLiveData = pkReserveBattleDataContext.k;
            if (mutableLiveData != null) {
                mutableLiveData.observeForever(aObjectS180S0100000_43);
            }
            MutableLiveData<IBattleReserveInviteMessage> mutableLiveData2 = pkReserveBattleDataContext.l;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observeForever(aObjectS180S0100000_432);
            }
        }
    }
}
