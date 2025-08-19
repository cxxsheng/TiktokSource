package X;

import Y.AObjectS166S0100000_29;
import Y.AObjectS180S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16h6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20883716h6 implements C07VH {
    public final InterfaceC20901816k1 a;
    public final MutableLiveData<AbstractC20930616of> b;
    public final MutableLiveData<IBaseUser> c;
    public final MutableLiveData<Long> d;
    public final MutableLiveData<String> e;
    public final AObjectS180S0100000_43 f;
    public final AObjectS180S0100000_43 g;
    public final AObjectS166S0100000_29 h;
    public final AObjectS166S0100000_29 i;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final InterfaceC20912116lg LIZ() {
        return this.a.U1();
    }

    public final void LIZIZ() {
        LiveData<String> battleEffectInfo;
        MutableLiveData mutableLiveDataIa0;
        MutableLiveData mutableLiveDataR3;
        LiveData<AbstractC20930516oe> liveDataN61;
        InterfaceC20912116lg interfaceC20912116lgLIZ = LIZ();
        if (interfaceC20912116lgLIZ != null && (liveDataN61 = interfaceC20912116lgLIZ.n61()) != null) {
            liveDataN61.observeForever(this.f);
        }
        InterfaceC20905916kg interfaceC20905916kgLJII = this.a.h().LJII();
        if (interfaceC20905916kgLJII != null && (mutableLiveDataR3 = interfaceC20905916kgLJII.R3()) != null) {
            mutableLiveDataR3.observeForever(this.g);
        }
        InterfaceC20912116lg interfaceC20912116lgLIZ2 = LIZ();
        if (interfaceC20912116lgLIZ2 != null && (mutableLiveDataIa0 = interfaceC20912116lgLIZ2.Ia0()) != null) {
            mutableLiveDataIa0.observeForever(this.h);
        }
        InterfaceC20912116lg interfaceC20912116lgLIZ3 = LIZ();
        if (interfaceC20912116lgLIZ3 != null && (battleEffectInfo = interfaceC20912116lgLIZ3.getBattleEffectInfo()) != null) {
            battleEffectInfo.observeForever(this.i);
        }
    }

    public C20883716h6(InterfaceC20901816k1 linkFakeGlobalService) {
        Intrinsics.checkNotNullParameter(linkFakeGlobalService, "linkFakeGlobalService");
        this.a = linkFakeGlobalService;
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 95);
        this.g = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 94);
        this.h = new AObjectS166S0100000_29(this, 288);
        this.i = new AObjectS166S0100000_29(this, 287);
    }
}
