package X;

import X.C2341711Gek;
import X.C2341741Gen;
import X.C2342481Gfz;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import androidx.paging.PositionalDataSource;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.repository.GoodsShelvesRepository;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS324S0300000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Gek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341711Gek extends PositionalDataSource<C2342481Gfz> {
    public final String LIZJ;
    public final C2341811Geu LIZLLL;
    public final C2341561GeV LJ;
    public final LiveGoodsShelvesViewModel LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public Lambda LJIIIZ;
    public Lambda LJIIJ;

    public final void LJIILIIL(PositionalDataSource.LoadRangeCallback<C2342481Gfz> loadRangeCallback, List<C2342481Gfz> list) {
        try {
            loadRangeCallback.LIZ(list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.goo1.vie1.LiveLocalLifeShelfDataSource", "safeOnResult", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("LiveLocalLifeShelfDataSource", "分页加载出错", th);
        }
    }

    @Override // androidx.paging.PositionalDataSource
    public final void LJIIJJI(final PositionalDataSource.LoadRangeParams params, final PositionalDataSource.LoadRangeCallback<C2342481Gfz> callback) {
        int i;
        final boolean z;
        int iCoerceAtLeast;
        int iCoerceAtMost;
        PagedList<C2342481Gfz> value;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        int i2 = params.startPosition;
        LiveData<PagedList<C2342481Gfz>> liveData = this.LJFF.H;
        if (liveData != null && (value = liveData.getValue()) != null) {
            i = value.e.d;
        } else {
            i = 0;
        }
        if (i2 >= i) {
            z = true;
            iCoerceAtLeast = this.LJIIIIZZ;
            if (iCoerceAtLeast < 0) {
                LJIILIIL(callback, CollectionsKt__CollectionsKt.emptyList());
                return;
            }
            iCoerceAtMost = params.loadSize;
        } else {
            z = false;
            int i3 = this.LJI;
            if (i3 <= 0) {
                LJIILIIL(callback, CollectionsKt__CollectionsKt.emptyList());
                return;
            } else {
                iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(i3 - this.LIZLLL.LJIIIIZZ, 0);
                iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.LIZLLL.LJIIIIZZ, this.LJI);
            }
        }
        this.LIZLLL.LJI = 4;
        if (!this.LJFF.Yk1(new C2341891Gf2(2))) {
            if (z) {
                this.LJIIIZ = new ALambdaS324S0300000_51(this, (C2341711Gek) params, (PositionalDataSource.LoadRangeParams) callback, (PositionalDataSource.LoadRangeCallback<C2342481Gfz>) 31);
                return;
            } else {
                this.LJIIJ = new ALambdaS324S0300000_51(this, (C2341711Gek) params, (PositionalDataSource.LoadRangeParams) callback, (PositionalDataSource.LoadRangeCallback<C2342481Gfz>) 32);
                return;
            }
        }
        if (z) {
            this.LJFF.N.postValue(Boolean.TRUE);
        } else {
            this.LJFF.P.postValue(Boolean.TRUE);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("request_reason", "load_page");
        final int i4 = iCoerceAtLeast;
        GoodsShelvesRepository.LIZIZ(this.LJFF.G, iCoerceAtLeast, iCoerceAtMost, false, 1, null, null, new InterfaceC2341641Ged() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveLocalLifeShelfDataSource$getRangeLiveGoodsShelvesList$3
            @Override // X.InterfaceC2341641Ged
            public final void onLoadFailed() {
                if (z) {
                    C2341711Gek c2341711Gek = this.LIZ;
                    c2341711Gek.LJIIIZ = new ALambdaS324S0300000_51(c2341711Gek, (C2341711Gek) params, (PositionalDataSource.LoadRangeParams) callback, (PositionalDataSource.LoadRangeCallback<C2342481Gfz>) 33);
                    this.LIZ.LJFF.N.postValue(Boolean.FALSE);
                } else {
                    C2341711Gek c2341711Gek2 = this.LIZ;
                    c2341711Gek2.LJIIJ = new ALambdaS324S0300000_51(c2341711Gek2, (C2341711Gek) params, (PositionalDataSource.LoadRangeParams) callback, (PositionalDataSource.LoadRangeCallback<C2342481Gfz>) 34);
                    this.LIZ.LJFF.P.postValue(Boolean.FALSE);
                }
            }

            @Override // X.InterfaceC2341641Ged
            public final void LIZ(C2341741Gen pagingResponse) {
                int selectedTabId;
                int nextOffset;
                int total;
                Intrinsics.checkNotNullParameter(pagingResponse, "pagingResponse");
                LiveGoodsShelvesViewModel liveGoodsShelvesViewModel = this.LIZ.LJFF;
                LiveGoodsShelvesResponse liveGoodsShelvesResponse = pagingResponse.e;
                if (liveGoodsShelvesResponse != null) {
                    selectedTabId = liveGoodsShelvesResponse.getSelectedTabId();
                } else {
                    selectedTabId = -1;
                }
                if (!liveGoodsShelvesViewModel.gl1(selectedTabId)) {
                    return;
                }
                if (!z) {
                    C2341711Gek c2341711Gek = this.LIZ;
                    c2341711Gek.LJI = i4;
                    c2341711Gek.LJFF.P.postValue(Boolean.FALSE);
                } else {
                    C2341711Gek c2341711Gek2 = this.LIZ;
                    LiveGoodsShelvesResponse liveGoodsShelvesResponse2 = pagingResponse.e;
                    if (liveGoodsShelvesResponse2 != null) {
                        nextOffset = liveGoodsShelvesResponse2.getNextOffset();
                    } else {
                        nextOffset = -1;
                    }
                    c2341711Gek2.LJIIIIZZ = nextOffset;
                    this.LIZ.LJFF.N.postValue(Boolean.FALSE);
                }
                int i5 = this.LIZ.LJIIIIZZ;
                LiveGoodsShelvesResponse liveGoodsShelvesResponse3 = pagingResponse.e;
                if (liveGoodsShelvesResponse3 != null) {
                    total = liveGoodsShelvesResponse3.getTotal();
                } else {
                    total = 0;
                }
                if (i5 >= total) {
                    this.LIZ.LJIIIIZZ = -1;
                }
                this.LIZ.LJIILIIL(callback, pagingResponse.l);
            }
        }, linkedHashMap, 48);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01df  */
    @Override // androidx.paging.PositionalDataSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(androidx.paging.PositionalDataSource.LoadInitialParams r23, androidx.paging.PositionalDataSource.LoadInitialCallback<X.C2342481Gfz> r24) {
        /*
            Method dump skipped, instructions count: 561
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2341711Gek.LJIIJ(androidx.paging.PositionalDataSource$LoadInitialParams, androidx.paging.PositionalDataSource$LoadInitialCallback):void");
    }

    public final void LJIIL(PositionalDataSource.LoadInitialCallback<C2342481Gfz> loadInitialCallback, List<C2342481Gfz> list, int i) {
        MutableLiveData<Boolean> mutableLiveData = this.LJFF.d;
        Boolean bool = Boolean.FALSE;
        mutableLiveData.postValue(bool);
        this.LJFF.e.postValue(bool);
        try {
            loadInitialCallback.LIZ(i, list);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.goo1.vie1.LiveLocalLifeShelfDataSource", "safeOnResult", "java/lang/Throwable", ProfileManager.VERSION);
            ALog.e("LiveLocalLifeShelfDataSource", "分页加载出错", th);
        }
    }

    public C2341711Gek(String uniqueKey, C2341811Geu requestParams, C2341561GeV localDataSource, LiveGoodsShelvesViewModel shelfViewModel) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(shelfViewModel, "shelfViewModel");
        this.LIZJ = uniqueKey;
        this.LIZLLL = requestParams;
        this.LJ = localDataSource;
        this.LJFF = shelfViewModel;
        LJ(new InterfaceC2180871AGs() { // from class: X.1Gex
            @Override // X.InterfaceC2180871AGs
            public final void z2() {
                C2341711Gek c2341711Gek = this.LIZ;
                c2341711Gek.LJIIIZ = null;
                c2341711Gek.LJIIJ = null;
                MutableLiveData<Boolean> mutableLiveData = c2341711Gek.LJFF.N;
                Boolean bool = Boolean.FALSE;
                mutableLiveData.postValue(bool);
                this.LIZ.LJFF.P.postValue(bool);
                Iterator<Disposable> it = this.LIZ.LJFF.G.LIZLLL.iterator();
                while (it.hasNext()) {
                    Disposable next = it.next();
                    if (next != null && !next.isDisposed()) {
                        next.dispose();
                    }
                }
            }
        });
    }
}
