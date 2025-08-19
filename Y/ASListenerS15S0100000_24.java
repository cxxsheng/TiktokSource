package Y;

import X.C1034450cuu;
import X.C1037960d0Z;
import X.C1040620d4r;
import X.C1043910dAA;
import X.C1060600db5;
import X.C1064820dht;
import X.C1064890di0;
import X.C1065070diI;
import X.C1065100diL;
import X.C1066080djv;
import X.C1066140dk1;
import X.C1089740eM5;
import X.C1656390t62;
import X.C1848590y62;
import X.C19818112Zc;
import X.InterfaceC1034380cun;
import X.InterfaceC1075570dzE;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.GalleryRecyclerView;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.landscape.gallery.LandscapePhotosGalleryLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ad.comment.fragment.AdCommentFragmentAdapter;
import com.ss.android.ugc.aweme.ad.comment.fragment.BaseAdCommentFragment;
import com.ss.android.ugc.aweme.ad.comment.fragment.model.FeedBackModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.cmtpage.view.toptaglist.TopTagListView;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentExtra;
import com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.shareim.ShareWithImDialog;
import com.ss.android.ugc.aweme.hotspot.discuss.adapter.HotSpotDiscussAdapter;
import com.ss.android.ugc.aweme.hotspot.discuss.view.HotSpotDiscussView;
import com.ss.android.ugc.aweme.im.share.aweme.only.comment.IMWestScrollPresenter;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog;
import com.ss.android.ugc.aweme.im.share.sharelist.IMShareContactListComponent;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsContentPanel;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanelActionBar;
import com.ss.android.ugc.aweme.share.socialpanel.dialog.SocialActionsPanelRecyclerView;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.social.at.BaseAtModule2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class ASListenerS15S0100000_24 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
            case 5:
                onScrollStateChanged$4(this, recyclerView, i);
                break;
            case 6:
                onScrollStateChanged$5(this, recyclerView, i);
                break;
            case 7:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 9:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case 13:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 1:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 3:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            case 4:
                onScrolled$3(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS15S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((C1065100diL) aSListenerS15S0100000_24.l0).U(i);
    }

    public static final void onScrollStateChanged$12(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((SocialActionsPanelActionBar) aSListenerS15S0100000_24.l0).LIZIZ();
    }

    public static final void onScrollStateChanged$11(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        SocialActionsPanelRecyclerView socialActionsPanelRecyclerView = ((SocialActionsContentPanel) aSListenerS15S0100000_24.l0).c;
        if (socialActionsPanelRecyclerView != null) {
            RecyclerView.LayoutManager layoutManager = socialActionsPanelRecyclerView.getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.findLastCompletelyVisibleItemPosition();
            }
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ShareWithImDialog shareWithImDialog = (ShareWithImDialog) aSListenerS15S0100000_24.l0;
        shareWithImDialog.hasScrolled = true;
        if (!shareWithImDialog.isLive && shareWithImDialog.needMobScroll) {
            shareWithImDialog.getClass();
            throw null;
        }
    }

    public static final void onScrollStateChanged$1(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            BaseAdCommentFragment baseAdCommentFragment = (BaseAdCommentFragment) aSListenerS15S0100000_24.l0;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int itemCount = baseAdCommentFragment.xV().getItemCount();
            if (i == 0 && itemCount - iFindLastVisibleItemPosition < 3) {
                baseAdCommentFragment.doLoadMore();
            }
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        String strLIZ;
        CommentItemViewState commentItemViewState;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (((ImageCommentComponent) aSListenerS15S0100000_24.l0).LJJII()) {
            C1037960d0Z c1037960d0Z = (C1037960d0Z) ((ImageCommentComponent) aSListenerS15S0100000_24.l0).LIZLLL;
            if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
                strLIZ = C1043910dAA.LIZ(commentItemViewState);
            } else {
                strLIZ = null;
            }
            C1040620d4r.LJ(strLIZ, false);
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        HotSpotDiscussAdapter hotSpotDiscussAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            HotSpotDiscussView hotSpotDiscussView = (HotSpotDiscussView) aSListenerS15S0100000_24.l0;
            if (hotSpotDiscussView.C.findLastVisibleItemPosition() == hotSpotDiscussView.C.findLastCompletelyVisibleItemPosition() && hotSpotDiscussView.s == 0 && (hotSpotDiscussAdapter = hotSpotDiscussView.e) != null) {
                hotSpotDiscussAdapter.LLLLIL();
            }
            hotSpotDiscussView.LJII();
        }
        HotSpotDiscussView hotSpotDiscussView2 = (HotSpotDiscussView) aSListenerS15S0100000_24.l0;
        if (hotSpotDiscussView2.s == 1 && i == 1) {
            hotSpotDiscussView2.LJIIIIZZ();
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        C1064820dht c1064820dht;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1064890di0 c1064890di0 = ((IMWestScrollPresenter) aSListenerS15S0100000_24.l0).d;
        if (c1064890di0 != null && (c1064820dht = (C1064820dht) C1065070diI.LIZ(c1064890di0, C1064820dht.class, null)) != null && (mutableLiveData = c1064820dht.d) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
    }

    public static final void onScrollStateChanged$10(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        IMShareContactListComponent iMShareContactListComponent = (IMShareContactListComponent) aSListenerS15S0100000_24.l0;
        C1034450cuu c1034450cuu = iMShareContactListComponent.LIZIZ;
        if (c1034450cuu != null && !c1034450cuu.g) {
            c1034450cuu.g = true;
            SharePackage sharePackage = iMShareContactListComponent.LIZ.LIZLLL;
            if (sharePackage != null) {
                if (c1034450cuu == null || (str = c1034450cuu.h) == null) {
                    str = "";
                }
                new C1848590y62(1, sharePackage, str, "row1").report();
            }
        }
        InterfaceC1034380cun interfaceC1034380cun = ((IMShareContactListComponent) aSListenerS15S0100000_24.l0).LIZ.LJIIIIZZ;
        if (interfaceC1034380cun != null) {
            interfaceC1034380cun.onScrollStateChanged(i);
        }
        if (i == 0) {
            ((IMShareContactListComponent) aSListenerS15S0100000_24.l0).LIZLLL();
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        LinearLayoutManager linearLayoutManager;
        int itemCount;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        C1066080djv c1066080djv = null;
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            C1066140dk1 c1066140dk1 = (C1066140dk1) aSListenerS15S0100000_24.l0;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            AdCommentFragmentAdapter adCommentFragmentAdapter = c1066140dk1.LJIILL;
            if (adCommentFragmentAdapter != null) {
                itemCount = adCommentFragmentAdapter.getItemCount();
            } else {
                itemCount = 0;
            }
            if (i == 0 && itemCount - iFindLastVisibleItemPosition < 3) {
                C1066080djv c1066080djv2 = c1066140dk1.LJIJ;
                if (c1066080djv2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                } else {
                    c1066080djv = c1066080djv2;
                }
                if (c1066080djv.g) {
                    c1066140dk1.LIZJ(2);
                }
            }
        }
    }

    public static final void onScrollStateChanged$4(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("TopTagListView");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("newState = ");
        sb.append(i);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        int[] iArrFindFirstVisibleItemPositions = ((TopTagListView) aSListenerS15S0100000_24.l0).getStaggeredGridLayoutManager().findFirstVisibleItemPositions(null);
        Intrinsics.checkNotNull(iArrFindFirstVisibleItemPositions);
        if (iArrFindFirstVisibleItemPositions.length != 0 && (i2 = iArrFindFirstVisibleItemPositions[0]) >= 0 && i2 < 3) {
            ((TopTagListView) aSListenerS15S0100000_24.l0).getStaggeredGridLayoutManager().invalidateSpanAssignments();
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1089740eM5 sharePanelViewModel = ((SharePanelDialog) aSListenerS15S0100000_24.l0).getSharePanelViewModel();
        if (sharePanelViewModel != null && !sharePanelViewModel.e) {
            C1089740eM5 sharePanelViewModel2 = ((SharePanelDialog) aSListenerS15S0100000_24.l0).getSharePanelViewModel();
            if (sharePanelViewModel2 != null) {
                sharePanelViewModel2.e = true;
            }
            SharePackage sharePackage = ((SharePanelDialog) aSListenerS15S0100000_24.l0).getSharePanelConfig().LIZIZ;
            if (sharePackage != null) {
                C1089740eM5 sharePanelViewModel3 = ((SharePanelDialog) aSListenerS15S0100000_24.l0).getSharePanelViewModel();
                if (sharePanelViewModel3 == null || (str = sharePanelViewModel3.b) == null) {
                    str = "";
                }
                new C1848590y62(1, sharePackage, str, "row2").report();
            }
        }
        SharePanelDialog sharePanelDialog = (SharePanelDialog) aSListenerS15S0100000_24.l0;
        sharePanelDialog.functionListState(sharePanelDialog.firstLineLayoutManager, sharePanelDialog.firstLineFunctionList, i);
    }

    public static final void onScrollStateChanged$9(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i) {
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1089740eM5 sharePanelViewModel = ((SharePanelDialog) aSListenerS15S0100000_24.l0).getSharePanelViewModel();
        if (sharePanelViewModel != null && !sharePanelViewModel.f) {
            C1089740eM5 sharePanelViewModel2 = ((SharePanelDialog) aSListenerS15S0100000_24.l0).getSharePanelViewModel();
            if (sharePanelViewModel2 != null) {
                sharePanelViewModel2.f = true;
            }
            SharePackage sharePackage = ((SharePanelDialog) aSListenerS15S0100000_24.l0).getSharePanelConfig().LIZIZ;
            if (sharePackage != null) {
                C1089740eM5 sharePanelViewModel3 = ((SharePanelDialog) aSListenerS15S0100000_24.l0).getSharePanelViewModel();
                if (sharePanelViewModel3 == null || (str = sharePanelViewModel3.b) == null) {
                    str = "";
                }
                new C1848590y62(1, sharePackage, str, "row3").report();
            }
        }
        SharePanelDialog sharePanelDialog = (SharePanelDialog) aSListenerS15S0100000_24.l0;
        sharePanelDialog.functionListState(sharePanelDialog.secondLineLayoutManager, sharePanelDialog.secondLineFunctionList, i);
    }

    public static final void onScrolled$5(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((BaseAtModule2) aSListenerS15S0100000_24.l0).LJJJJLI();
    }

    public static final void onScrolled$3(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i, int i2) {
        String strLIZ;
        CommentItemViewState commentItemViewState;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0 && i2 == 0 && ((ImageCommentComponent) aSListenerS15S0100000_24.l0).LJJII()) {
            C1037960d0Z c1037960d0Z = (C1037960d0Z) ((ImageCommentComponent) aSListenerS15S0100000_24.l0).LIZLLL;
            if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
                strLIZ = C1043910dAA.LIZ(commentItemViewState);
            } else {
                strLIZ = null;
            }
            C1040620d4r.LJ(strLIZ, true);
        }
    }

    public static final void onScrolled$4(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i, int i2) {
        C1656390t62 c1656390t62LJJJJIZL;
        NextLiveData<Pair<Boolean, Float>> nextLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ActionsManager actionsManager = ((SocialActionsPanelActionBar) aSListenerS15S0100000_24.l0).getVM().d;
        if (actionsManager != null && (c1656390t62LJJJJIZL = actionsManager.LJJJJIZL()) != null && (nextLiveData = c1656390t62LJJJJIZL.b) != null) {
            nextLiveData.setValue(new Pair<>(Boolean.FALSE, Float.valueOf(0.0f)));
        }
    }

    public static final void onScrolled$0(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView rv, int i, int i2) {
        int position;
        View view;
        int iAbs;
        Intrinsics.checkNotNullParameter(rv, "rv");
        LandscapePhotosGalleryLayout landscapePhotosGalleryLayout = (LandscapePhotosGalleryLayout) aSListenerS15S0100000_24.l0;
        GalleryRecyclerView galleryRecyclerView = landscapePhotosGalleryLayout.b;
        if (galleryRecyclerView.d) {
            RecyclerView.LayoutManager layoutManager = galleryRecyclerView.getLayoutManager();
            View view2 = null;
            if (layoutManager != null) {
                int width = landscapePhotosGalleryLayout.b.getWidth() / 2;
                int childCount = layoutManager.getChildCount();
                int i3 = UserPublishActiveness.INVALID_VALUE;
                for (int i4 = 0; i4 < childCount; i4++) {
                    View childAt = layoutManager.getChildAt(i4);
                    if (childAt != null && (iAbs = Math.abs(((childAt.getLeft() + childAt.getRight()) / 2) - width)) < i3) {
                        view2 = childAt;
                        i3 = iAbs;
                    }
                }
                if (view2 != null && (position = landscapePhotosGalleryLayout.d.getPosition(view2)) != -1) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = landscapePhotosGalleryLayout.b.findViewHolderForAdapterPosition(position);
                    if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                        landscapePhotosGalleryLayout.LIZLLL(position, view);
                    }
                    InterfaceC1075570dzE interfaceC1075570dzE = landscapePhotosGalleryLayout.u;
                    if (interfaceC1075570dzE != null) {
                        interfaceC1075570dzE.LIZ(position);
                    }
                }
            }
        }
    }

    public static final void onScrolled$1(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        boolean z;
        String creativeId;
        AdConvertCommentModel adConvertCommentModelLIZ;
        AdConvertCommentExtra extra;
        String logExtra;
        AdConvertCommentModel adConvertCommentModelLIZ2;
        AdConvertCommentExtra extra2;
        C19818112Zc c19818112ZcLIZ;
        Long creativeId2;
        String aid;
        Long lValueOf;
        boolean zIsHardAd;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            BaseAdCommentFragment baseAdCommentFragment = (BaseAdCommentFragment) aSListenerS15S0100000_24.l0;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            List<? extends C1060600db5> list = baseAdCommentFragment.xV().g;
            for (int i3 = baseAdCommentFragment.w; i3 < iFindLastVisibleItemPosition; i3++) {
                int i4 = 1;
                if (list.get(i3).LIZ == 1 || list.get(i3).LIZ == 3) {
                    Aweme aweme = baseAdCommentFragment.c;
                    if (aweme != null && aweme.isAd()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(baseAdCommentFragment.c);
                        if (awemeRawAdLIZIZ != null) {
                            zIsHardAd = awemeRawAdLIZIZ.isHardAd();
                        } else {
                            zIsHardAd = true;
                        }
                        c19818112ZcLIZ = AdLogService.LJI().LJ("draw_ad", AwemeRawAdExtensions.LIZIZ(baseAdCommentFragment.c), "single_comment_show", null);
                        if (!zIsHardAd) {
                            i4 = 2;
                        }
                        c19818112ZcLIZ.LIZJ(Integer.valueOf(i4), "ad_source_type");
                    } else {
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(baseAdCommentFragment.c);
                        if (awemeRawAdLIZIZ2 == null || (creativeId2 = awemeRawAdLIZIZ2.getCreativeId()) == null || (creativeId = creativeId2.toString()) == null) {
                            Aweme aweme2 = baseAdCommentFragment.c;
                            if (aweme2 != null && (adConvertCommentModelLIZ = AwemeExtensionsKt.LIZ(aweme2)) != null && (extra = adConvertCommentModelLIZ.getExtra()) != null) {
                                creativeId = extra.getCreativeId();
                            } else {
                                creativeId = null;
                            }
                        }
                        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(baseAdCommentFragment.c);
                        if (awemeRawAdLIZIZ3 == null || (logExtra = awemeRawAdLIZIZ3.getLogExtra()) == null) {
                            Aweme aweme3 = baseAdCommentFragment.c;
                            if (aweme3 != null && (adConvertCommentModelLIZ2 = AwemeExtensionsKt.LIZ(aweme3)) != null && (extra2 = adConvertCommentModelLIZ2.getExtra()) != null) {
                                logExtra = extra2.getLogExtra();
                            } else {
                                logExtra = null;
                            }
                        }
                        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                        if (creativeId == null) {
                            creativeId = "";
                        }
                        c19818112ZcLIZ = iAdLogServiceLJI.LIZ("draw_ad", "single_comment_show", creativeId, logExtra, "0", null);
                        c19818112ZcLIZ.LIZJ(0, "ad_source_type");
                    }
                    Aweme aweme4 = baseAdCommentFragment.c;
                    if (aweme4 != null) {
                        aid = aweme4.getAid();
                    } else {
                        aid = null;
                    }
                    c19818112ZcLIZ.LIZJ(aid, "item_id");
                    c19818112ZcLIZ.LIZJ(baseAdCommentFragment.zV(), "tab_name");
                    FeedBackModel feedBackModel = list.get(i3).LJ;
                    if (feedBackModel != null) {
                        lValueOf = Long.valueOf(feedBackModel.getFeedBackId());
                    } else {
                        lValueOf = null;
                    }
                    c19818112ZcLIZ.LIZJ(lValueOf, "feedback_id");
                    c19818112ZcLIZ.LJIIIZ();
                }
            }
            if (baseAdCommentFragment.w <= iFindLastVisibleItemPosition) {
                baseAdCommentFragment.w = iFindLastVisibleItemPosition;
            }
        }
    }

    public static final void onScrolled$2(ASListenerS15S0100000_24 aSListenerS15S0100000_24, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        List<? extends C1060600db5> list;
        String str;
        boolean zIsHardAd;
        int i3;
        String aid;
        Long lValueOf;
        String feedBackDetail;
        String llmExtractHighlight;
        String llmExtractHighlight2;
        String feedBackDetail2;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            C1066140dk1 c1066140dk1 = (C1066140dk1) aSListenerS15S0100000_24.l0;
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            AdCommentFragmentAdapter adCommentFragmentAdapter = c1066140dk1.LJIILL;
            if (adCommentFragmentAdapter != null && (list = adCommentFragmentAdapter.g) != null) {
                List<? extends C1060600db5> listSubList = list.subList(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                Iterator<T> it = listSubList.iterator();
                while (true) {
                    String str2 = "";
                    if (!it.hasNext()) {
                        break;
                    }
                    FeedBackModel feedBackModel = ((C1060600db5) it.next()).LJ;
                    if (feedBackModel != null && (feedBackDetail2 = feedBackModel.getFeedBackDetail()) != null) {
                        str2 = feedBackDetail2;
                    }
                    arrayList.add(str2);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listSubList) {
                    C1060600db5 c1060600db5 = (C1060600db5) obj;
                    FeedBackModel feedBackModel2 = c1060600db5.LJ;
                    if (feedBackModel2 != null && !feedBackModel2.isReportLlmHighlight()) {
                        FeedBackModel feedBackModel3 = c1060600db5.LJ;
                        if (feedBackModel3 != null) {
                            llmExtractHighlight2 = feedBackModel3.getLlmExtractHighlight();
                        } else {
                            llmExtractHighlight2 = null;
                        }
                        if (AwemeRawAdExtensions.LJIIZILJ(llmExtractHighlight2)) {
                            arrayList2.add(obj);
                        }
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    C1060600db5 c1060600db52 = (C1060600db5) it2.next();
                    FeedBackModel feedBackModel4 = c1060600db52.LJ;
                    if (feedBackModel4 != null) {
                        feedBackModel4.setReportLlmHighlight(true);
                    }
                    C19818112Zc c19818112ZcLJ = AdLogService.LJI().LJ("landing_ad", AwemeRawAdExtensions.LIZIZ(c1066140dk1.LJIJJ), "othershow", null);
                    c19818112ZcLJ.LJII("llm_highlight");
                    FeedBackModel feedBackModel5 = c1060600db52.LJ;
                    if (feedBackModel5 == null || (feedBackDetail = feedBackModel5.getFeedBackDetail()) == null) {
                        feedBackDetail = "";
                    }
                    c19818112ZcLJ.LIZJ(feedBackDetail, "origin_text");
                    FeedBackModel feedBackModel6 = c1060600db52.LJ;
                    if (feedBackModel6 == null || (llmExtractHighlight = feedBackModel6.getLlmExtractHighlight()) == null) {
                        llmExtractHighlight = "";
                    }
                    c19818112ZcLJ.LIZJ(llmExtractHighlight, "highlight_text");
                    c19818112ZcLJ.LJIIIZ();
                }
                for (int i4 = c1066140dk1.LJIILJJIL; i4 < iFindLastVisibleItemPosition; i4++) {
                    if (list.get(i4).LIZ == 1 || list.get(i4).LIZ == 3) {
                        if (!Intrinsics.areEqual(c1066140dk1.LJII, Boolean.TRUE)) {
                            str = "landing_ad";
                        } else {
                            str = "anchor";
                        }
                        Aweme aweme = c1066140dk1.LJIJJ;
                        if (aweme != null && aweme.isAd()) {
                            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(c1066140dk1.LJIJJ);
                            if (awemeRawAdLIZIZ != null) {
                                zIsHardAd = awemeRawAdLIZIZ.isHardAd();
                            } else {
                                zIsHardAd = true;
                            }
                            C19818112Zc c19818112ZcLJ2 = AdLogService.LJI().LJ(str, AwemeRawAdExtensions.LIZIZ(c1066140dk1.LJIJJ), "single_comment_show", null);
                            if (zIsHardAd) {
                                i3 = 1;
                            } else {
                                i3 = 2;
                            }
                            c19818112ZcLJ2.LIZJ(Integer.valueOf(i3), "ad_source_type");
                            Aweme aweme2 = c1066140dk1.LJIJJ;
                            if (aweme2 != null) {
                                aid = aweme2.getAid();
                            } else {
                                aid = null;
                            }
                            c19818112ZcLJ2.LIZJ(aid, "item_id");
                            c19818112ZcLJ2.LIZJ(c1066140dk1.LIZ(), "tab_name");
                            FeedBackModel feedBackModel7 = list.get(i4).LJ;
                            if (feedBackModel7 != null) {
                                lValueOf = Long.valueOf(feedBackModel7.getFeedBackId());
                            } else {
                                lValueOf = null;
                            }
                            c19818112ZcLJ2.LIZJ(lValueOf, "feedback_id");
                            c19818112ZcLJ2.LJIIIZ();
                        }
                    }
                }
                if (c1066140dk1.LJIILJJIL <= iFindLastVisibleItemPosition) {
                    c1066140dk1.LJIILJJIL = iFindLastVisibleItemPosition;
                }
            }
        }
    }
}
