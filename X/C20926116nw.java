package X;

import Y.AObjectS180S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkPrecisionMatchDataContext;
import com.bytedance.android.livesdk.link.model.ILinkMicBattlePrecisionMatchMessage;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16nw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20926116nw {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC1487320ohL LIZIZ;
    public final InterfaceC20901816k1 LIZJ;
    public final InterfaceC1641590siA LIZLLL;
    public final InterfaceC20897816jN LJ;
    public final Function1<PkPrecisionMatchDataContext, Unit> LJFF;
    public final CompositeDisposable LJI;
    public final PkPrecisionMatchDataContext LJII;
    public final AObjectS180S0100000_43 LJIIIIZZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C20926116nw(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20897816jN interfaceC20897816jN, Function1<? super PkPrecisionMatchDataContext, Unit> showDialog) {
        MutableLiveData<ILinkMicBattlePrecisionMatchMessage> mutableLiveData;
        Intrinsics.checkNotNullParameter(showDialog, "showDialog");
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = interfaceC1487320ohL;
        this.LIZJ = interfaceC20901816k1;
        this.LIZLLL = interfaceC1641590siA;
        this.LJ = interfaceC20897816jN;
        this.LJFF = showDialog;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJI = compositeDisposable;
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 140);
        this.LJIIIIZZ = aObjectS180S0100000_43;
        Pair pairLIZ = C183P.LIZ(new AObjectS521S0100000_43(this, 226));
        PkPrecisionMatchDataContext pkPrecisionMatchDataContext = (PkPrecisionMatchDataContext) pairLIZ.getFirst();
        this.LJII = pkPrecisionMatchDataContext;
        C183Q.LIZ("IPKPrecisionMatchService", (C1627510sLS) pairLIZ.getFirst());
        compositeDisposable.add((Disposable) pairLIZ.getSecond());
        if (pkPrecisionMatchDataContext != null && (mutableLiveData = pkPrecisionMatchDataContext.w) != null) {
            mutableLiveData.observeForever(aObjectS180S0100000_43);
        }
    }
}
