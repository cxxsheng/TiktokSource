package Y;

import X.AbstractC1331840keZ;
import X.AbstractC1334170kiK;
import X.C0G0D;
import X.C1295300jhd;
import X.C1298460jmj;
import X.C1307050k0a;
import X.C1315230kDm;
import X.C1325490kUK;
import X.C1326420kVp;
import X.C1327020kWn;
import X.C1328420kZ3;
import X.C1332800kg7;
import X.InterfaceC1310990k6w;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.favorites.ui.FavoritesVideoListAdapter;
import com.ss.android.ugc.aweme.favorites.ui.video.sub.FavoritesSubFragmentVideoList;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailFeedListPresenter;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivityV2;
import com.ss.android.ugc.aweme.profile.guide.flow.school.ProfileGuideFillFlowSchoolDialog;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.services.IAVMobService;
import com.ss.android.ugc.aweme.tabs.template.TemplateListPanel;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.discovery.adapter.DiscoverAdapter;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import com.ss.android.ugc.aweme.teen.discovery.ui.DiscoverOtherFragment;
import com.ss.android.ugc.aweme.teen.discovery.ui.DiscoverRecommendFragment;
import com.ss.android.ugc.aweme.teen.discovery.ui.TeenBallSquareSubPageFragment;
import com.ss.android.ugc.aweme.teen.profile.intro.widget.TeenCycleRecyclerView;
import com.ss.android.ugc.aweme.trends.network.TrendsDetailMusicCollectBubbleDismissEvent;
import com.ss.android.ugc.aweme.trends.pagedata.TrendsDetailActivityPageData;
import com.ss.android.ugc.aweme.trends.utils.TrendsDetailMobUtils;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailMusicCollectViewModel;
import com.ss.android.ugc.aweme.trends.viewModel.TrendsDetailViewModel;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMaterialsScrollViewHolder;
import com.ss.android.ugc.aweme.trends.viewholder.TrendsDetailMusicCardScrollViewHolder;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes22.dex */
public class ASListenerS18S0100000_28 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 1:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 2:
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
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
            case 9:
            case 13:
            case 14:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 8:
                onScrollStateChanged$6(this, recyclerView, i);
                break;
            case 10:
                onScrollStateChanged$7(this, recyclerView, i);
                break;
            case 11:
                onScrollStateChanged$8(this, recyclerView, i);
                break;
            case 12:
                onScrollStateChanged$9(this, recyclerView, i);
                break;
            case 15:
                onScrollStateChanged$10(this, recyclerView, i);
                break;
            case 16:
                onScrollStateChanged$11(this, recyclerView, i);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onScrollStateChanged$12(this, recyclerView, i);
                break;
            case 18:
                onScrollStateChanged$13(this, recyclerView, i);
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
            case 5:
            case 6:
            case 8:
            case 10:
            case 11:
            case 12:
            case 15:
            default:
                super.onScrolled(recyclerView, i, i2);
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
            case 7:
                onScrolled$4(this, recyclerView, i, i2);
                break;
            case 9:
                onScrolled$5(this, recyclerView, i, i2);
                break;
            case 13:
                onScrolled$6(this, recyclerView, i, i2);
                break;
            case 14:
                onScrolled$7(this, recyclerView, i, i2);
                break;
            case 16:
                onScrolled$8(this, recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS18S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 1) {
            C1332800kg7 c1332800kg7 = (C1332800kg7) aSListenerS18S0100000_28.l0;
            c1332800kg7.LJI.clearFocus();
            KeyboardUtils.dismissKeyboard(c1332800kg7.LJI);
        }
    }

    public static final void onScrollStateChanged$12(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ((TrendsDetailMusicCardScrollViewHolder) aSListenerS18S0100000_28.l0).getClass();
        }
    }

    public static final void onScrollStateChanged$13(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1315230kDm c1315230kDm = (C1315230kDm) aSListenerS18S0100000_28.l0;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        c1315230kDm.LIZJ = z;
    }

    public static final void onScrollStateChanged$3(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            ((MusicDetailFeedListPresenter) aSListenerS18S0100000_28.l0).LJII = recyclerView.computeVerticalScrollOffset();
        }
    }

    public static final void onScrollStateChanged$5(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1) {
            ProfileGuideFillFlowSchoolDialog profileGuideFillFlowSchoolDialog = (ProfileGuideFillFlowSchoolDialog) aSListenerS18S0100000_28.l0;
            if (profileGuideFillFlowSchoolDialog.mKeyBoardOpened) {
                profileGuideFillFlowSchoolDialog.hideIME();
            }
        }
    }

    public static final void onScrollStateChanged$2(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        C1327020kWn c1327020kWn = (C1327020kWn) aSListenerS18S0100000_28.l0;
        c1327020kWn.LJ = i;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    c1327020kWn.LIZ.stopScroll();
                    return;
                }
                return;
            }
            c1327020kWn.LJIIJJI = true;
            return;
        }
        if (!c1327020kWn.LJIIJJI) {
            return;
        }
        c1327020kWn.LIZ();
        ((C1327020kWn) aSListenerS18S0100000_28.l0).LJIIJJI = false;
    }

    public static final void onScrollStateChanged$4(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        C1325490kUK c1325490kUK = ((UrgeDetailActivityV2) aSListenerS18S0100000_28.l0).i;
        if (c1325490kUK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bubbleHolder");
            c1325490kUK = null;
        }
        if (iComputeVerticalScrollOffset == 0) {
            z = true;
        } else {
            z = false;
        }
        c1325490kUK.LJIIIZ = z;
        c1325490kUK.LIZIZ();
    }

    public static final void onScrollStateChanged$9(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0 && !((TeenCycleRecyclerView) aSListenerS18S0100000_28.l0).d) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_content_landing_page_slide_content", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.teen.profile.intro.TeenNewUserIntroAgeFragment", "com.ss.android.ugc.aweme.teen.profile.intro.TeenNewUserIntroAgeFragment$initView$3$2", "onScrollStateChanged", "(Landroidx/recyclerview/widget/RecyclerView;I)V", "0");
        }
    }

    public static final void onScrollStateChanged$11(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        Integer numValueOf;
        List<Music> list;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        RecyclerView.Adapter adapter = ((TrendsDetailMusicCardScrollViewHolder) aSListenerS18S0100000_28.l0).f13655m.getAdapter();
        Music music = null;
        if (adapter != null) {
            numValueOf = Integer.valueOf(adapter.getItemCount());
        } else {
            numValueOf = null;
        }
        if (C0G0D.LJI(numValueOf) > 0 && i == 0) {
            TrendsInfo trendsInfoM2 = ((TrendsDetailMusicCardScrollViewHolder) aSListenerS18S0100000_28.l0).m2();
            if (trendsInfoM2 != null && (list = trendsInfoM2.trendsMusicInfo) != null) {
                music = (Music) CollectionsKt___CollectionsKt.getOrNull(list, C0G0D.LJI(Integer.valueOf(((TrendsDetailMusicCardScrollViewHolder) aSListenerS18S0100000_28.l0).l.LIZ)));
            }
            ((TrendsDetailMusicCardScrollViewHolder) aSListenerS18S0100000_28.l0).k.LJI(music);
        }
    }

    public static final void onScrollStateChanged$6(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        String channelId;
        DiscoverAdapter discoverAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            DiscoverOtherFragment discoverOtherFragment = (DiscoverOtherFragment) aSListenerS18S0100000_28.l0;
            Channel channel = discoverOtherFragment.y;
            String channelName = null;
            if (channel != null) {
                channelId = channel.getChannelId();
            } else {
                channelId = null;
            }
            eventMapBuilderNewBuilder.appendParam("channel_id", channelId);
            Channel channel2 = discoverOtherFragment.y;
            if (channel2 != null) {
                channelName = channel2.getChannelName();
            }
            eventMapBuilderNewBuilder.appendParam("channel_title", channelName);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Intrinsics.checkNotNull(mapBuilder);
            c1298460jmj.onEvent("teen_explore_scroll", mapBuilder);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if ((adapter instanceof DiscoverAdapter) && (discoverAdapter = (DiscoverAdapter) adapter) != null) {
                discoverAdapter.LLLLLZIL();
            }
        }
    }

    public static final void onScrollStateChanged$7(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        String channelId;
        DiscoverAdapter discoverAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            DiscoverRecommendFragment discoverRecommendFragment = (DiscoverRecommendFragment) aSListenerS18S0100000_28.l0;
            Channel channel = discoverRecommendFragment.n;
            String channelName = null;
            if (channel != null) {
                channelId = channel.getChannelId();
            } else {
                channelId = null;
            }
            eventMapBuilderNewBuilder.appendParam("channel_id", channelId);
            Channel channel2 = discoverRecommendFragment.n;
            if (channel2 != null) {
                channelName = channel2.getChannelName();
            }
            eventMapBuilderNewBuilder.appendParam("channel_title", channelName);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Intrinsics.checkNotNull(mapBuilder);
            c1298460jmj.onEvent("teen_explore_scroll", mapBuilder);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if ((adapter instanceof DiscoverAdapter) && (discoverAdapter = (DiscoverAdapter) adapter) != null) {
                discoverAdapter.LLLLLZIL();
            }
        }
    }

    public static final void onScrollStateChanged$8(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        DiscoverAdapter discoverAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            TeenBallSquareSubPageFragment teenBallSquareSubPageFragment = (TeenBallSquareSubPageFragment) aSListenerS18S0100000_28.l0;
            String str = teenBallSquareSubPageFragment.v;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("resourceId");
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("album_index_id", str);
            eventMapBuilderNewBuilder.appendParam("album_index_name", teenBallSquareSubPageFragment.w);
            eventMapBuilderNewBuilder.appendParam("channel_id", teenBallSquareSubPageFragment.x);
            eventMapBuilderNewBuilder.appendParam("channel_title", teenBallSquareSubPageFragment.y);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            Intrinsics.checkNotNull(mapBuilder);
            c1298460jmj.onEvent("teen_album_index_detail_scroll", mapBuilder);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if ((adapter instanceof DiscoverAdapter) && (discoverAdapter = (DiscoverAdapter) adapter) != null) {
                discoverAdapter.LLLLLZIL();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onScrollStateChanged$10(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i) {
        TrendsDetailMaterialsScrollViewHolder trendsDetailMaterialsScrollViewHolder;
        TrendsInfo trendsInfoL2;
        String aid;
        String str;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        if (i == 1 && (trendsInfoL2 = (trendsDetailMaterialsScrollViewHolder = (TrendsDetailMaterialsScrollViewHolder) aSListenerS18S0100000_28.l0).l2()) != null && !((TrendsDetailViewModel) trendsDetailMaterialsScrollViewHolder.i.getValue()).h) {
            ((TrendsDetailViewModel) trendsDetailMaterialsScrollViewHolder.i.getValue()).h = true;
            Lazy lazy = TrendsDetailMobUtils.LIZ;
            TrendsDetailActivityPageData pageData = (TrendsDetailActivityPageData) trendsDetailMaterialsScrollViewHolder.c.LIZ;
            Intrinsics.checkNotNullParameter(pageData, "pageData");
            Aweme aweme = pageData.getAweme();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page_name", "trends_page");
            eventMapBuilderNewBuilder.appendParam("cell_type", "material");
            eventMapBuilderNewBuilder.appendParam("music_id", trendsInfoL2.musicId);
            String str2 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("trends_id", trendsInfoL2.id);
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("trends_name", trendsInfoL2.title);
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("flash_mob_id", trendsInfoL2.flashMobId);
            eventMapBuilderNewBuilder.appendParamIfNotEmpty("flash_mob_title", trendsInfoL2.flashMobTitle);
            eventMapBuilderNewBuilder.appendParam("trends_type", TrendsDetailMobUtils.LJI(trendsInfoL2));
            Map<String, String> mobParam = pageData.getMobParam();
            if (mobParam != null && (str = mobParam.get("enter_method")) != null) {
                str2 = str;
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", str2);
            IAVMobService iAVMobServiceLIZIZ = TrendsDetailMobUtils.LIZIZ();
            if (iAVMobServiceLIZIZ != null) {
                iAVMobServiceLIZIZ.onEventV3("trends_page_cell_slide", eventMapBuilderNewBuilder.builder());
            }
        }
    }

    public static final void onScrolled$3(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$2(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i, int i2) {
        boolean z;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C1327020kWn c1327020kWn = (C1327020kWn) aSListenerS18S0100000_28.l0;
        if (i >= 0) {
            z = true;
        } else {
            z = false;
        }
        c1327020kWn.LJIIJ = z;
    }

    public static final void onScrolled$4(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i, int i2) {
        RecyclerView.LayoutManager layoutManager;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView recyclerView2 = ((TemplateListPanel) aSListenerS18S0100000_28.l0).g;
        StaggeredGridLayoutManager staggeredGridLayoutManager = null;
        if (recyclerView2 != null) {
            layoutManager = recyclerView2.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof StaggeredGridLayoutManager) {
            staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
        }
        int[] iArr = new int[2];
        if (staggeredGridLayoutManager != null) {
            staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
        }
        if (iArr[1] <= 2 && staggeredGridLayoutManager != null) {
            staggeredGridLayoutManager.invalidateSpanAssignments();
        }
    }

    public static final void onScrolled$8(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((TrendsDetailMusicCollectViewModel) ((TrendsDetailMusicCardScrollViewHolder) aSListenerS18S0100000_28.l0).j.getValue()).Zk1(TrendsDetailMusicCollectBubbleDismissEvent.Scroll);
        ((TrendsDetailMusicCollectViewModel) ((TrendsDetailMusicCardScrollViewHolder) aSListenerS18S0100000_28.l0).j.getValue()).a = null;
    }

    public static final void onScrolled$5(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i, int i2) {
        List mutableList;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i2 > 0) {
            DiscoverOtherFragment discoverOtherFragment = (DiscoverOtherFragment) aSListenerS18S0100000_28.l0;
            if (!discoverOtherFragment.w && discoverOtherFragment.v) {
                C1307050k0a c1307050k0a = discoverOtherFragment.l;
                if (c1307050k0a == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                    c1307050k0a = null;
                }
                Integer value = c1307050k0a.c.getValue();
                if (value != null && value.intValue() == 0) {
                    discoverOtherFragment.w = true;
                    if (discoverOtherFragment.f12957t && !C1295300jhd.LIZ()) {
                        C1307050k0a c1307050k0a2 = discoverOtherFragment.l;
                        if (c1307050k0a2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("albumListViewModel");
                            c1307050k0a2 = null;
                        }
                        List<GeneralCard> value2 = c1307050k0a2.e.getValue();
                        if (value2 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) value2)) != null && !mutableList.isEmpty()) {
                            Task.callInBackground(new ACallableS123S0200000_28(discoverOtherFragment, mutableList, 21));
                        }
                    }
                }
            }
        }
    }

    public static final void onScrolled$6(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        RecyclerView.Adapter adapter = ((TeenCycleRecyclerView) aSListenerS18S0100000_28.l0).getAdapter();
        if (adapter == null) {
            return;
        }
        int iFindFirstVisibleItemPosition = ((TeenCycleRecyclerView) aSListenerS18S0100000_28.l0).a.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = ((TeenCycleRecyclerView) aSListenerS18S0100000_28.l0).a.findLastVisibleItemPosition();
        if (i > 0) {
            if (iFindFirstVisibleItemPosition >= (adapter.getItemCount() / 3) * 2) {
                ((TeenCycleRecyclerView) aSListenerS18S0100000_28.l0).a.scrollToPositionWithOffset(adapter.getItemCount() / 3, 0);
            }
        } else if (i < 0 && iFindLastVisibleItemPosition <= (adapter.getItemCount() / 3) - 1) {
            ((TeenCycleRecyclerView) aSListenerS18S0100000_28.l0).a.scrollToPosition(((adapter.getItemCount() / 3) * 2) - 1);
        }
        super.onScrolled(recyclerView, i, i2);
    }

    public static final void onScrolled$7(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i, int i2) {
        int basicItemCount;
        RecyclerViewWithFooterAdapter recyclerViewWithFooterAdapter;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (((InterfaceC1310990k6w) aSListenerS18S0100000_28.l0).hasMore()) {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if ((adapter instanceof AbstractC1334170kiK) && (recyclerViewWithFooterAdapter = (RecyclerViewWithFooterAdapter) adapter) != null) {
                basicItemCount = recyclerViewWithFooterAdapter.getBasicItemCount();
            } else {
                basicItemCount = 0;
            }
            int childCount = recyclerView.getChildCount();
            if (childCount <= 0) {
                return;
            }
            int childAdapterPosition = recyclerView.getChildAdapterPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, childCount - 1));
            if (childAdapterPosition == basicItemCount || childAdapterPosition == basicItemCount - 1) {
                ((InterfaceC1310990k6w) aSListenerS18S0100000_28.l0).onLoadMore();
            }
        }
    }

    public static final void onScrolled$0(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i, int i2) {
        int itemCount;
        NewFaceSticker newFaceSticker;
        List<T> list;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        C1326420kVp c1326420kVp = (C1326420kVp) aSListenerS18S0100000_28.l0;
        GridLayoutManager gridLayoutManager = c1326420kVp.n;
        if (gridLayoutManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManger");
            gridLayoutManager = null;
        }
        int iFindFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
        GridLayoutManager gridLayoutManager2 = c1326420kVp.n;
        if (gridLayoutManager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLayoutManger");
            gridLayoutManager2 = null;
        }
        int iFindLastVisibleItemPosition = gridLayoutManager2.findLastVisibleItemPosition();
        if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
            return;
        }
        while (true) {
            C1328420kZ3 c1328420kZ3 = c1326420kVp.r;
            if (c1328420kZ3 != null) {
                itemCount = c1328420kZ3.getItemCount();
            } else {
                itemCount = 0;
            }
            if (iFindFirstVisibleItemPosition < itemCount) {
                try {
                    C1328420kZ3 c1328420kZ32 = c1326420kVp.r;
                    if (c1328420kZ32 != null && iFindFirstVisibleItemPosition < c1328420kZ32.mItems.size() && (list = c1328420kZ32.mItems) != 0) {
                        Intrinsics.checkNotNull(list);
                        newFaceSticker = (NewFaceSticker) list.get(iFindFirstVisibleItemPosition);
                    } else {
                        newFaceSticker = null;
                    }
                    GridLayoutManager gridLayoutManager3 = c1326420kVp.n;
                    if (gridLayoutManager3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mLayoutManger");
                        gridLayoutManager3 = null;
                    }
                    View viewFindViewByPosition = gridLayoutManager3.findViewByPosition(iFindFirstVisibleItemPosition);
                    if (viewFindViewByPosition != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByPosition, c1326420kVp.z);
                        if (c1326420kVp.z[1] <= c1326420kVp.A) {
                            c1326420kVp.JV(newFaceSticker);
                        } else {
                            return;
                        }
                    }
                } catch (IndexOutOfBoundsException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tab3.ef.eff6", "hcon2scr3", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public static final void onScrolled$1(ASListenerS18S0100000_28 aSListenerS18S0100000_28, RecyclerView recyclerView, int i, int i2) {
        View view;
        LinearLayoutManager linearLayoutManager;
        TextView textView;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        View viewFindViewById4;
        float top;
        TextView textView2;
        View viewFindViewById5;
        View viewFindViewById6;
        View viewFindViewById7;
        View viewFindViewById8;
        TextView textView3;
        View viewFindViewById9;
        View viewFindViewById10;
        View viewFindViewById11;
        View viewFindViewById12;
        AbstractC1331840keZ abstractC1331840keZ;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        BaseAdapter baseAdapter = ((FavoritesSubFragmentVideoList) aSListenerS18S0100000_28.l0).n;
        if ((baseAdapter instanceof FavoritesVideoListAdapter) && (abstractC1331840keZ = (AbstractC1331840keZ) baseAdapter) != null) {
            view = abstractC1331840keZ.x;
        } else {
            view = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        } else {
            linearLayoutManager = null;
        }
        if (view != null && linearLayoutManager != null && !((FavoritesSubFragmentVideoList) aSListenerS18S0100000_28.l0).eW() && ((FavoritesSubFragmentVideoList) aSListenerS18S0100000_28.l0).dW()) {
            if (linearLayoutManager.findFirstVisibleItemPosition() == 0) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, 0);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    top = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop();
                } else {
                    top = 0.0f;
                }
                float fAbs = Math.abs(top / view.getMeasuredHeight());
                if (fAbs > 0.0f) {
                    FavoritesSubFragmentVideoList favoritesSubFragmentVideoList = (FavoritesSubFragmentVideoList) aSListenerS18S0100000_28.l0;
                    FragmentActivity activity = favoritesSubFragmentVideoList.getActivity();
                    if (activity != null) {
                        textView3 = (TextView) activity.findViewById(R.id._1_2_res_0x7f0ab7ba);
                    } else {
                        textView3 = null;
                    }
                    FragmentActivity activity2 = favoritesSubFragmentVideoList.getActivity();
                    if (activity2 != null) {
                        viewFindViewById9 = activity2.findViewById(R.id.mzj);
                    } else {
                        viewFindViewById9 = null;
                    }
                    FragmentActivity activity3 = favoritesSubFragmentVideoList.getActivity();
                    if (activity3 != null && (viewFindViewById12 = activity3.findViewById(R.id._1_3_res_0x7f0ab7bb)) != null) {
                        viewFindViewById12.setVisibility(4);
                    }
                    FragmentActivity activity4 = favoritesSubFragmentVideoList.getActivity();
                    if (activity4 != null) {
                        viewFindViewById10 = activity4.findViewById(R.id._1_1_res_0x7f0ab7b9);
                    } else {
                        viewFindViewById10 = null;
                    }
                    FragmentActivity activity5 = favoritesSubFragmentVideoList.getActivity();
                    if (activity5 != null) {
                        viewFindViewById11 = activity5.findViewById(R.id.mzh);
                    } else {
                        viewFindViewById11 = null;
                    }
                    FragmentActivity activity6 = favoritesSubFragmentVideoList.getActivity();
                    if (activity6 != null) {
                        activity6.findViewById(R.id.mzi);
                    }
                    if (ProfileCollectLargeFontModeExp.LIZ()) {
                        if (textView3 != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            textView3.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                        }
                        if (viewFindViewById9 != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            IndicatorExternalsKt.LIZ(viewFindViewById9, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            PandaViewUtils.LJIILIIL(viewFindViewById9, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        if (viewFindViewById11 != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            IndicatorExternalsKt.LIZ(viewFindViewById11, ProfileLargeFontModeUtil.LJIIZILJ(34));
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            PandaViewUtils.LJIILIIL(viewFindViewById11, ProfileLargeFontModeUtil.LJIIZILJ(24));
                        }
                    }
                    if (viewFindViewById10 != null) {
                        viewFindViewById10.setVisibility(0);
                        viewFindViewById10.setAlpha(fAbs);
                    }
                } else {
                    FavoritesSubFragmentVideoList favoritesSubFragmentVideoList2 = (FavoritesSubFragmentVideoList) aSListenerS18S0100000_28.l0;
                    FragmentActivity activity7 = favoritesSubFragmentVideoList2.getActivity();
                    if (activity7 != null) {
                        textView2 = (TextView) activity7.findViewById(R.id._1_2_res_0x7f0ab7ba);
                    } else {
                        textView2 = null;
                    }
                    FragmentActivity activity8 = favoritesSubFragmentVideoList2.getActivity();
                    if (activity8 != null) {
                        viewFindViewById5 = activity8.findViewById(R.id.mzj);
                    } else {
                        viewFindViewById5 = null;
                    }
                    FragmentActivity activity9 = favoritesSubFragmentVideoList2.getActivity();
                    if (activity9 != null && (viewFindViewById8 = activity9.findViewById(R.id._1_3_res_0x7f0ab7bb)) != null) {
                        viewFindViewById8.setVisibility(4);
                    }
                    FragmentActivity activity10 = favoritesSubFragmentVideoList2.getActivity();
                    if (activity10 != null) {
                        viewFindViewById6 = activity10.findViewById(R.id._1_1_res_0x7f0ab7b9);
                    } else {
                        viewFindViewById6 = null;
                    }
                    FragmentActivity activity11 = favoritesSubFragmentVideoList2.getActivity();
                    if (activity11 != null) {
                        viewFindViewById7 = activity11.findViewById(R.id.mzh);
                    } else {
                        viewFindViewById7 = null;
                    }
                    FragmentActivity activity12 = favoritesSubFragmentVideoList2.getActivity();
                    if (activity12 != null) {
                        activity12.findViewById(R.id.mzi);
                    }
                    if (ProfileCollectLargeFontModeExp.LIZ()) {
                        if (textView2 != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            textView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                        }
                        if (viewFindViewById5 != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            IndicatorExternalsKt.LIZ(viewFindViewById5, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            PandaViewUtils.LJIILIIL(viewFindViewById5, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        }
                        if (viewFindViewById7 != null) {
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            IndicatorExternalsKt.LIZ(viewFindViewById7, ProfileLargeFontModeUtil.LJIIZILJ(34));
                            ProfileLargeFontModeUtil.LIZ.getClass();
                            PandaViewUtils.LJIILIIL(viewFindViewById7, ProfileLargeFontModeUtil.LJIIZILJ(24));
                        }
                    }
                    if (viewFindViewById6 != null) {
                        viewFindViewById6.setVisibility(8);
                        viewFindViewById6.setAlpha(fAbs);
                    }
                }
            } else {
                FavoritesSubFragmentVideoList favoritesSubFragmentVideoList3 = (FavoritesSubFragmentVideoList) aSListenerS18S0100000_28.l0;
                FragmentActivity activity13 = favoritesSubFragmentVideoList3.getActivity();
                if (activity13 != null) {
                    textView = (TextView) activity13.findViewById(R.id._1_2_res_0x7f0ab7ba);
                } else {
                    textView = null;
                }
                FragmentActivity activity14 = favoritesSubFragmentVideoList3.getActivity();
                if (activity14 != null) {
                    viewFindViewById = activity14.findViewById(R.id.mzj);
                } else {
                    viewFindViewById = null;
                }
                FragmentActivity activity15 = favoritesSubFragmentVideoList3.getActivity();
                if (activity15 != null && (viewFindViewById4 = activity15.findViewById(R.id._1_3_res_0x7f0ab7bb)) != null) {
                    viewFindViewById4.setVisibility(4);
                }
                FragmentActivity activity16 = favoritesSubFragmentVideoList3.getActivity();
                if (activity16 != null) {
                    viewFindViewById2 = activity16.findViewById(R.id._1_1_res_0x7f0ab7b9);
                } else {
                    viewFindViewById2 = null;
                }
                FragmentActivity activity17 = favoritesSubFragmentVideoList3.getActivity();
                if (activity17 != null) {
                    viewFindViewById3 = activity17.findViewById(R.id.mzh);
                } else {
                    viewFindViewById3 = null;
                }
                FragmentActivity activity18 = favoritesSubFragmentVideoList3.getActivity();
                if (activity18 != null) {
                    activity18.findViewById(R.id.mzi);
                }
                if (ProfileCollectLargeFontModeExp.LIZ()) {
                    if (textView != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        textView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                    }
                    if (viewFindViewById != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        IndicatorExternalsKt.LIZ(viewFindViewById, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        PandaViewUtils.LJIILIIL(viewFindViewById, ProfileLargeFontModeUtil.LJIIZILJ(24) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    if (viewFindViewById3 != null) {
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        IndicatorExternalsKt.LIZ(viewFindViewById3, ProfileLargeFontModeUtil.LJIIZILJ(34));
                        ProfileLargeFontModeUtil.LIZ.getClass();
                        PandaViewUtils.LJIILIIL(viewFindViewById3, ProfileLargeFontModeUtil.LJIIZILJ(24));
                    }
                }
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setVisibility(0);
                    viewFindViewById2.setAlpha(1.0f);
                }
            }
        }
        ((FavoritesSubFragmentVideoList) aSListenerS18S0100000_28.l0).getClass();
    }
}
