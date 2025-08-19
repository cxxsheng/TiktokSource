package X;

import Y.AObjectS180S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20885516hO implements C07VH {
    public final InterfaceC20901816k1 a;
    public InterfaceC20912116lg b;
    public final MutableLiveData<AbstractC20930516oe> c;
    public final MutableLiveData<Long> d;
    public final AObjectS180S0100000_43 e;
    public final AObjectS180S0100000_43 f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final void LIZ() {
        MutableLiveData mutableLiveDataIa0;
        LiveData<AbstractC20930516oe> liveDataN61;
        InterfaceC20912116lg interfaceC20912116lg = this.b;
        if (interfaceC20912116lg != null && (liveDataN61 = interfaceC20912116lg.n61()) != null) {
            liveDataN61.removeObserver(this.e);
        }
        InterfaceC20912116lg interfaceC20912116lg2 = this.b;
        if (interfaceC20912116lg2 != null && (mutableLiveDataIa0 = interfaceC20912116lg2.Ia0()) != null) {
            mutableLiveDataIa0.removeObserver(this.f);
        }
        this.c.postValue(C20930716og.LIZLLL);
    }

    public final void LIZIZ() {
        MutableLiveData mutableLiveDataIa0;
        LiveData<AbstractC20930516oe> liveDataN61;
        InterfaceC20912116lg interfaceC20912116lgU1 = this.a.U1();
        this.b = interfaceC20912116lgU1;
        if (interfaceC20912116lgU1 != null && (liveDataN61 = interfaceC20912116lgU1.n61()) != null) {
            liveDataN61.observeForever(this.e);
        }
        InterfaceC20912116lg interfaceC20912116lg = this.b;
        if (interfaceC20912116lg != null && (mutableLiveDataIa0 = interfaceC20912116lg.Ia0()) != null) {
            mutableLiveDataIa0.observeForever(this.f);
        }
    }

    public C20885516hO(InterfaceC20901816k1 linkFakeGlobalService) {
        Intrinsics.checkNotNullParameter(linkFakeGlobalService, "linkFakeGlobalService");
        this.a = linkFakeGlobalService;
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 91);
        this.f = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 92);
    }
}
