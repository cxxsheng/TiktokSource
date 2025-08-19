package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailRequestType;
import com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* renamed from: X.0M0G, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M0G implements IDetailDataContext {
    public final Function0<C1351240l9r> LIZ;
    public DetailDataEvent LIZIZ;
    public final MutableSharedFlow<DetailDataEvent> LIZJ;
    public final MutableLiveData<DetailDataEvent> LIZLLL;
    public final MutableLiveData<Long> LJ;

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext
    public final DetailDataEvent currentData() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext
    public final MutableLiveData y0() {
        return this.LIZLLL;
    }

    public final C1351240l9r LIZ() {
        return this.LIZ.invoke();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext
    public final void LLILZLL() {
        C1351240l9r c1351240l9rLIZ = LIZ();
        if (c1351240l9rLIZ != null) {
            c1351240l9rLIZ.aW(1);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext
    public final void x0() {
        C1351240l9r c1351240l9rLIZ;
        C1351240l9r c1351240l9rLIZ2 = LIZ();
        if (c1351240l9rLIZ2 != null && c1351240l9rLIZ2.isViewValid() && (c1351240l9rLIZ = LIZ()) != null) {
            c1351240l9rLIZ.wV();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0M0G(Function0<? extends C1351240l9r> detailPageFragmentGetter) {
        Intrinsics.checkNotNullParameter(detailPageFragmentGetter, "detailPageFragmentGetter");
        this.LIZ = detailPageFragmentGetter;
        this.LIZIZ = new DetailDataEvent(CollectionsKt__CollectionsKt.emptyList(), DetailRequestType.NONE, false, false);
        this.LIZJ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.LIZLLL = new MutableLiveData<>(this.LIZIZ);
        this.LJ = new MutableLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext
    public final void C0(boolean z) {
        C1351240l9r c1351240l9rLIZ = LIZ();
        if (c1351240l9rLIZ != null && c1351240l9rLIZ.isViewValid()) {
            if (z) {
                C1351240l9r c1351240l9rLIZ2 = LIZ();
                if (c1351240l9rLIZ2 != null) {
                    c1351240l9rLIZ2.VE();
                    return;
                }
                return;
            }
            C1351240l9r c1351240l9rLIZ3 = LIZ();
            if (c1351240l9rLIZ3 == null) {
                return;
            }
            c1351240l9rLIZ3.onLoadMore();
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext
    public final boolean A0(String sourceKey, List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        C1351240l9r c1351240l9rLIZ = LIZ();
        if (c1351240l9rLIZ == null) {
            return false;
        }
        return c1351240l9rLIZ.SV(0, sourceKey, awemeList);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext
    public final boolean B0(C0LO7 detailDeleteParam, String sourceKey) {
        Intrinsics.checkNotNullParameter(detailDeleteParam, "detailDeleteParam");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        C1351240l9r c1351240l9rLIZ = LIZ();
        if (c1351240l9rLIZ != null && c1351240l9rLIZ.KV().LJIIL().LIZJ) {
            return c1351240l9rLIZ.KV().LJIIIIZZ(detailDeleteParam, sourceKey);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.data.IDetailDataContext
    public final boolean z0(int i, String sourceKey, List awemeList) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(sourceKey, "sourceKey");
        C1351240l9r c1351240l9rLIZ = LIZ();
        if (c1351240l9rLIZ != null && c1351240l9rLIZ.KV().LJIIL().LJ) {
            return c1351240l9rLIZ.KV().LJJIII(i, sourceKey, awemeList);
        }
        return false;
    }
}
