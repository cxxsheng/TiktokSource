package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.LivePagedListBuilder;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.network.NetworkStat;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: X.1AIe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2181251AIe<CacheKey, V> implements InterfaceC970450bFg<V> {
    public static final C1AJW LJIJ;
    public CacheKey LJIILIIL;
    public InterfaceC2181301AIj<CacheKey, V> LJIILJJIL;
    public InterfaceC2181271AIg<CacheKey, FeedExtra> LJIILL;
    public InterfaceC19895912mA<V> LJIIZILJ;
    public final MutableLiveData<NetworkStat> LIZ = new MutableLiveData<>();
    public final MutableLiveData<NetworkStat> LIZIZ = new MutableLiveData<>();
    public final MutableLiveData<NetworkStat> LIZJ = new MutableLiveData<>();
    public final MutableLiveData<Boolean> LIZLLL = new MutableLiveData<>();
    public final MutableLiveData<Boolean> LJ = new MutableLiveData<>();
    public final PublishSubject<Object> LJFF = PublishSubject.create();
    public final PublishSubject<Object> LJI = PublishSubject.create();
    public final PublishSubject<Object> LJII = PublishSubject.create();
    public volatile boolean LJIIIIZZ = false;
    public volatile boolean LJIIIZ = false;
    public volatile boolean LJIIJ = false;
    public final MutableLiveData<Integer> LJIIJJI = new MutableLiveData<>();
    public final AtomicLong LJIIL = new AtomicLong(0);
    public C1AJW LJIILLIIL = LJIJ;

    static {
        C0NTU c0ntu = new C0NTU();
        c0ntu.LIZLLL = false;
        c0ntu.LIZIZ(12);
        c0ntu.LIZIZ = 12;
        LJIJ = c0ntu.LIZ();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1AIi] */
    public final C2181291AIi LIZ() {
        C1AJ9<Long, Object> c1aj9 = new C1AJ9<Long, Object>() { // from class: X.1AIc
            @Override // X.C1AJ9
            public final C1AJ8<Long, Object> LIZ() {
                return new C2181261AIf(this.LIZ);
            }
        };
        final MutableLiveData<Boolean> mutableLiveData = this.LIZLLL;
        final MutableLiveData<Boolean> mutableLiveData2 = this.LJ;
        C1AJV<V> c1ajv = new C1AJV<V>(mutableLiveData, mutableLiveData2) { // from class: X.0i7v
            public final MutableLiveData<Boolean> LIZ;
            public final MutableLiveData<Boolean> LIZIZ;

            @Override // X.C1AJV
            public final void LIZ() {
                this.LIZ.postValue(Boolean.FALSE);
            }

            @Override // X.C1AJV
            public final void LIZJ() {
                this.LIZIZ.postValue(Boolean.TRUE);
            }

            {
                this.LIZ = new MutableLiveData<>();
                this.LIZIZ = new MutableLiveData<>();
                this.LIZ = mutableLiveData;
                this.LIZIZ = mutableLiveData2;
            }
        };
        LivePagedListBuilder livePagedListBuilder = new LivePagedListBuilder(c1aj9, this.LJIILLIIL);
        livePagedListBuilder.LIZLLL = c1ajv;
        final LiveData liveDataLIZ = livePagedListBuilder.LIZ();
        return new C2181281AIh<T>(this, liveDataLIZ) { // from class: X.1AIi
            public final InterfaceC2181301AIj<CacheKey, T> LJIIJJI;
            public final CacheKey LJIIL;

            @Override // X.C2181281AIh, X.InterfaceC2284461ENd
            public final int size() {
                return this.LJIIJJI.LJFF(this.LJIIL);
            }

            @Override // X.C2181281AIh, X.InterfaceC2284461ENd
            public final int LJFF(FeedItem feedItem) {
                return this.LJIIJJI.LIZ(this.LJIIL, feedItem);
            }

            @Override // X.C2181281AIh, X.InterfaceC2284461ENd
            public final T get(int i) {
                return this.LJIIJJI.LJ(this.LJIIL, i);
            }

            @Override // X.C2181281AIh, X.InterfaceC2284461ENd
            public final void remove(T t2) {
                this.LJIIJJI.LJI(this.LJIIL, t2);
                update();
            }

            {
                this.LJIIL = this.LJIILIIL;
                this.LJIIJJI = this.LJIILJJIL;
            }
        };
    }
}
