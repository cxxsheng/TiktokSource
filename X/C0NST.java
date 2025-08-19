package X;

import androidx.paging.PositionalDataSource;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NST, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0NST<V> extends PositionalDataSource<V> {
    public final QLiveData<LoadStatus> LIZJ;

    public boolean LJIIL() {
        return true;
    }

    public abstract void LJIILIIL(PositionalDataSource.LoadInitialParams loadInitialParams, C0NSU<V> c0nsu);

    public abstract void LJIILJJIL(PositionalDataSource.LoadRangeParams loadRangeParams, C0NS3<V> c0ns3);

    public C0NST(QLiveData<LoadStatus> loadStatus) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        this.LIZJ = loadStatus;
    }

    @Override // androidx.paging.PositionalDataSource
    public final void LJIIJ(PositionalDataSource.LoadInitialParams params, PositionalDataSource.LoadInitialCallback<V> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZJ.postValue(LoadStatus.Initialize);
        QLiveData<LoadStatus> loadStatus = this.LIZJ;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        LJIILIIL(params, new C0NSU<>(callback, loadStatus));
    }

    @Override // androidx.paging.PositionalDataSource
    public final void LJIIJJI(PositionalDataSource.LoadRangeParams params, PositionalDataSource.LoadRangeCallback<V> callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LJIIL()) {
            this.LIZJ.postValue(LoadStatus.LoadMoreIn);
        }
        QLiveData<LoadStatus> loadStatus = this.LIZJ;
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        LJIILJJIL(params, new C0NS3<>((C1AJI) callback, loadStatus));
    }
}
