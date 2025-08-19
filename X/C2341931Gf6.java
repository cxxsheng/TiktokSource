package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.live.goodsshelves.viewmodel.LiveGoodsShelvesViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gf6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2341931Gf6 extends C1AJ9<Integer, C2342481Gfz> {
    public final String LIZ;
    public final C2341811Geu LIZIZ;
    public final C2341561GeV LIZJ;
    public final LiveGoodsShelvesViewModel LIZLLL;
    public final MutableLiveData<C2341711Gek> LJ;

    @Override // X.C1AJ9
    public final C1AJ8<Integer, C2342481Gfz> LIZ() {
        C2341711Gek c2341711Gek = new C2341711Gek(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
        this.LJ.postValue(c2341711Gek);
        return c2341711Gek;
    }

    public C2341931Gf6(String uniqueKey, C2341811Geu requestParams, C2341561GeV localDataSource, LiveGoodsShelvesViewModel shelfViewModel) {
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
