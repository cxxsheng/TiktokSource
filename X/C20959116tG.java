package X;

import Y.AActionS602S0100000_43;
import Y.AObjectS180S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdk.link.model.IBreakthroughInfo;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16tG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20959116tG extends C1627510sLS implements InterfaceC20966416uR {
    public final LiveData<C20965616uJ> b;
    public final LiveData<C20965616uJ> c;
    public final Function0<AbstractC20930516oe> d;
    public final LiveData<AbstractC20896216j7> e;
    public final CompositeDisposable f;
    public final MutableLiveData<AbstractC20966716uU> g;
    public final MutableLiveData h;
    public final MutableLiveData<IBreakthroughInfo> i;
    public final MutableLiveData j;
    public final C20959216tH k;
    public final AObjectS180S0100000_43 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS180S0100000_43 f4332m;

    @Override // X.InterfaceC20966416uR
    public final LiveData<AbstractC20966716uU> getPlayState() {
        return this.h;
    }

    @Override // X.InterfaceC20966416uR
    public final void resetState() {
        this.g.setValue(C20966616uT.LIZIZ);
    }

    @Override // X.InterfaceC20966416uR
    public final C20965616uJ y6() {
        return this.b.getValue();
    }

    public final void Zk1(boolean z, C20912516lk c20912516lk) {
        IBreakthroughInfo iBreakthroughInfo;
        if (this.h.getValue() instanceof C20966616uT) {
            return;
        }
        MutableLiveData<IBreakthroughInfo> mutableLiveData = this.i;
        if (c20912516lk != null) {
            iBreakthroughInfo = c20912516lk.LJIIIIZZ;
        } else {
            iBreakthroughInfo = null;
        }
        mutableLiveData.setValue(iBreakthroughInfo);
        this.k.LIZ(C20960416tT.LIZ);
    }

    public C20959116tG(NextLiveData scoreData, MutableLiveData scoreUpdateByMsg, AObjectS521S0100000_43 getCurrentState, MutableLiveData pkSideEffect) {
        Intrinsics.checkNotNullParameter(scoreData, "scoreData");
        Intrinsics.checkNotNullParameter(scoreUpdateByMsg, "scoreUpdateByMsg");
        Intrinsics.checkNotNullParameter(getCurrentState, "getCurrentState");
        Intrinsics.checkNotNullParameter(pkSideEffect, "pkSideEffect");
        this.b = scoreData;
        this.c = scoreUpdateByMsg;
        this.d = getCurrentState;
        this.e = pkSideEffect;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.f = compositeDisposable;
        MutableLiveData<AbstractC20966716uU> mutableLiveData = new MutableLiveData<>();
        this.g = mutableLiveData;
        this.h = mutableLiveData;
        MutableLiveData<IBreakthroughInfo> mutableLiveData2 = new MutableLiveData<>();
        this.i = mutableLiveData2;
        this.j = mutableLiveData2;
        this.k = new C20959216tH(new AObjectS332S0100000_43(this, 393));
        this.l = new AObjectS180S0100000_43(this, 123);
        AObjectS180S0100000_43 aObjectS180S0100000_43 = new AObjectS180S0100000_43(this, 124);
        this.f4332m = aObjectS180S0100000_43;
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 38)), compositeDisposable);
        scoreUpdateByMsg.observeForever(aObjectS180S0100000_43);
    }
}
