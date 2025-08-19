package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.shopping.anchorv3.auction.AnchorV3AuctionOfferRecordsFragment;
import com.bytedance.android.shopping.anchorv3.auction.data.remote.AuctionOfferRecordsPagingDataSource;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GiG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2343891GiG extends C1AJ9<Integer, C20591615b5> {
    public final AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams LIZ;
    public final C104A LIZIZ;
    public final IDisposableScope LIZJ;
    public final MutableLiveData<AuctionOfferRecordsPagingDataSource> LIZLLL;

    @Override // X.C1AJ9
    public final C1AJ8<Integer, C20591615b5> LIZ() {
        AuctionOfferRecordsPagingDataSource auctionOfferRecordsPagingDataSource = new AuctionOfferRecordsPagingDataSource(this.LIZ, this.LIZIZ, this.LIZJ);
        this.LIZLLL.postValue(auctionOfferRecordsPagingDataSource);
        return auctionOfferRecordsPagingDataSource;
    }

    public C2343891GiG(AnchorV3AuctionOfferRecordsFragment.OfferRecordsParams offerRecordsParams, C104A remoteDataSource, IDisposableScope disposableScope) {
        Intrinsics.checkNotNullParameter(offerRecordsParams, "offerRecordsParams");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = offerRecordsParams;
        this.LIZIZ = remoteDataSource;
        this.LIZJ = disposableScope;
        this.LIZLLL = new MutableLiveData<>();
    }
}
