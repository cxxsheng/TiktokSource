package X;

import Y.AConsumerS133S0100000_46;
import Y.AConsumerS148S0300000_46;
import Y.AConsumerS182S0000000_19;
import Y.AConsumerS290S0200000_46;
import android.util.Pair;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PageKeyedDataSource;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.core.network.NetworkStat;
import com.bytedance.common.utility.Lists;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1AId, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2181241AId<DataKey, V, CacheKey> extends PageKeyedDataSource<DataKey, V> implements InterfaceC2180871AGs {
    public final CacheKey LJFF;
    public final InterfaceC2181301AIj<CacheKey, V> LJI;
    public final InterfaceC2181271AIg<CacheKey, FeedExtra> LJII;
    public final MutableLiveData<NetworkStat> LJIIIIZZ;
    public final MutableLiveData<NetworkStat> LJIIIZ;
    public final MutableLiveData<NetworkStat> LJIIJ;
    public final MutableLiveData<Boolean> LJIIJJI;
    public final MutableLiveData<Boolean> LJIIL;
    public final C2181251AIe<CacheKey, V> LJIILIIL;
    public final long LJIILJJIL;
    public Runnable LJIILL;
    public final CompositeDisposable LJIILLIIL;

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILL(C1AJB c1ajb, C620800OGl c620800OGl) {
    }

    public abstract DataKey LJIJJ(FeedExtra feedExtra);

    @Override // X.InterfaceC2180871AGs
    public final void z2() {
        this.LJIILLIIL.clear();
        LJIIIIZZ(this);
    }

    public final boolean LJIJI() {
        boolean z;
        synchronized (this.LJIILIIL) {
            if (this.LJIILJJIL == this.LJIILIIL.LJIIL.get()) {
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    public AbstractC2181241AId(C2181251AIe<CacheKey, V> c2181251AIe) {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJIILLIIL = compositeDisposable;
        this.LJFF = c2181251AIe.LJIILIIL;
        this.LJI = c2181251AIe.LJIILJJIL;
        this.LJII = c2181251AIe.LJIILL;
        this.LJIIIZ = c2181251AIe.LIZIZ;
        this.LJIIIIZZ = c2181251AIe.LIZ;
        this.LJIIJ = c2181251AIe.LIZJ;
        this.LJIIJJI = c2181251AIe.LIZLLL;
        this.LJIIL = c2181251AIe.LJ;
        this.LJIILIIL = c2181251AIe;
        this.LJIILJJIL = c2181251AIe.LJIIL.incrementAndGet();
        C2181261AIf c2181261AIf = (C2181261AIf) this;
        compositeDisposable.add(c2181251AIe.LJI.subscribe(new AConsumerS133S0100000_46(c2181261AIf, 136), new AConsumerS182S0000000_19(30)));
        compositeDisposable.add(c2181251AIe.LJFF.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS290S0200000_46(c2181261AIf, c2181251AIe, 0), new AConsumerS182S0000000_19(30)));
        compositeDisposable.add(c2181251AIe.LJII.subscribe(new AConsumerS290S0200000_46(c2181261AIf, c2181251AIe, 1)));
        LJ(this);
    }

    public final List<V> LJIJJLI(List<V> list, FeedExtra feedExtra) {
        this.LJII.put(this.LJFF, feedExtra);
        return this.LJI.LIZJ(this.LJFF, new ArrayList(list));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILJJIL(AbstractC620810OGm abstractC620810OGm, C620800OGl c620800OGl) {
        if (this.LJIILIIL.LJIIIIZZ) {
            return;
        }
        this.LJIIIIZZ.postValue(NetworkStat.LOADING);
        this.LJIILL = null;
        this.LJIILLIIL.add(((C2181261AIf) this).LJIIZILJ.bG0(false, (Long) c620800OGl.LIZ).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS290S0200000_46(this, abstractC620810OGm, 2), new AConsumerS148S0300000_46(this, c620800OGl, abstractC620810OGm, 0)));
    }

    @Override // androidx.paging.PageKeyedDataSource
    public final void LJIILLIIL(C621190OHy<DataKey> c621190OHy, PageKeyedDataSource.LoadInitialCallback<DataKey, V> loadInitialCallback) {
        if (!LJIJI()) {
            return;
        }
        boolean z = true;
        if (this.LJIILIIL.LJIIIZ) {
            this.LJIILIIL.LJIIIZ = false;
            this.LJIILIIL.LJIIIIZZ = true;
        }
        boolean z2 = this.LJIILIIL.LJIIJ;
        if (z2) {
            this.LJIIJ.postValue(NetworkStat.LOADING);
        } else {
            this.LJIIIZ.postValue(NetworkStat.LOADING);
        }
        this.LJIIIIZZ.postValue(NetworkStat.LOADING);
        this.LJIIJJI.postValue(Boolean.TRUE);
        this.LJIILL = null;
        List<V> list = this.LJI.get(this.LJFF);
        if (!Lists.isEmpty(list)) {
            FeedExtra feedExtra = this.LJII.get(this.LJFF);
            loadInitialCallback.LIZ(null, LJIJJ(feedExtra), new ArrayList(list));
            if (this.LJIILIIL.LJIIIIZZ) {
                LJIJ(((C2181261AIf) this).LJIIZILJ.bG0(true, null), c621190OHy, loadInitialCallback);
            } else {
                this.LJIIL.postValue(Boolean.FALSE);
                MutableLiveData<Boolean> mutableLiveData = this.LJIIJJI;
                if (LJIJJ(feedExtra) == null) {
                    z = false;
                }
                mutableLiveData.postValue(Boolean.valueOf(z));
                if (z2) {
                    this.LJIIJ.postValue(NetworkStat.LOADED);
                } else {
                    this.LJIIIZ.postValue(NetworkStat.LOADED);
                }
                this.LJIIIIZZ.postValue(NetworkStat.LOADED);
            }
        } else {
            LJIJ(((C2181261AIf) this).LJIIZILJ.bG0(true, null), c621190OHy, loadInitialCallback);
        }
        if (z2) {
            this.LJIILIIL.LJIIJ = false;
        }
    }

    public final void LJIJ(Observable<Pair<List<V>, FeedExtra>> observable, C621190OHy<DataKey> c621190OHy, PageKeyedDataSource.LoadInitialCallback<DataKey, V> loadInitialCallback) {
        if (observable == null) {
            MutableLiveData<NetworkStat> mutableLiveData = this.LJIIIZ;
            NetworkStat networkStat = NetworkStat.LOADED;
            mutableLiveData.postValue(networkStat);
            this.LJIIIIZZ.postValue(networkStat);
            return;
        }
        this.LJIILLIIL.add(observable.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS290S0200000_46(this, loadInitialCallback, 3), new AConsumerS148S0300000_46(this, c621190OHy, loadInitialCallback, 1)));
    }
}
