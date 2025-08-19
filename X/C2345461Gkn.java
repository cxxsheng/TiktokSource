package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListPagingDataSource;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gkn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345461Gkn extends C1AJ9<Integer, C2344691GjY> {
    public final C2345431Gkk LIZ;
    public final InterfaceC2345491Gkq LIZIZ;
    public final InterfaceC2345481Gkp LIZJ;
    public final Function0<Integer> LIZLLL;
    public final Function0<List<C0OP6>> LJ;
    public final Function0<InterfaceC2345611Gl2> LJFF;
    public final IDisposableScope LJI;
    public final C0OV6 LJII;
    public final MutableLiveData<InterfaceC2346111Glq> LJIIIIZZ;

    @Override // X.C1AJ9
    public final C1AJ8<Integer, C2344691GjY> LIZ() {
        LivePromotionListPagingDataSource livePromotionListPagingDataSource = new LivePromotionListPagingDataSource(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII);
        this.LJIIIIZZ.postValue(livePromotionListPagingDataSource);
        return livePromotionListPagingDataSource;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2345461Gkn(C2345431Gkk requestParams, InterfaceC2345491Gkq cacheDataSource, InterfaceC2345481Gkp remoteDataSource, Function0<Integer> getPositionOffset, Function0<? extends List<? extends C0OP6>> getCurrentPromotions, Function0<? extends InterfaceC2345611Gl2> repositoryCallback, IDisposableScope disposableScope, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(cacheDataSource, "cacheDataSource");
        Intrinsics.checkNotNullParameter(remoteDataSource, "remoteDataSource");
        Intrinsics.checkNotNullParameter(getPositionOffset, "getPositionOffset");
        Intrinsics.checkNotNullParameter(getCurrentPromotions, "getCurrentPromotions");
        Intrinsics.checkNotNullParameter(repositoryCallback, "repositoryCallback");
        Intrinsics.checkNotNullParameter(disposableScope, "disposableScope");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        this.LIZ = requestParams;
        this.LIZIZ = cacheDataSource;
        this.LIZJ = remoteDataSource;
        this.LIZLLL = getPositionOffset;
        this.LJ = getCurrentPromotions;
        this.LJFF = repositoryCallback;
        this.LJI = disposableScope;
        this.LJII = roomContextController;
        this.LJIIIIZZ = new MutableLiveData<>();
    }
}
