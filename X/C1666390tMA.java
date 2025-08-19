package X;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelStoreOwner;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.aggregation.FamiliarStoryServiceImpl;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.homepage.quickshoot.FamiliarStoryTask$run$1$1;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tMA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1666390tMA implements IFamiliarStoryService {
    public static final C1666390tMA LIZIZ = new C1666390tMA();
    public final /* synthetic */ IFamiliarStoryService LIZ;

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final void LIZLLL(boolean z) {
        this.LIZ.LIZLLL(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJFF(String str) {
        return this.LIZ.LJFF(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final void LJI() {
        this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJII(Aweme aweme, FeedParam feedParam) {
        return this.LIZ.LJII(aweme, feedParam);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIIIIZZ(String str) {
        return this.LIZ.LJIIIIZZ(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final InterfaceC1658440t9L LJIIIZ(AbstractC1979207iN feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return this.LIZ.LJIIIZ(feedContext);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final QUIModule LJIIJ() {
        return this.LIZ.LJIIJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    @Deprecated(message = "需要在调用时提前判断 Fragment.isAdded,建议使用下面方法")
    public final InterfaceC1657860t8P LJIIL(Fragment fragment, ViewModelStoreOwner viewModelStoreOwner, String enterFrom) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJIIL(fragment, viewModelStoreOwner, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final QUIModule LJIILIIL(int i, boolean z) {
        return this.LIZ.LJIILIIL(i, z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final View LJIILJJIL(C1025120cfr c1025120cfr) {
        return this.LIZ.LJIILJJIL(c1025120cfr);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIILL(Aweme aweme) {
        return this.LIZ.LJIILL(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final InterfaceC1657860t8P LJIILLIIL(Fragment fragment, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJIILLIIL(fragment, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIIZILJ(Aweme aweme) {
        return this.LIZ.LJIIZILJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final int LJIJ() {
        return this.LIZ.LJIJ();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final List<QIPresenter> LJIJI() {
        return this.LIZ.LJIJI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final void LJIJJ(boolean z) {
        this.LIZ.LJIJJ(z);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final InterfaceC1658660t9h LJIJJLI() {
        return this.LIZ.LJIJJLI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJIL(int i, Aweme aweme) {
        return this.LIZ.LJIL(i, aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJJ(Aweme aweme) {
        return this.LIZ.LJJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJJI(Aweme aweme) {
        return this.LIZ.LJJI(aweme);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final InterfaceC392101Xo LJJIFFI() {
        return this.LIZ.LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final ImageView LJJII(Fragment fragment) {
        return this.LIZ.LJJII(fragment);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean LJJIII(String str) {
        return this.LIZ.LJJIII(str);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final Observable LJJIIJ(FamiliarStoryTask$run$1$1 provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        return this.LIZ.LJJIIJ(provider);
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService
    public final boolean showStoryProgressStyleInPinchView(Aweme aweme) {
        return this.LIZ.showStoryProgressStyleInPinchView(aweme);
    }

    public C1666390tMA() {
        IFamiliarStoryService iFamiliarStoryServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarStoryService.class, false);
        if (serviceFromMap != null) {
            iFamiliarStoryServiceLIZ = (IFamiliarStoryService) serviceFromMap;
        } else {
            iFamiliarStoryServiceLIZ = FamiliarStoryServiceImpl.LIZ();
        }
        this.LIZ = iFamiliarStoryServiceLIZ;
    }
}
