package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gf5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341921Gf5 extends C1AJ9<Integer, C2342471Gfy> {
    public final String LIZ;
    public final C2341801Get LIZIZ;
    public final C2341541GeT LIZJ;
    public final LiveGoodsShelvesViewModel LIZLLL;
    public final MutableLiveData<C2341701Gej> LJ;

    @Override // X.C1AJ9
    public final C1AJ8<Integer, C2342471Gfy> LIZ() {
        C2341701Gej c2341701Gej = new C2341701Gej(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
        this.LJ.postValue(c2341701Gej);
        return c2341701Gej;
    }

    public C2341921Gf5(String uniqueKey, C2341801Get requestParams, C2341541GeT localDataSource, LiveGoodsShelvesViewModel shelfViewModel) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(localDataSource, "localDataSource");
        Intrinsics.checkNotNullParameter(shelfViewModel, "shelfViewModel");
        this.LIZ = uniqueKey;
        this.LIZIZ = requestParams;
        this.LIZJ = localDataSource;
        this.LIZLLL = shelfViewModel;
        this.LJ = new MutableLiveData<>();
    }
}
