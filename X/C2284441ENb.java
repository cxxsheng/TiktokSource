package X;

import Y.AObjectS184S0100000_49;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.live.core.network.NetworkStat;

/* renamed from: X.1ENb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2284441ENb<T> extends C0BJH {
    public InterfaceC2284461ENd<T> k;
    public final MutableLiveData<NetworkStat> d = new MutableLiveData<>();
    public final MutableLiveData<NetworkStat> e = new MutableLiveData<>();
    public final MutableLiveData<NetworkStat> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<Integer> i = new MutableLiveData<>();
    public final MutableLiveData<PagedList<T>> j = new MutableLiveData<>();
    public final AObjectS184S0100000_49 l = new AObjectS184S0100000_49(this, 24);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS184S0100000_49 f4798m = new AObjectS184S0100000_49(this, 25);
    public final AObjectS184S0100000_49 n = new AObjectS184S0100000_49(this, 26);
    public final AObjectS184S0100000_49 o = new AObjectS184S0100000_49(this, 27);
    public final AObjectS184S0100000_49 p = new AObjectS184S0100000_49(this, 28);
    public final AObjectS184S0100000_49 q = new AObjectS184S0100000_49(this, 29);
    public final AObjectS184S0100000_49 r = new AObjectS184S0100000_49(this, 30);

    public final void Zk1(InterfaceC2284461ENd<T> interfaceC2284461ENd) {
        InterfaceC2284461ENd<T> interfaceC2284461ENd2 = this.k;
        if (interfaceC2284461ENd2 != null) {
            interfaceC2284461ENd2.LIZ().removeObserver(this.l);
            this.k.LJ().removeObserver(this.f4798m);
            this.k.LIZLLL().removeObserver(this.n);
            this.k.getPageList().removeObserver(this.o);
            this.k.isEmpty().removeObserver(this.p);
            this.k.hasMore().removeObserver(this.q);
            this.k.LIZIZ().removeObserver(this.r);
        }
        this.k = interfaceC2284461ENd;
        if (interfaceC2284461ENd != null) {
            interfaceC2284461ENd.LIZ().observeForever(this.l);
            this.k.LJ().observeForever(this.f4798m);
            this.k.LIZLLL().observeForever(this.n);
            this.k.getPageList().observeForever(this.o);
            this.k.isEmpty().observeForever(this.p);
            this.k.hasMore().observeForever(this.q);
            this.k.LIZIZ().observeForever(this.r);
        }
    }
}
