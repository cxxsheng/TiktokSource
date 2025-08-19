package X;

import Y.ACListenerS50S0100000_13;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.core.VerticalViewPager;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.fetchfeed.BasicFuncFeedFetchPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0M3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566560M3v extends C0M47 implements C0M5A, InterfaceC202384140t {
    public FrameLayout f;
    public C0M48 g;
    public VerticalViewPager h;
    public C0M44 k;
    public Aweme l;
    public C0M43 n;
    public boolean o;
    public boolean q;
    public InterfaceC202449143g r;
    public FeedSwipeRefreshLayout s;

    /* renamed from: t, reason: collision with root package name */
    public LoadMoreFrameLayout f1663t;
    public DmtStatusView u;
    public int v;
    public Map<Integer, View> d = new LinkedHashMap();
    public final BasicFuncFeedFetchPresenter e = new BasicFuncFeedFetchPresenter(this);
    public int j = -1;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1662m = true;
    public int p = -1;

    @Override // X.C0M47, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/business/guestmode/recommend/fragment/BasicFuncFeedRecommendFragment";
    }

    @Override // X.C0M47, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BasicFuncFeedRecommendFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0M44 c0m44 = this.k;
        if (c0m44 != null) {
            c0m44.stopPlay();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public final void uV() {
        LoadMoreFrameLayout loadMoreFrameLayout = this.f1663t;
        if (loadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
            loadMoreFrameLayout = null;
        }
        TimonTransmit.android_view_View_post(loadMoreFrameLayout, new Runnable() { // from class: X.0M3X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DmtToast.makeNegativeToast(this.a.getContext(), "网络错误", 0).show();
            }
        });
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String aid;
        String aid2;
        C0M44 c0m44;
        super.onPause();
        if (this.j != -1) {
            VerticalViewPager verticalViewPager = this.h;
            if (verticalViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                verticalViewPager = null;
            }
            for (int childCount = verticalViewPager.getChildCount() - 1; -1 < childCount; childCount--) {
                VerticalViewPager verticalViewPager2 = this.h;
                if (verticalViewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    verticalViewPager2 = null;
                }
                Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager2, childCount).getTag(R.id.bql);
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.core.IFeedViewHolder");
                Aweme aweme = ((C0M44) tag).getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                C0M48 c0m48 = this.g;
                if (c0m48 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                    c0m48 = null;
                }
                Aweme aweme2 = (Aweme) ((ArrayList) c0m48.b).get(this.j);
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2) && (c0m44 = this.k) != null) {
                    c0m44.pausePlay();
                }
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        String aid;
        String aid2;
        super.onResume();
        if (this.j != -1) {
            VerticalViewPager verticalViewPager = this.h;
            if (verticalViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                verticalViewPager = null;
            }
            for (int childCount = verticalViewPager.getChildCount() - 1; -1 < childCount; childCount--) {
                VerticalViewPager verticalViewPager2 = this.h;
                if (verticalViewPager2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    verticalViewPager2 = null;
                }
                Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager2, childCount).getTag(R.id.bql);
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.core.IFeedViewHolder");
                C0M44 c0m44 = (C0M44) tag;
                Aweme aweme = c0m44.getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                C0M48 c0m48 = this.g;
                if (c0m48 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                    c0m48 = null;
                }
                Aweme aweme2 = (Aweme) ((ArrayList) c0m48.b).get(this.j);
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2) && c0m44.LJ() != 2) {
                    C0M44 c0m442 = this.k;
                    if (c0m442 != null) {
                        c0m442.LIZIZ();
                        return;
                    }
                    return;
                }
            }
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        if (interfaceC202449143g != null) {
            this.r = interfaceC202449143g;
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C0M5A
    public final void onFailure(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        FrameLayout frameLayout = this.f;
        DmtStatusView dmtStatusView = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingLayer");
            frameLayout = null;
        }
        frameLayout.setVisibility(8);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.s;
        if (feedSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwipeRefreshLayout");
            feedSwipeRefreshLayout = null;
        }
        feedSwipeRefreshLayout.setRefreshing(false);
        LoadMoreFrameLayout loadMoreFrameLayout = this.f1663t;
        if (loadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
            loadMoreFrameLayout = null;
        }
        loadMoreFrameLayout.LJIIL();
        InterfaceC202449143g interfaceC202449143g = this.r;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onRefreshFinish();
        }
        if (!NetworkUtils.isNetworkAvailable(requireContext())) {
            C0M48 c0m48 = this.g;
            if (c0m48 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                c0m48 = null;
            }
            if (c0m48.getCount() <= 0) {
                DmtStatusView dmtStatusView2 = this.u;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusLayout");
                } else {
                    dmtStatusView = dmtStatusView2;
                }
                dmtStatusView.showError();
            }
        }
    }

    @Override // X.C0M5A
    public final void Ef(C566590M3y itemParams) {
        Integer numValueOf;
        boolean z;
        Intrinsics.checkNotNullParameter(itemParams, "itemParams");
        FrameLayout frameLayout = this.f;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingLayer");
            frameLayout = null;
        }
        frameLayout.setVisibility(8);
        List<Aweme> list = itemParams.LIZ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && itemParams.LIZ.size() > 0) {
            DmtStatusView dmtStatusView = this.u;
            if (dmtStatusView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusLayout");
                dmtStatusView = null;
            }
            dmtStatusView.reset(true);
        } else {
            DmtStatusView dmtStatusView2 = this.u;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mStatusLayout");
                dmtStatusView2 = null;
            }
            dmtStatusView2.showEmpty();
        }
        if (itemParams.LIZIZ == 0) {
            this.j = -1;
            C0M44 c0m44 = this.k;
            if (c0m44 != null) {
                c0m44.stopPlay();
            }
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.s;
        if (feedSwipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwipeRefreshLayout");
            feedSwipeRefreshLayout2 = null;
        }
        feedSwipeRefreshLayout2.setRefreshing(false);
        if (itemParams.LIZIZ == 1) {
            List<Aweme> list2 = itemParams.LIZ;
            if (list2 != null && list2.size() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                LoadMoreFrameLayout loadMoreFrameLayout = this.f1663t;
                if (loadMoreFrameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
                    loadMoreFrameLayout = null;
                }
                loadMoreFrameLayout.LJIIJJI();
            } else {
                LoadMoreFrameLayout loadMoreFrameLayout2 = this.f1663t;
                if (loadMoreFrameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
                    loadMoreFrameLayout2 = null;
                }
                loadMoreFrameLayout2.LJIIIZ();
            }
        }
        this.o = true;
        C0M48 c0m48 = this.g;
        if (c0m48 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
            c0m48 = null;
        }
        c0m48.LJJ(itemParams);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = this.s;
        if (feedSwipeRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwipeRefreshLayout");
        } else {
            feedSwipeRefreshLayout = feedSwipeRefreshLayout3;
        }
        feedSwipeRefreshLayout.setRefreshing(false);
        if (this.q) {
            this.q = false;
        }
        InterfaceC202449143g interfaceC202449143g = this.r;
        if (interfaceC202449143g != null) {
            interfaceC202449143g.onRefreshFinish();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FrameLayout frameLayout = (FrameLayout) _$_findCachedViewById(R.id.ih4);
        this.f = frameLayout;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadingLayer");
            frameLayout = null;
        }
        frameLayout.setVisibility(0);
        BasicFuncFeedFetchPresenter basicFuncFeedFetchPresenter = this.e;
        if (basicFuncFeedFetchPresenter != null) {
            basicFuncFeedFetchPresenter.LIZJ();
        }
        BasicFuncFeedFetchPresenter basicFuncFeedFetchPresenter2 = this.e;
        basicFuncFeedFetchPresenter2.getClass();
        ((ArrayList) basicFuncFeedFetchPresenter2.LIZIZ).add(this);
        this.n = (C0M43) new ViewModelProvider(this, new C566580M3x()).get(C0M43.class);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        C0M43 c0m43 = this.n;
        Intrinsics.checkNotNull(c0m43);
        this.g = new C0M48(activity, this, c0m43);
        VerticalViewPager verticalViewPager = (VerticalViewPager) _$_findCachedViewById(R.id.ifb);
        this.h = verticalViewPager;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            verticalViewPager = null;
        }
        C0M48 c0m48 = this.g;
        if (c0m48 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
            c0m48 = null;
        }
        verticalViewPager.setAdapter(c0m48);
        VerticalViewPager verticalViewPager2 = this.h;
        if (verticalViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            verticalViewPager2 = null;
        }
        verticalViewPager2.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0M3w
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.v = i;
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                String aid;
                String aid2;
                C566560M3v c566560M3v = this.a;
                if (i > c566560M3v.p) {
                    c566560M3v.p = i;
                }
                if (!c566560M3v.q) {
                    int i2 = i + 3;
                    C0M48 c0m482 = c566560M3v.g;
                    if (c0m482 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                        c0m482 = null;
                    }
                    if (i2 > ((ArrayList) c0m482.b).size()) {
                        this.a.e.LIZIZ();
                    }
                }
                C566560M3v c566560M3v2 = this.a;
                VerticalViewPager verticalViewPager3 = c566560M3v2.h;
                if (verticalViewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    verticalViewPager3 = null;
                }
                for (int childCount = verticalViewPager3.getChildCount() - 1; -1 < childCount; childCount--) {
                    VerticalViewPager verticalViewPager4 = c566560M3v2.h;
                    if (verticalViewPager4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                        verticalViewPager4 = null;
                    }
                    Object tag = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(verticalViewPager4, childCount).getTag(R.id.bql);
                    Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.core.IFeedViewHolder");
                    C0M44 c0m44 = (C0M44) tag;
                    Aweme aweme = c0m44.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    C0M48 c0m483 = c566560M3v2.g;
                    if (c0m483 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                        c0m483 = null;
                    }
                    Aweme aweme2 = (Aweme) ((ArrayList) c0m483.b).get(i);
                    if (aweme2 != null) {
                        aid2 = aweme2.getAid();
                    } else {
                        aid2 = null;
                    }
                    if (Intrinsics.areEqual(aid, aid2)) {
                        C2002107m4.cl1(c566560M3v2.getActivity(), c0m44.getAweme());
                        if (!Intrinsics.areEqual(c566560M3v2.l, c0m44.getAweme()) || c566560M3v2.f1662m) {
                            if (c566560M3v2.f1662m) {
                                c566560M3v2.f1662m = false;
                            }
                            C0M44 c0m442 = c566560M3v2.k;
                            if (c0m442 != null) {
                                c0m442.stopPlay();
                            }
                            c0m44.LIZ();
                            c566560M3v2.l = c0m44.getAweme();
                            c566560M3v2.k = c0m44;
                            c0m44.LJI();
                            c566560M3v2.j = i;
                            return;
                        }
                        return;
                    }
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                C566560M3v c566560M3v = this.a;
                if (!c566560M3v.o && c566560M3v.f1662m && f == 0.0f && i2 == 0) {
                    onPageSelected(i);
                }
                C566560M3v c566560M3v2 = this.a;
                if (c566560M3v2.o && c566560M3v2.v == 0) {
                    onPageSelected(i);
                    this.a.o = false;
                }
            }
        });
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) _$_findCachedViewById(R.id.ie_);
        this.s = feedSwipeRefreshLayout;
        if (feedSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwipeRefreshLayout");
            feedSwipeRefreshLayout = null;
        }
        feedSwipeRefreshLayout.setOnSwipeChangeListener(this.r);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.s;
        if (feedSwipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwipeRefreshLayout");
            feedSwipeRefreshLayout2 = null;
        }
        VerticalViewPager verticalViewPager3 = this.h;
        if (verticalViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            verticalViewPager3 = null;
        }
        feedSwipeRefreshLayout2.setViewPager(verticalViewPager3);
        FeedSwipeRefreshLayout feedSwipeRefreshLayout3 = this.s;
        if (feedSwipeRefreshLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwipeRefreshLayout");
            feedSwipeRefreshLayout3 = null;
        }
        feedSwipeRefreshLayout3.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.0LZx
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                if (NetworkUtils.isNetworkAvailable(this.a.getActivity())) {
                    this.a.e.LIZJ();
                    this.a.q = true;
                } else {
                    this.a.uV();
                }
            }
        });
        LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) _$_findCachedViewById(R.id.ie__res_0x7f0a3a5a);
        this.f1663t = loadMoreFrameLayout;
        if (loadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
            loadMoreFrameLayout = null;
        }
        VerticalViewPager verticalViewPager4 = this.h;
        if (verticalViewPager4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            verticalViewPager4 = null;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout4 = this.s;
        if (feedSwipeRefreshLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwipeRefreshLayout");
            feedSwipeRefreshLayout4 = null;
        }
        loadMoreFrameLayout.c = verticalViewPager4;
        loadMoreFrameLayout.d = feedSwipeRefreshLayout4;
        LoadMoreFrameLayout loadMoreFrameLayout2 = this.f1663t;
        if (loadMoreFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
            loadMoreFrameLayout2 = null;
        }
        loadMoreFrameLayout2.setLoadMoreListener(new InterfaceC928370a9o() { // from class: X.0LaF
            @Override // X.InterfaceC928370a9o
            public final /* synthetic */ void Cc() {
            }

            @Override // X.InterfaceC928370a9o
            public final void onLoadMore() {
                if (NetworkUtils.isNetworkAvailable(this.a.getActivity())) {
                    this.a.e.LIZIZ();
                    return;
                }
                this.a.uV();
                LoadMoreFrameLayout loadMoreFrameLayout3 = this.a.f1663t;
                if (loadMoreFrameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
                    loadMoreFrameLayout3 = null;
                }
                loadMoreFrameLayout3.LJIIIZ();
            }
        });
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.ie__res_0x7f0a3a5c);
        this.u = dmtStatusView;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStatusLayout");
            dmtStatusView = null;
        }
        DmtStatusView.Builder builder = new DmtStatusView.Builder(dmtStatusView.getContext());
        builder.LJIIIZ(new DmtLoadingLayout(dmtStatusView.getContext()));
        DmtDefaultView dmtDefaultView = new DmtDefaultView(dmtStatusView.getContext(), null);
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(dmtDefaultView.getContext());
        builder2.title(R.string.__res_0x7f11b48d);
        builder2.desc(R.string.__res_0x7f11b489);
        builder2.LIZLLL(R.drawable.__res_0x7f0840bf);
        builder2.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS50S0100000_13(this, 290));
        builder2.needLimitedRefreshWhenFestival();
        dmtDefaultView.setStatus(builder2.build());
        builder.setErrorView(dmtDefaultView);
        DmtDefaultView dmtDefaultView2 = new DmtDefaultView(dmtStatusView.getContext(), null);
        DmtDefaultStatus.Builder builder3 = new DmtDefaultStatus.Builder(dmtDefaultView2.getContext());
        builder3.desc(R.string.__res_0x7f112b49);
        dmtDefaultView2.setStatus(builder3.build());
        builder.setEmptyView(dmtDefaultView2);
        dmtStatusView.setBuilder(builder);
        dmtStatusView.onColorModeChange(1);
        dmtStatusView.setUseScreenHeight(dmtStatusView.getContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c));
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0560, viewGroup, false);
    }
}
