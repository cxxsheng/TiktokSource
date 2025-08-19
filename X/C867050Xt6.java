package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.base.model.HorizonScaleType;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.service.ISearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchStaggerRecommendQuickExp;
import com.ss.android.ugc.aweme.discover.mixfeed.mob.SearchCardMobHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.widget.SearchSlidesPhotosAlbum;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.DualColumnCoverStyleUi;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.block.StaggerVideoBottomBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.recommend.StaggerRecommendWordsBlock;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.widget.StaggerVideoItemActionHelper;
import com.ss.android.ugc.aweme.familiar.feed.api.model.PlayMobType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.model.MusicProgressParams;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.api.spv.model.ScaleType;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.components.monitor.VideoPlayFinishMobEvent;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.popular.ShowPopularRecommendEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.FeedCardHost;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0Xt6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C867050Xt6 extends C867130XtE {
    public static final C866960Xsx V0 = new C866960Xsx();
    public ViewGroup H0;
    public int L0;
    public final boolean P0;

    /* renamed from: Y, reason: collision with root package name */
    public SearchSlidesPhotosAlbum f2477Y;
    public C1660070tBy Z;

    @Override // X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public boolean p2() {
        return this.P0;
    }

    @Override // X.C867130XtE, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public StaggerVideoBottomBlock o2() {
        return new C866490XsC(this.i);
    }

    @Override // X.C867130XtE
    public final void G2() {
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.f2477Y;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIL(true);
        }
        C1660070tBy c1660070tBy = this.Z;
        if (c1660070tBy != null) {
            c1660070tBy.LJIILLIIL(true);
        }
    }

    @Override // X.C867130XtE
    public final void F2() {
        super.F2();
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.f2477Y;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIIIZZ();
        }
        C1660070tBy c1660070tBy = this.Z;
        if (c1660070tBy != null) {
            c1660070tBy.LJIIIZ();
        }
    }

    @Override // X.C867130XtE
    public final void H2() {
        super.H2();
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.f2477Y;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIJ();
        }
        C1660070tBy c1660070tBy = this.Z;
        if (c1660070tBy != null) {
            c1660070tBy.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder, X.InterfaceC867500Xtp
    public void h1() {
        h2();
        StaggerVideoItemActionHelper staggerVideoItemActionHelper = this.E;
        if (staggerVideoItemActionHelper != null) {
            staggerVideoItemActionHelper.LJIIJ(this.L0, false);
        }
        t2();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void i2() {
        InterfaceC867120XtD interfaceC867120XtD;
        a0 a0Var = this.k;
        IHittingArea iHittingArea = null;
        if (a0Var != null) {
            iHittingArea = a0Var.LJII;
        }
        if ((iHittingArea instanceof InterfaceC867120XtD) && (interfaceC867120XtD = (InterfaceC867120XtD) iHittingArea) != null) {
            interfaceC867120XtD.LJIIJ(h2());
        }
        z2();
    }

    @Override // X.C867130XtE
    public void D2() {
        final ItemMobParam itemMobParamLJJJIL = LJJJIL();
        final Aweme aweme = this.z;
        final String strA2 = A2();
        final int rank = getRank();
        Aweme aweme2 = this.z;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        final Map mapLIZ = SearchCardMobHelper.LIZ(itemView, aweme2);
        if (C860170Xi0.LIZ) {
            C1169910gRO.LIZIZ(new Runnable() { // from class: X.0Xsz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C866960Xsx c866960Xsx = C867050Xt6.V0;
                    C866960Xsx.LIZIZ(itemMobParamLJJJIL, aweme, strA2, Integer.valueOf(rank), mapLIZ);
                }
            });
        } else {
            C866960Xsx.LIZIZ(itemMobParamLJJJIL, aweme, strA2, Integer.valueOf(rank), mapLIZ);
        }
    }

    @Override // X.C867130XtE
    public final void J2() {
        String aid;
        User author;
        if (this.z == null) {
            return;
        }
        VideoPlayFinishMobEvent videoPlayFinishMobEvent = new VideoPlayFinishMobEvent(LJJJIL());
        ISearchAdDataService iSearchAdDataServiceLJI = SearchAdDataService.LJI();
        Aweme aweme = this.z;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        videoPlayFinishMobEvent.LJJJJIZL = iSearchAdDataServiceLJI.getAdExtraData(aid);
        videoPlayFinishMobEvent.LIZJ = this.o;
        videoPlayFinishMobEvent.LJJLIIIIJ = null;
        videoPlayFinishMobEvent.LJJJJJ(this.z);
        videoPlayFinishMobEvent.LJJL = null;
        videoPlayFinishMobEvent.LJIJJLI = null;
        videoPlayFinishMobEvent.LJJIJIIJIL = LJJJIL().LJJIFFI.invoke(this.z);
        int followStatus = 0;
        videoPlayFinishMobEvent.LJJLIIIJJIZ = 0;
        videoPlayFinishMobEvent.LJLJL = LJJJIL().LJFF;
        videoPlayFinishMobEvent.appendExtraParams(C0YR2.LIZLLL(this.z, "video_play_finish", this.o));
        Aweme aweme2 = this.z;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            followStatus = author.getFollowStatus();
        }
        String strValueOf = String.valueOf(followStatus);
        videoPlayFinishMobEvent.getClass();
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        videoPlayFinishMobEvent.LJ("relation_tag", strValueOf, c8398039t);
        videoPlayFinishMobEvent.LJ("mix_pic_type", C874000YAh.LIZJ(this.z), c8398039t);
        videoPlayFinishMobEvent.LJ("is_aladdin", "0", c8398039t);
        Aweme aweme3 = this.z;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        videoPlayFinishMobEvent.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme3));
        videoPlayFinishMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void t2() {
        String authorUid;
        String aid;
        int size;
        List<ImageUrlStruct> list;
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        searchResultClickMobEventLIZIZ.LJJIJIIJI(A2());
        searchResultClickMobEventLIZIZ.LJJLIIIJ(LJJJIL().LJIILJJIL);
        searchResultClickMobEventLIZIZ.LJJLL(LJJJIL().LJIIL);
        Aweme aweme = this.z;
        String authorUid2 = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        searchResultClickMobEventLIZIZ.LJJIFFI(authorUid);
        searchResultClickMobEventLIZIZ.LJLLI("0");
        searchResultClickMobEventLIZIZ.LJJLIIJ(Integer.valueOf(getRank()));
        Aweme aweme2 = this.z;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        searchResultClickMobEventLIZIZ.LJJIJIL(aid);
        searchResultClickMobEventLIZIZ.LJZ("aweme_image");
        Aweme aweme3 = this.z;
        if (aweme3 != null && (list = aweme3.images) != null) {
            size = list.size();
        } else {
            size = 0;
        }
        searchResultClickMobEventLIZIZ.LJJIZ(Integer.valueOf(size));
        searchResultClickMobEventLIZIZ.LJZ(SearchCardMobHelper.LIZLLL(this.z));
        searchResultClickMobEventLIZIZ.LJJI("button_type", "click_photo");
        searchResultClickMobEventLIZIZ.LJJIIZI("dual");
        searchResultClickMobEventLIZIZ.appendExtraParams(C0YR2.LJ(this.z, "search_result_click", LJJJIL().LJII, LJJJIL()));
        Aweme aweme4 = this.z;
        if (aweme4 != null) {
            authorUid2 = aweme4.getAuthorUid();
        }
        searchResultClickMobEventLIZIZ.getClass();
        searchResultClickMobEventLIZIZ.LJ("author_id", authorUid2, InterfaceC1992507kW.LIZ);
        Aweme aweme5 = this.z;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        searchResultClickMobEventLIZIZ.appendExtraParams(SearchCardMobHelper.LIZ(itemView, aweme5));
        searchResultClickMobEventLIZIZ.post();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void q2(ViewStub viewStub) {
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        viewStub.setLayoutResource(DualColumnCoverStyleUi.LIZ());
        C863750Xnm.LIZ(viewStub);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.AbsSearchStaggerViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.f2477Y;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIIIZZ();
        }
        C1660070tBy c1660070tBy = this.Z;
        if (c1660070tBy != null) {
            c1660070tBy.LJIIIZ();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void u2(Bundle bundle) {
        C1660070tBy c1660070tBy;
        int iIntValue;
        Integer numLJI;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.f2477Y;
        if (searchSlidesPhotosAlbum != null) {
            searchSlidesPhotosAlbum.LJIIIIZZ();
        }
        C1660070tBy c1660070tBy2 = this.Z;
        if (c1660070tBy2 != null) {
            c1660070tBy2.LJIIIZ();
        }
        SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = this.f2477Y;
        if ((searchSlidesPhotosAlbum2 != null && (numLJI = searchSlidesPhotosAlbum2.LJI()) != null) || ((c1660070tBy = this.Z) != null && (numLJI = c1660070tBy.LJI()) != null)) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = 0;
        }
        bundle.putInt("photos_position", iIntValue);
        C1066960dlL.LIZ = true;
    }

    @Subscribe
    public final void onShowPopularRecommend(ShowPopularRecommendEvent event) {
        String aid;
        QLiveData<Boolean> qLiveData;
        CachalotContext context;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        String awemeId = event.getAwemeId();
        StaggerVideoItemActionHelper staggerVideoItemActionHelper = this.E;
        String str = null;
        if (staggerVideoItemActionHelper != null && (aweme = staggerVideoItemActionHelper.i) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(awemeId, aid)) {
            FeedCardHost feedCardHost = this.a;
            if (feedCardHost != null && (context = feedCardHost.getContext()) != null) {
                str = context.LIZIZ;
            }
            if (!Intrinsics.areEqual(str, "ai_chat")) {
                if (SearchStaggerRecommendQuickExp.LIZ()) {
                    C867320XtX c867320XtX = this.P;
                    if (c867320XtX != null && (qLiveData = c867320XtX.d) != null) {
                        qLiveData.postValue(Boolean.TRUE);
                        return;
                    }
                    return;
                }
                StaggerRecommendWordsBlock staggerRecommendWordsBlock = this.C;
                if (staggerRecommendWordsBlock == null) {
                    return;
                }
                staggerRecommendWordsBlock.LJIILJJIL();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public final void v2(Set<String> aidSet) {
        String aid;
        SearchVideoDataProvider dataProvider;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(aidSet, "aidSet");
        if (!CollectionUtils.isEmpty(aidSet)) {
            Aweme aweme2 = this.z;
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (CollectionsKt___CollectionsKt.contains(aidSet, aid)) {
                SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = this.f2477Y;
                if (searchSlidesPhotosAlbum != null) {
                    searchSlidesPhotosAlbum.LJIILIIL();
                }
                C1660070tBy c1660070tBy = this.Z;
                if (c1660070tBy != null) {
                    c1660070tBy.LJIIZILJ();
                }
                ViewStub viewStub = this.u;
                if (viewStub != null) {
                    TimonTransmit.android_view_View_post(viewStub, new RunnableC867080Xt9(this));
                }
                Aweme aweme3 = this.z;
                if (aweme3 != null) {
                    aweme3.setSearchRecalled(true);
                }
                SearchVideoView searchVideoView = this.q;
                if (searchVideoView != null && (dataProvider = searchVideoView.getDataProvider()) != null && (aweme = dataProvider.d) != null) {
                    aweme.setSearchRecalled(true);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.stagger.viewholder.SearchBaseVideoStaggerViewHolder
    public void j2(final Aweme aweme, InterfaceC868510XvS interfaceC868510XvS, SearchResultParam searchResultParam, int i) {
        final ViewGroup viewGroup;
        super.j2(aweme, interfaceC868510XvS, searchResultParam, i);
        SearchVideoView searchVideoView = this.q;
        if (searchVideoView != null) {
            searchVideoView.LIZJ();
        }
        if (this.H0 == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xdz);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.view.ViewGroup");
            this.H0 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        }
        final SearchVideoView searchVideoView2 = this.q;
        if (searchVideoView2 != null && (viewGroup = this.H0) != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0Xt7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Object obj;
                    String aid;
                    C1660070tBy c1660070tBy;
                    String aid2;
                    if (this.a.h.getView() == null) {
                        return;
                    }
                    CommonHorizonUtils commonHorizonUtils = CommonHorizonUtils.INSTANCE;
                    if (commonHorizonUtils.isHorizonSearchEnable()) {
                        obj = this.a.Z;
                    } else {
                        obj = this.a.f2477Y;
                    }
                    if (obj == null) {
                        String str = "";
                        if (commonHorizonUtils.isHorizonSearchEnable()) {
                            this.a.Z = new C1660070tBy(viewGroup, this.a.h, null, null, null, null, 60);
                            final C867050Xt6 c867050Xt6 = this.a;
                            C1660070tBy c1660070tBy2 = c867050Xt6.Z;
                            if (c1660070tBy2 != null) {
                                c1660070tBy2.LIZ(new ViewPager.OnPageChangeListener() { // from class: X.0XtA
                                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                    public final void onPageScrollStateChanged(int i2) {
                                    }

                                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                    public final void onPageScrolled(int i2, float f, int i3) {
                                    }

                                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                    public final void onPageSelected(int i2) {
                                        List<ImageUrlStruct> list;
                                        C867050Xt6 c867050Xt62 = c867050Xt6;
                                        Aweme aweme2 = c867050Xt62.z;
                                        if (aweme2 != null && (list = aweme2.images) != null && list.size() > 1 && list.size() - 1 == i2) {
                                            c867050Xt62.J2();
                                        }
                                        C867050Xt6 c867050Xt63 = c867050Xt6;
                                        c867050Xt63.L0 = i2;
                                        Aweme aweme3 = c867050Xt63.z;
                                        if (aweme3 != null) {
                                            aweme3.photosCurPos = i2;
                                        }
                                    }
                                });
                            }
                            final C867050Xt6 c867050Xt62 = this.a;
                            C1660070tBy c1660070tBy3 = c867050Xt62.Z;
                            if (c1660070tBy3 != null) {
                                c1660070tBy3.LJI = new IPlayerContext() { // from class: X.0Xt8
                                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                                    public final boolean isPlaying() {
                                        return true;
                                    }

                                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                                    public final LiveData<MusicProgressParams> getProgressLiveData() {
                                        return c867050Xt62.V;
                                    }

                                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                                    public final boolean isInFastSpeedMode() {
                                        return IPlayerContext.DefaultImpls.isInFastSpeedMode(this);
                                    }

                                    @Override // com.ss.android.ugc.aweme.horizon.api.IPlayerContext
                                    public final LifecycleOwner getLifeCycleOwner() {
                                        return c867050Xt62.h.getViewLifecycleOwner();
                                    }
                                };
                            }
                            HashMap<String, String> map = new HashMap<>();
                            String str2 = this.a.LJJJIL().LJIIL;
                            if (str2 == null) {
                                str2 = "";
                            }
                            map.put("search_id", str2);
                            String strInvoke = this.a.LJJJIL().LJIL.invoke(this.a.z);
                            if (strInvoke.length() == 0) {
                                Aweme aweme2 = this.a.z;
                                if (aweme2 != null) {
                                    aid2 = aweme2.getAid();
                                } else {
                                    aid2 = null;
                                }
                                strInvoke = String.valueOf(aid2);
                            }
                            map.put("search_result_id", strInvoke);
                            Aweme aweme3 = aweme;
                            if (aweme3 != null && (c1660070tBy = this.a.Z) != null) {
                                c1660070tBy.LIZIZ(aweme3, map, HorizonScaleType.AUTO_MODE, false, false, 300L, true, 0);
                            }
                        } else {
                            this.a.f2477Y = new SearchSlidesPhotosAlbum(viewGroup, this.a.h, searchVideoView2.getWidth(), searchVideoView2.getHeight(), (Integer) null, (PlayMobType) (false ? 1 : 0), 112);
                            final C867050Xt6 c867050Xt63 = this.a;
                            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum = c867050Xt63.f2477Y;
                            if (searchSlidesPhotosAlbum != null) {
                                searchSlidesPhotosAlbum.LIZ(new ViewPager.OnPageChangeListener() { // from class: X.0XtB
                                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                    public final void onPageScrollStateChanged(int i2) {
                                    }

                                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                    public final void onPageScrolled(int i2, float f, int i3) {
                                    }

                                    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                                    public final void onPageSelected(int i2) {
                                        List<ImageUrlStruct> list;
                                        C867050Xt6 c867050Xt64 = c867050Xt63;
                                        Aweme aweme4 = c867050Xt64.z;
                                        if (aweme4 != null && (list = aweme4.images) != null && list.size() > 1 && list.size() - 1 == i2) {
                                            c867050Xt64.J2();
                                        }
                                        C867050Xt6 c867050Xt65 = c867050Xt63;
                                        c867050Xt65.L0 = i2;
                                        Aweme aweme5 = c867050Xt65.z;
                                        if (aweme5 != null) {
                                            aweme5.photosCurPos = i2;
                                        }
                                    }
                                });
                            }
                            final C867050Xt6 c867050Xt64 = this.a;
                            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum2 = c867050Xt64.f2477Y;
                            if (searchSlidesPhotosAlbum2 != null) {
                                searchSlidesPhotosAlbum2.LJI = new InterfaceC1661720tEd() { // from class: X.0XtC
                                    @Override // X.InterfaceC1661720tEd
                                    public final void isInFastSpeedMode() {
                                    }

                                    @Override // X.InterfaceC1661720tEd
                                    public final boolean isPlaying() {
                                        return true;
                                    }

                                    @Override // X.InterfaceC1661720tEd
                                    public final MutableLiveData getProgressLiveData() {
                                        return c867050Xt64.V;
                                    }

                                    @Override // X.InterfaceC1661720tEd
                                    public final LifecycleOwner getLifeCycleOwner() {
                                        return c867050Xt64.h.getViewLifecycleOwner();
                                    }
                                };
                            }
                        }
                        HashMap<String, String> map2 = new HashMap<>();
                        String str3 = this.a.LJJJIL().LJIIL;
                        if (str3 != null) {
                            str = str3;
                        }
                        map2.put("search_id", str);
                        String strInvoke2 = this.a.LJJJIL().LJIL.invoke(this.a.z);
                        if (strInvoke2.length() == 0) {
                            Aweme aweme4 = this.a.z;
                            if (aweme4 != null) {
                                aid = aweme4.getAid();
                            } else {
                                aid = null;
                            }
                            strInvoke2 = String.valueOf(aid);
                        }
                        map2.put("search_result_id", strInvoke2);
                        Aweme aweme5 = aweme;
                        if (aweme5 != null) {
                            C867050Xt6 c867050Xt65 = this.a;
                            SearchVideoView searchVideoView3 = searchVideoView2;
                            SearchSlidesPhotosAlbum searchSlidesPhotosAlbum3 = c867050Xt65.f2477Y;
                            if (searchSlidesPhotosAlbum3 != null) {
                                searchSlidesPhotosAlbum3.LIZIZ(aweme5, searchVideoView3.getWidth(), searchVideoView3.getHeight(), map2, ScaleType.AUTO_MODE, false, false, 300L, true, 0);
                            }
                        }
                    }
                }
            });
        }
        if (aweme != null) {
            if (!aweme.isAd()) {
                PhotosService.LIZIZ.LJJIJL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xdu), aweme);
                if (aweme == null) {
                    return;
                }
            }
            x2(false);
            x2(C877420YNl.LIZ(aweme).getShouldShowGestureGuide());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C867050Xt6(View itemView, Fragment fragment, SearchRecomWordModel searchRecomWordModel, C1074360dxH c1074360dxH, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var, String eventType) {
        super(itemView, fragment, searchRecomWordModel, c1074360dxH, interfaceC872300Y3t, c0y11, a0Var, eventType);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.P0 = true;
    }
}
