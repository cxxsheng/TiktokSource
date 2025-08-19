package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.IDetailPageOperatorService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.core.VerticalViewPager;
import com.ss.android.ugc.aweme.detail.model.VerificationFilter;
import com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0M40, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M40 extends C0M47 implements InterfaceC2264641Ddj {
    public static final /* synthetic */ int u = 0;
    public Map<Integer, View> d;
    public final Bundle e;
    public C0M48 f;
    public VerticalViewPager g;
    public LoadMoreFrameLayout h;
    public FeedSwipeRefreshLayout j;
    public int k;
    public C0M44 l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f1664m;
    public boolean n;
    public C0M43 o;
    public boolean p;
    public String q;
    public InterfaceC1351250l9s r;
    public AbstractC1023460cdB<?, ?> s;

    /* renamed from: t, reason: collision with root package name */
    public final FeedParam f1665t;

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean E71(C0LO6 c0lo6) {
        return false;
    }

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean R8(int i, Aweme aweme) {
        return false;
    }

    @Override // X.C0Z31
    public final void Sn(boolean z) {
    }

    @Override // X.InterfaceC2264641Ddj
    public final void back() {
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void deleteItem(Object obj) {
        IBatchDetailView.CC.$default$deleteItem(this, obj);
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void deleteItemWithSearchPosition(Object obj) {
        IBatchDetailView.CC.$default$deleteItemWithSearchPosition(this, obj);
    }

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean gA(int i, List list) {
        return false;
    }

    @Override // X.InterfaceC2264641Ddj
    public final Fragment getFragment() {
        return this;
    }

    @Override // X.InterfaceC2264641Ddj
    public final LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // X.C0M47, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/compliance/business/guestmode/detail/fragment/BasicFuncDetailFragment";
    }

    @Override // X.C0M47, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BasicFuncDetailFragment";
    }

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean hP(int i, List list) {
        return false;
    }

    @Override // X.InterfaceC2264641Ddj
    public final /* synthetic */ boolean lV0() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void onBatchDetailFailed(Exception exc) {
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final /* synthetic */ void onBatchDetailLoading() {
        IBatchDetailView.CC.$default$onBatchDetailLoading(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.presenter.IBatchDetailView
    public final void onBatchDetailSuccess(List<Aweme> list, List<VerificationFilter> list2) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC2264711Ddq
    public final void onDetailFailed(Exception exc) {
    }

    @Override // X.InterfaceC2264711Ddq
    public final void onDetailSuccess(Aweme aweme) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemChanged(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeleted(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ void onItemDeletedNew(int i, String str) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemDeletedWithPosition(int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final void onItemInserted(List<Aweme> list, int i) {
    }

    @Override // X.InterfaceC1023630cdS
    public final /* synthetic */ boolean onItemInsertedNew(C21012084x<Aweme> c21012084x) {
        return false;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.d.clear();
    }

    public C0M40() {
        this.d = new LinkedHashMap();
        this.k = -1;
        this.n = true;
        this.q = "";
        this.f1665t = new FeedParam();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0M44 c0m44 = this.l;
        if (c0m44 != null) {
            c0m44.stopPlay();
        }
        InterfaceC1351250l9s interfaceC1351250l9s = this.r;
        if (interfaceC1351250l9s != null) {
            interfaceC1351250l9s.unInit();
        }
        C21629419e5 c21629419e5 = new C21629419e5(21, this.f1664m);
        c21629419e5.LJIIIIZZ = this.k;
        EventBusWrapper.post(c21629419e5);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        String aid;
        String aid2;
        C0M44 c0m44;
        super.onPause();
        if (this.k != -1) {
            VerticalViewPager verticalViewPager = this.g;
            if (verticalViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                verticalViewPager = null;
            }
            for (int childCount = verticalViewPager.getChildCount() - 1; -1 < childCount; childCount--) {
                VerticalViewPager verticalViewPager2 = this.g;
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
                C0M48 c0m48 = this.f;
                if (c0m48 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                    c0m48 = null;
                }
                Aweme aweme2 = (Aweme) ((ArrayList) c0m48.b).get(this.k);
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2) && (c0m44 = this.l) != null) {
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
        if (this.k != -1) {
            VerticalViewPager verticalViewPager = this.g;
            if (verticalViewPager == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                verticalViewPager = null;
            }
            for (int childCount = verticalViewPager.getChildCount() - 1; -1 < childCount; childCount--) {
                VerticalViewPager verticalViewPager2 = this.g;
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
                C0M48 c0m48 = this.f;
                if (c0m48 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                    c0m48 = null;
                }
                Aweme aweme2 = (Aweme) ((ArrayList) c0m48.b).get(this.k);
                if (aweme2 != null) {
                    aid2 = aweme2.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2) && c0m44.LJ() != 2) {
                    C0M44 c0m442 = this.l;
                    if (c0m442 != null) {
                        c0m442.LIZIZ();
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0M40(Bundle bundle) {
        this();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.e = bundle;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        Bundle bundle2 = this.e;
        if (bundle2 == null || (string = bundle2.getString("search_keyword")) == null) {
            string = "";
        }
        this.q = string;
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

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        LoadMoreFrameLayout loadMoreFrameLayout = this.h;
        C0M48 c0m48 = null;
        if (loadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
            loadMoreFrameLayout = null;
        }
        loadMoreFrameLayout.LJIIIZ();
        if (list == null) {
            return;
        }
        C566590M3y c566590M3y = new C566590M3y(list, 0);
        C0M48 c0m482 = this.f;
        if (c0m482 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
        } else {
            c0m48 = c0m482;
        }
        c0m48.LJJ(c566590M3y);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    @Override // X.C0XH9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoadMoreResult(java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r5, boolean r6) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L53
            int r0 = r5.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        Lb:
            java.lang.String r2 = "mLoadMoreLayout"
            if (r0 == 0) goto L45
            int r1 = r5.size()
            com.ss.android.ugc.aweme.compliance.business.guestmode.uiwidget.core.VerticalViewPager r0 = r4.g
            if (r0 != 0) goto L1d
            java.lang.String r0 = "mViewPager"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r3
        L1d:
            int r0 = r0.getCurrentItem()
            int r0 = r0 + 1
            if (r1 > r0) goto L45
            com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout r0 = r4.h
            if (r0 != 0) goto L2d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L2d:
            r0.LJIIJJI()
        L30:
            X.0M3y r1 = new X.0M3y
            r0 = 0
            r1.<init>(r5, r0)
            X.0M48 r0 = r4.f
            if (r0 != 0) goto L43
            java.lang.String r0 = "feedAdapter"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L3f:
            r3.LJJ(r1)
            return
        L43:
            r3 = r0
            goto L3f
        L45:
            com.ss.android.ugc.aweme.feed.widget.LoadMoreFrameLayout r0 = r4.h
            if (r0 != 0) goto L4d
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r3
        L4d:
            r0.LJIIIZ()
            if (r5 != 0) goto L30
            return
        L53:
            r0 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0M40.onLoadMoreResult(java.util.List, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        String string;
        String string2;
        InterfaceC1351250l9s interfaceC1351250l9s;
        Object obj;
        InterfaceC1351250l9s interfaceC1351250l9sLIZ;
        InterfaceC553750Lgw interfaceC553750Lgw;
        MutableLiveData<C566590M3y> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.o = (C0M43) new ViewModelProvider(this, new C566580M3x()).get(C0M43.class);
        this.g = (VerticalViewPager) _$_findCachedViewById(R.id.ifb);
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type android.content.Context");
        C0M43 c0m43 = this.o;
        Intrinsics.checkNotNull(c0m43);
        this.f = new C0M48(activity, this, c0m43);
        VerticalViewPager verticalViewPager = this.g;
        if (verticalViewPager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            verticalViewPager = null;
        }
        C0M48 c0m48 = this.f;
        if (c0m48 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
            c0m48 = null;
        }
        verticalViewPager.setAdapter(c0m48);
        C0M43 c0m432 = this.o;
        if (c0m432 != null && (mutableLiveData = c0m432.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C509070Jr4(new ALambdaS897S0100000_13(this, 108)));
        }
        VerticalViewPager verticalViewPager2 = this.g;
        if (verticalViewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            verticalViewPager2 = null;
        }
        verticalViewPager2.LJFF(new ViewPager.OnPageChangeListener() { // from class: X.0M41
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                String aid;
                String aid2;
                C0M40 c0m40;
                FeedParam feedParam;
                InterfaceC1351250l9s interfaceC1351250l9s2;
                int i2 = i + 3;
                C0M48 c0m482 = this.a.f;
                if (c0m482 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                    c0m482 = null;
                }
                if (i2 > ((ArrayList) c0m482.b).size() && (feedParam = (c0m40 = this.a).f1665t) != null && (interfaceC1351250l9s2 = c0m40.r) != null) {
                    Intrinsics.checkNotNull(feedParam);
                    FeedParam feedParam2 = c0m40.f1665t;
                    Intrinsics.checkNotNull(feedParam2);
                    interfaceC1351250l9s2.request(4, feedParam, feedParam2.getVideoType(), false);
                }
                C0M40 c0m402 = this.a;
                VerticalViewPager verticalViewPager3 = c0m402.g;
                if (verticalViewPager3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                    verticalViewPager3 = null;
                }
                for (int childCount = verticalViewPager3.getChildCount() - 1; -1 < childCount; childCount--) {
                    VerticalViewPager verticalViewPager4 = c0m402.g;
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
                    C0M48 c0m483 = c0m402.f;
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
                        if (!Intrinsics.areEqual(c0m402.f1664m, c0m44.getAweme()) || c0m402.n) {
                            if (c0m402.n) {
                                c0m402.n = false;
                            }
                            C0M44 c0m442 = c0m402.l;
                            if (c0m442 != null) {
                                c0m442.stopPlay();
                            }
                            c0m44.LIZ();
                            c0m402.f1664m = c0m44.getAweme();
                            c0m402.l = c0m44;
                            c0m44.LJI();
                            c0m402.k = i;
                            return;
                        }
                        return;
                    }
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                C0M40 c0m40 = this.a;
                if (!c0m40.p && c0m40.n && f == 0.0f && i2 == 0) {
                    onPageSelected(i);
                }
                if (this.a.p) {
                    onPageSelected(i);
                    this.a.p = false;
                }
            }
        });
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = (FeedSwipeRefreshLayout) _$_findCachedViewById(R.id.ie_);
        this.j = feedSwipeRefreshLayout;
        if (feedSwipeRefreshLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwipeRefreshLayout");
            feedSwipeRefreshLayout = null;
        }
        feedSwipeRefreshLayout.setCanTouch(false);
        LoadMoreFrameLayout loadMoreFrameLayout = (LoadMoreFrameLayout) _$_findCachedViewById(R.id.ie__res_0x7f0a3a5a);
        this.h = loadMoreFrameLayout;
        if (loadMoreFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
            loadMoreFrameLayout = null;
        }
        VerticalViewPager verticalViewPager3 = this.g;
        if (verticalViewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
            verticalViewPager3 = null;
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.j;
        if (feedSwipeRefreshLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSwipeRefreshLayout");
            feedSwipeRefreshLayout2 = null;
        }
        loadMoreFrameLayout.c = verticalViewPager3;
        loadMoreFrameLayout.d = feedSwipeRefreshLayout2;
        LoadMoreFrameLayout loadMoreFrameLayout2 = this.h;
        if (loadMoreFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
            loadMoreFrameLayout2 = null;
        }
        loadMoreFrameLayout2.setLoadMoreListener(new InterfaceC928370a9o() { // from class: X.0M42
            @Override // X.InterfaceC928370a9o
            public final /* synthetic */ void Cc() {
            }

            @Override // X.InterfaceC928370a9o
            public final void onLoadMore() {
                InterfaceC1351250l9s interfaceC1351250l9s2;
                if (NetworkUtils.isNetworkAvailable(this.a.getActivity())) {
                    C0M40 c0m40 = this.a;
                    FeedParam feedParam = c0m40.f1665t;
                    if (feedParam != null && (interfaceC1351250l9s2 = c0m40.r) != null) {
                        Intrinsics.checkNotNull(feedParam);
                        FeedParam feedParam2 = c0m40.f1665t;
                        Intrinsics.checkNotNull(feedParam2);
                        interfaceC1351250l9s2.request(4, feedParam, feedParam2.getVideoType(), false);
                        return;
                    }
                    return;
                }
                LoadMoreFrameLayout loadMoreFrameLayout3 = this.a.h;
                LoadMoreFrameLayout loadMoreFrameLayout4 = null;
                if (loadMoreFrameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
                    loadMoreFrameLayout3 = null;
                }
                final C0M40 c0m402 = this.a;
                TimonTransmit.android_view_View_post(loadMoreFrameLayout3, new Runnable() { // from class: X.0KtY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        DmtToast.makeNegativeToast(c0m402.getContext(), "网络错误", 0).show();
                    }
                });
                LoadMoreFrameLayout loadMoreFrameLayout5 = this.a.h;
                if (loadMoreFrameLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mLoadMoreLayout");
                } else {
                    loadMoreFrameLayout4 = loadMoreFrameLayout5;
                }
                loadMoreFrameLayout4.LJIIIZ();
            }
        });
        FeedParam feedParam = this.f1665t;
        Bundle bundle2 = this.e;
        if (bundle2 != null) {
            string = bundle2.getString("video_from");
        } else {
            string = null;
        }
        feedParam.setFrom(string);
        this.f1665t.setSearchKeyword(this.q);
        AbstractC1023460cdB<?, ?> abstractC1023460cdB = C562600LvD.LIZ;
        if (abstractC1023460cdB != null) {
            this.s = abstractC1023460cdB;
            List<?> items = abstractC1023460cdB.getItems();
            if (items != null) {
                obj = items.get(0);
            } else {
                obj = null;
            }
            if (obj instanceof SearchAwemeFeed) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : items) {
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed");
                    Aweme aweme = ((BaseFlowFeed) obj2).getAweme();
                    if (aweme != null) {
                        arrayList.add(aweme);
                    }
                }
                C0M48 c0m482 = this.f;
                if (c0m482 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                    c0m482 = null;
                }
                c0m482.LJJ(new C566590M3y(arrayList, 0));
            }
            AbstractC1023460cdB<?, ?> abstractC1023460cdB2 = this.s;
            ServiceManager.get();
            Iterator it = MonsterSingleTon.com_ss_android_ugc_aweme_IDetailPageOperatorService(true).iterator();
            while (true) {
                if (it.hasNext()) {
                    HashMap<String, InterfaceC553750Lgw> mapLIZ = ((IDetailPageOperatorService) it.next()).LIZ();
                    if (mapLIZ != null && mapLIZ.get("from_search") != null) {
                        if (mapLIZ != null) {
                            interfaceC553750Lgw = mapLIZ.get("from_search");
                        } else {
                            interfaceC553750Lgw = null;
                        }
                        Intrinsics.checkNotNull(interfaceC553750Lgw);
                        interfaceC1351250l9sLIZ = interfaceC553750Lgw.LIZ(this.f1665t, abstractC1023460cdB2, null);
                    }
                } else {
                    interfaceC1351250l9sLIZ = null;
                    break;
                }
            }
            this.r = interfaceC1351250l9sLIZ;
            if (interfaceC1351250l9sLIZ != null) {
                interfaceC1351250l9sLIZ.bindView(this);
            }
        }
        Bundle bundle3 = this.e;
        if (bundle3 != null) {
            string2 = bundle3.getString("id");
        } else {
            string2 = null;
        }
        C0M48 c0m483 = this.f;
        if (c0m483 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
            c0m483 = null;
        }
        List<Aweme> list = c0m483.b;
        if (list != null) {
            if (string2 != null) {
                ArrayList arrayList2 = (ArrayList) list;
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    if (Intrinsics.areEqual(((Aweme) arrayList2.get(i)).getAid(), string2)) {
                        VerticalViewPager verticalViewPager4 = this.g;
                        if (verticalViewPager4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
                            verticalViewPager4 = null;
                        }
                        verticalViewPager4.setCurrentItem(i);
                        C0M48 c0m484 = this.f;
                        if (c0m484 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("feedAdapter");
                            c0m484 = null;
                        }
                        c0m484.notifyDataSetChanged();
                    }
                }
                return;
            }
            return;
        }
        FeedParam feedParam2 = this.f1665t;
        if (feedParam2 != null && (interfaceC1351250l9s = this.r) != null) {
            Intrinsics.checkNotNull(feedParam2);
            FeedParam feedParam3 = this.f1665t;
            Intrinsics.checkNotNull(feedParam3);
            interfaceC1351250l9s.request(2, feedParam2, feedParam3.getVideoType(), false);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d055e, viewGroup, false);
    }
}
