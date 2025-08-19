package X;

import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.store.common.param.StoreV2RequestParam;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductListResponseVO;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598410NSi extends AbstractC598480NSp {
    public final StoreV2RequestParam LIZ;
    public final C602430NdG<List<C598460NSn>> LIZIZ;
    public final C602430NdG<List<C0NR5>> LIZJ;
    public final QLiveData<LoadStatus> LIZLLL;
    public final C602430NdG<String> LJ;
    public final IDisposableScope LJFF;
    public final Function1<StoreV2ProductListResponseVO, Unit> LJI;
    public final QLiveData<C598360NSd> LJII;

    @Override // X.C1AJ9
    public final C1AJ8<Integer, AbstractC10715040w> LIZ() {
        C598360NSd c598360NSd = new C598360NSd(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI);
        this.LJII.postValue(c598360NSd);
        return c598360NSd;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C598410NSi(StoreV2RequestParam reqParam, C602430NdG<List<C598460NSn>> c602430NdG, C602430NdG<List<C0NR5>> c602430NdG2, QLiveData<LoadStatus> loadStatus, C602430NdG<String> c602430NdG3, IDisposableScope disposableScope, Function1<? super StoreV2ProductListResponseVO, Unit> function1) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = reqParam;
        this.LIZIZ = c602430NdG;
        this.LIZJ = c602430NdG2;
        this.LIZLLL = loadStatus;
        this.LJ = c602430NdG3;
        this.LJFF = disposableScope;
        this.LJI = function1;
        this.LJII = new QLiveData<>();
    }
}
