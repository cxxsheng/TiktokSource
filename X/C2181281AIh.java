package X;

import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.network.NetworkStat;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import io.reactivex.subjects.PublishSubject;

/* renamed from: X.1AIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2181281AIh<T> implements InterfaceC2284461ENd<T> {
    public final LiveData<PagedList<T>> LIZ;
    public final MutableLiveData<NetworkStat> LIZIZ;
    public final MutableLiveData<NetworkStat> LIZJ;
    public final MutableLiveData<NetworkStat> LIZLLL;
    public final MutableLiveData<Boolean> LJ;
    public final PublishSubject<Object> LJFF;
    public final PublishSubject<Object> LJI;
    public final PublishSubject<Object> LJII;
    public final MutableLiveData<Integer> LJIIIIZZ;
    public final MutableLiveData<Boolean> LJIIIZ;
    public final PublishSubject<Pair<String, String>> LJIIJ = PublishSubject.create();

    @Override // X.InterfaceC2284461ENd
    public final MutableLiveData LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2284461ENd
    public final MutableLiveData LIZIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC2284461ENd
    public final MutableLiveData LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2284461ENd
    public final MutableLiveData LJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2284461ENd
    public final LiveData<PagedList<T>> getPageList() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2284461ENd
    public final MutableLiveData hasMore() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC2284461ENd
    public final MutableLiveData isEmpty() {
        return this.LJ;
    }

    @Override // X.InterfaceC2284461ENd
    public final void refresh() {
        this.LJFF.onNext(RxUtil.LIZLLL);
    }

    @Override // X.InterfaceC2284461ENd
    public final void retry() {
        this.LJI.onNext(RxUtil.LIZLLL);
    }

    @Override // X.InterfaceC2284461ENd
    public int size() {
        throw new RuntimeException("unsupported operation");
    }

    @Override // X.InterfaceC2284461ENd
    public final void update() {
        this.LJII.onNext(RxUtil.LIZLLL);
    }

    @Override // X.InterfaceC2284461ENd
    public int LJFF(FeedItem feedItem) {
        throw new RuntimeException("unsupported operation");
    }

    @Override // X.InterfaceC2284461ENd
    public T get(int i) {
        throw new RuntimeException("unsupported operation");
    }

    @Override // X.InterfaceC2284461ENd
    public void remove(T t2) {
        throw new RuntimeException("unsupported operation");
    }

    @Override // X.InterfaceC2284461ENd
    public final void LIZJ(int i) {
        this.LJIIIIZZ.setValue(Integer.valueOf(i));
    }

    @Override // X.InterfaceC2284461ENd
    public final void Sf(String str, String str2) {
        this.LJIIJ.onNext(new Pair<>(str, str2));
    }

    public C2181281AIh(InterfaceC970450bFg<T> interfaceC970450bFg, LiveData<PagedList<T>> liveData) {
        this.LIZIZ = ((C2181251AIe) interfaceC970450bFg).LIZ;
        C2181251AIe c2181251AIe = (C2181251AIe) interfaceC970450bFg;
        this.LIZJ = c2181251AIe.LIZIZ;
        this.LIZLLL = c2181251AIe.LIZJ;
        this.LJIIIZ = c2181251AIe.LIZLLL;
        this.LJFF = c2181251AIe.LJFF;
        this.LJI = c2181251AIe.LJI;
        this.LJII = c2181251AIe.LJII;
        this.LIZ = liveData;
        this.LJ = c2181251AIe.LJ;
        this.LJIIIIZZ = c2181251AIe.LJIIJJI;
    }
}
