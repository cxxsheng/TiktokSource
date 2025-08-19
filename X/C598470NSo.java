package X;

import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.store.shopping.paging.LoadStatus;
import com.bytedance.android.shopping.store.shopfeed.ShopFeedParam;
import com.bytedance.android.shopping.store.shopfeed.list.ShopFeedLynxCardDataSource;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NSo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598470NSo extends C1AJ9<Integer, AbstractC615760Nyl> {
    public final ShopFeedParam LIZ;
    public final C0NSV LIZIZ;
    public final QLiveData<LoadStatus> LIZJ;
    public final IDisposableScope LIZLLL;
    public final C602430NdG<ShopFeedLynxCardDataSource> LJ;

    @Override // X.C1AJ9
    public final C1AJ8<Integer, AbstractC615760Nyl> LIZ() {
        ShopFeedLynxCardDataSource shopFeedLynxCardDataSource = new ShopFeedLynxCardDataSource(this.LIZLLL, this.LIZ, this.LIZIZ, this.LIZJ);
        this.LJ.LIZ(shopFeedLynxCardDataSource);
        return shopFeedLynxCardDataSource;
    }

    public C598470NSo(C613810Nvc disposableScope, ShopFeedParam shopFeedParam, C0NSV reqParam, QLiveData loadStatus) {
        Intrinsics.checkNotNullParameter(reqParam, "reqParam");
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        this.LIZ = shopFeedParam;
        this.LIZIZ = reqParam;
        this.LIZJ = loadStatus;
        this.LIZLLL = disposableScope;
        this.LJ = new C602430NdG<>(7, false);
    }
}
