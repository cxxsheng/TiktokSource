package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.paging.PagedList;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.model.CategoryRefreshMessage;
import com.bytedance.android.livesdk.livecommerce.network.response.PromotionCategory;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.model.LivePromotionListStreamOptConfig;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListCategoryRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.LivePromotionListRefreshRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.LivePromotionListRepository;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListLocalDataSource;
import com.bytedance.android.livesdk.livecommerce.promotionlist.repository.datasource.LivePromotionListRemoteDataSource;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2345471Gko implements InterfaceC2345531Gku {
    public final InterfaceC2346121Glr LIZ;
    public final InterfaceC2346091Glo LIZIZ;
    public final InterfaceC2214391Bes LIZJ;
    public final Function0<C0OV6> LIZLLL;
    public final /* synthetic */ LivePromotionListRepository LJ;

    @Override // X.InterfaceC2345531Gku
    public final InterfaceC2346091Glo LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC2345531Gku
    public final Function0<C0OV6> LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC2345531Gku
    public final InterfaceC2346121Glr LJII() {
        return this.LIZ;
    }

    @Override // X.InterfaceC2345531Gku
    public final InterfaceC2214391Bes getMonitor() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2345531Gku
    public final C2345431Gkk LIZLLL() {
        return this.LJ.LIZLLL;
    }

    @Override // X.InterfaceC2345531Gku
    public final MutableLiveData LJFF() {
        return this.LJ.LJII;
    }

    @Override // X.InterfaceC2345531Gku
    public final LiveData<PagedList<C2344691GjY>> LJI() {
        return this.LJ.LJI;
    }

    @Override // X.InterfaceC2345531Gku
    public final boolean LJIIIIZZ() {
        return this.LJ.LJIIIZ;
    }

    @Override // X.InterfaceC2345531Gku
    public final void LJ(int i, List productIds, Function0 callback) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJ.LJIJI(i, productIds, callback);
    }

    @Override // X.InterfaceC2345531Gku
    public final void LIZJ(C2345431Gkk reqParams, C2345421Gkj data, int i, String str) {
        Intrinsics.checkNotNullParameter(reqParams, "reqParams");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJ.LJIIIIZZ(reqParams, data, i, true, str);
    }

    public C2345471Gko(LivePromotionListLocalDataSource livePromotionListLocalDataSource, Function0 function0, Function0 function02, IDisposableScope iDisposableScope, LivePromotionListRemoteDataSource livePromotionListRemoteDataSource, C980220bVR c980220bVR, LivePromotionListRepository livePromotionListRepository) {
        InterfaceC2346121Glr livePromotionListCategoryRepository;
        InterfaceC2346091Glo livePromotionListRefreshRepository;
        this.LJ = livePromotionListRepository;
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        LivePromotionListStreamOptConfig ec_live_list_stream_opt = eCLiveABUtils.getEC_LIVE_LIST_STREAM_OPT();
        if (ec_live_list_stream_opt != null && ec_live_list_stream_opt.getEnableCategoryMsgOpt() == 1) {
            livePromotionListCategoryRepository = new LivePromotionListCategoryRepository(this, livePromotionListLocalDataSource, function0, function02);
        } else {
            livePromotionListCategoryRepository = new InterfaceC2346121Glr() { // from class: X.1Gm3
                @Override // X.InterfaceC2346121Glr
                public final void LIZ(CategoryRefreshMessage message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                }

                @Override // X.InterfaceC2346121Glr
                public final PromotionCategory LIZLLL() {
                    return null;
                }

                @Override // X.InterfaceC2346121Glr
                public final void LJ(PromotionCategory newSelectedTab) {
                    Intrinsics.checkNotNullParameter(newSelectedTab, "newSelectedTab");
                }

                @Override // X.InterfaceC2346121Glr
                public final void LJFF(String str, boolean z) {
                }

                @Override // X.InterfaceC2346121Glr
                public final void LJI() {
                }

                @Override // X.InterfaceC2346121Glr
                public final void LJII() {
                }
            };
        }
        this.LIZ = livePromotionListCategoryRepository;
        LivePromotionListStreamOptConfig ec_live_list_stream_opt2 = eCLiveABUtils.getEC_LIVE_LIST_STREAM_OPT();
        if (ec_live_list_stream_opt2 != null && ec_live_list_stream_opt2.getEnableListRefreshMsgOpt() == 1) {
            livePromotionListRefreshRepository = new LivePromotionListRefreshRepository(this, iDisposableScope, livePromotionListLocalDataSource, livePromotionListRemoteDataSource, c980220bVR, function0, function02, livePromotionListRepository.LJIILLIIL);
        } else {
            livePromotionListRefreshRepository = new InterfaceC2346091Glo() { // from class: X.1Glk
                @Override // X.InterfaceC2346091Glo
                public final void LIZIZ(int i, Integer num, String str, boolean z, int i2, boolean z2, boolean z3, boolean z4, C2575209wJ c2575209wJ, Function0<Unit> function03) {
                }

                @Override // X.InterfaceC2346091Glo
                public final void LIZJ(C2575209wJ message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                }
            };
        }
        this.LIZIZ = livePromotionListRefreshRepository;
        this.LIZJ = livePromotionListRepository.LIZJ;
        this.LIZLLL = livePromotionListRepository.LIZ;
    }
}
