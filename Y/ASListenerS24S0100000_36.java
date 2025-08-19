package Y;

import X.AbstractC1825440xUh;
import X.C1825180xUH;
import X.C1825490xUm;
import X.C1829930xbw;
import X.C1840460xsv;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.FansGroupBannerRecyclerView;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.view.RecyclerPagerIndicator;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.ServiceTabListUI;
import com.ss.android.ugc.aweme.im.sdk.share.panel.SharePanelWidget;
import com.ss.android.ugc.aweme.lab.ui.DouLabActivity;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineUI;
import com.ss.android.ugc.aweme.setting.CategoryEffectFetchByPageExperiment;
import com.ss.android.ugc.aweme.sticker.generic.repository.IGenericEffectRepository;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment;
import com.ss.android.ugc.aweme.sticker.view.internal.search.AbstractSearchViewContainer;
import com.ss.android.ugc.aweme.tools.infini.effect.panel.favorite.FavoriteGenericEffectViewModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class ASListenerS24S0100000_36 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
            case 2:
            case 3:
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
            case 4:
                onScrolled$1(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS24S0100000_36(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        super.onScrollStateChanged(recyclerView, i);
        ((C1829930xbw) aSListenerS24S0100000_36.l0).LIZ(null, "RecyclerView-onScrollStateChanged");
    }

    public static final void onScrollStateChanged$5(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((DouLabActivity) aSListenerS24S0100000_36.l0).X3();
    }

    public static final void onScrollStateChanged$6(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            ((TopOnlineUI) aSListenerS24S0100000_36.l0).logEndScroll();
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((ServiceTabListUI) aSListenerS24S0100000_36.l0).hideGoToChatButtonWithAnima();
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            C1840460xsv c1840460xsv = (C1840460xsv) aSListenerS24S0100000_36.l0;
            if (!c1840460xsv.f3812m) {
                c1840460xsv.f3812m = true;
            }
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            SharePanelWidget sharePanelWidget = (SharePanelWidget) aSListenerS24S0100000_36.l0;
            if (!sharePanelWidget.K) {
                sharePanelWidget.K = true;
            }
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((AbstractC1825440xUh) aSListenerS24S0100000_36.l0).o.onNext(Integer.valueOf(i));
    }

    public static final void onScrollStateChanged$8(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ((AbstractStickerFragment) aSListenerS24S0100000_36.l0).o.onNext(Integer.valueOf(i));
    }

    public static final void onScrollStateChanged$1(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        int currentPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            RecyclerPagerIndicator recyclerPagerIndicator = (RecyclerPagerIndicator) aSListenerS24S0100000_36.l0;
            FansGroupBannerRecyclerView fansGroupBannerRecyclerView = recyclerPagerIndicator.d;
            if (fansGroupBannerRecyclerView != null) {
                currentPosition = fansGroupBannerRecyclerView.getCurrentPosition();
            } else {
                currentPosition = 0;
            }
            recyclerPagerIndicator.setCurrent(currentPosition % ((RecyclerPagerIndicator) aSListenerS24S0100000_36.l0).a);
            ((RecyclerPagerIndicator) aSListenerS24S0100000_36.l0).LIZIZ();
        }
    }

    public static final void onScrollStateChanged$9(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        AbstractSearchViewContainer abstractSearchViewContainer = (AbstractSearchViewContainer) aSListenerS24S0100000_36.l0;
        if (abstractSearchViewContainer.g.LJIILLIIL && abstractSearchViewContainer.LJIJI() && i == 1) {
            ((AbstractSearchViewContainer) aSListenerS24S0100000_36.l0).hideKeyboard();
        }
    }

    public static final void onScrollStateChanged$11(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        int itemCount;
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1825180xUH c1825180xUH = (C1825180xUH) aSListenerS24S0100000_36.l0;
        if (c1825180xUH.A) {
            RecyclerView.LayoutManager layoutManager = c1825180xUH.getRecyclerView().getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            int iFindLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition() + 1;
            ADAPTER adapter = c1825180xUH.f;
            if (adapter != 0) {
                itemCount = adapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (((itemCount - 2) - iFindLastVisibleItemPosition) / gridLayoutManager.getSpanCount() <= CategoryEffectFetchByPageExperiment.fetchNextPageRow() && (str = c1825180xUH.r) != null) {
                c1825180xUH.getListViewModel().loadData(str);
            }
        }
    }

    public static final void onScrollStateChanged$10(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i) {
        int itemCount;
        FavoriteGenericEffectViewModel favoriteGenericEffectViewModelNV;
        FavoriteGenericEffectViewModel.LoadingEvent loadingEvent;
        long jLongValue;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            C1825490xUm c1825490xUm = (C1825490xUm) aSListenerS24S0100000_36.l0;
            if (c1825490xUm.NV().cl1()) {
                RecyclerView.LayoutManager layoutManager = c1825490xUm.getRecyclerView().getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
                GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
                int iFindLastVisibleItemPosition = gridLayoutManager.findLastVisibleItemPosition() + 1;
                ADAPTER adapter = c1825490xUm.f;
                if (adapter != 0) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                if (((itemCount - 2) - iFindLastVisibleItemPosition) / gridLayoutManager.getSpanCount() <= CategoryEffectFetchByPageExperiment.fetchNextPageRow() && (loadingEvent = (favoriteGenericEffectViewModelNV = c1825490xUm.NV()).p) != FavoriteGenericEffectViewModel.LoadingEvent.LOAD && loadingEvent != FavoriteGenericEffectViewModel.LoadingEvent.LOAD_MORE && loadingEvent != FavoriteGenericEffectViewModel.LoadingEvent.CHANGE && favoriteGenericEffectViewModelNV.cl1()) {
                    favoriteGenericEffectViewModelNV.p = FavoriteGenericEffectViewModel.LoadingEvent.LOAD_MORE;
                    IGenericEffectRepository iGenericEffectRepositoryLJIJJ = favoriteGenericEffectViewModelNV.b.LJIJJ();
                    Pair<Long, Boolean> pair = favoriteGenericEffectViewModelNV.o;
                    if (pair != null) {
                        jLongValue = pair.getFirst().longValue();
                    } else {
                        jLongValue = 0;
                    }
                    iGenericEffectRepositoryLJIJJ.LJIIIIZZ(15, jLongValue, "");
                }
            }
        }
    }

    public static final void onScrolled$0(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i, int i2) {
        super.onScrolled(recyclerView, i, i2);
        ((C1829930xbw) aSListenerS24S0100000_36.l0).LIZ(null, "RecyclerView-onScrolled");
    }

    public static final void onScrolled$1(ASListenerS24S0100000_36 aSListenerS24S0100000_36, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }
}
