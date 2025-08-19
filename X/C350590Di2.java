package X;

import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.data.Action;
import com.bytedance.android.ec.core.data.LoadingStatus;
import com.bytedance.android.ec.core.data.PagingLoadingStatus;
import com.bytedance.android.ec.core.event.EventActionImpl;
import com.bytedance.android.shopping.anchorv3.auction.data.AuctionOfferRecordsRequest;
import com.bytedance.android.shopping.anchorv3.auction.data.AuctionRepository;
import com.bytedance.android.shopping.anchorv3.auction.data.remote.AuctionApi;
import com.bytedance.android.shopping.anchorv3.auction.data.remote.AuctionOfferRecordsResponse;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Di2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C350590Di2 extends BaseViewModel {
    public final AuctionRepository a;
    public C350600Di3<C20591615b5> b;
    public LiveData<PagedList<C20591615b5>> c;
    public LiveData<PagingLoadingStatus> d;
    public LiveData<LoadingStatus> e;
    public final QLiveData<Action<Unit>> f;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1049] */
    public C350590Di2() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = new AuctionRepository(new C104A() { // from class: X.1049
            @Override // X.C104A
            public final Observable<AuctionOfferRecordsResponse> LIZ(AuctionOfferRecordsRequest request) {
                Intrinsics.checkNotNullParameter(request, "request");
                AuctionApi.LIZ.getClass();
                return C104B.LIZIZ.getAuctionOfferRecords(request.getAuctionId(), String.valueOf(request.getOffset()), request.getMetaParam());
            }
        }, this);
        this.f = new QLiveData<>();
    }
}
