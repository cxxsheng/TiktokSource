package X;

import Y.AConsumerS97S0100000_9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.commercialize.coupon.api.CouponApi;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponListResponse;
import com.ss.android.ugc.aweme.commercialize.coupon.model.WalletCouponInfo;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0G1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C413080G1n extends AbstractC1023460cdB<WalletCouponInfo, C0BI8<CouponListResponse>> {
    public int b;
    public final int f;
    public Disposable g;
    public final List<WalletCouponInfo> a = new ArrayList();
    public int c = 1;
    public int d = 0;
    public boolean e = false;

    @Override // X.AbstractC1023460cdB
    public final List<WalletCouponInfo> getItems() {
        return this.a;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        if (this.b > this.d) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        fetchList(1);
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (objArr != null && objArr.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        int i = this.c + 1;
        this.c = i;
        fetchList(i);
    }

    public C413080G1n(boolean z) {
        this.f = z ? 1 : 4;
    }

    public final void fetchList(int i) {
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = CouponApi.LIZIZ(i, this.f).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9(this, 114), new AConsumerS97S0100000_9(this, 115));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        C0BI7 c0bi7 = (C0BI7) obj;
        if (c0bi7 == null) {
            throw new NullPointerException("data");
        }
        CouponListResponse couponListResponse = (CouponListResponse) c0bi7.LIZIZ;
        this.b = couponListResponse.getTotal();
        this.e = couponListResponse.isCanRedeemed();
        if (CollectionUtils.isEmpty(couponListResponse.getCouponList())) {
            this.mIsNewDataEmpty = true;
            this.c = 1;
            return;
        }
        if (this.mListQueryType == 1) {
            ((ArrayList) this.a).clear();
            this.c = 1;
        }
        ((ArrayList) this.a).addAll(couponListResponse.getCouponList());
        this.d = ((ArrayList) this.a).size();
    }
}
