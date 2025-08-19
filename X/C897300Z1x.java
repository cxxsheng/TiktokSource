package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchLiveStruct;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.profile.ui.WrapStaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

@BtmPage("a1128.b6041")
/* renamed from: X.0Z1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897300Z1x extends C0ZC7<SearchLiveStruct> {
    public boolean T1;
    public C881900Ybx V1;

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z53
    public final String cx() {
        return "search_live";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z53
    public final LifecycleOwner getLifecycleOwner() {
        return this;
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/live/SearchLiveFragment";
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchLiveFragment";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void nW() {
    }

    @Override // X.InterfaceC1176160gbT
    public final String o2() {
        return "live";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final RecyclerView.LayoutManager getLayoutManager() {
        return new WrapStaggeredGridLayoutManager(1);
    }

    public C897300Z1x() {
        BtmSDK.INSTANCE.registerPageClass(C897300Z1x.class, "a1128.b6041", true);
        this.f = C1165780gKj.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (!this.T1) {
            return;
        }
        C881900Ybx c881900Ybx = this.V1;
        if (c881900Ybx != null) {
            c881900Ybx.j = true;
        }
        C878160YQh.LIZ.LIZ(null);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (this.T1 && (OV() instanceof C882840YdT)) {
            BaseAdapter<SearchLiveStruct> baseAdapterOV = OV();
            Intrinsics.checkNotNull(baseAdapterOV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.live.SearchLiveAdapter");
            ((C882840YdT) baseAdapterOV).onStop();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final int GV() {
        int i = 0;
        for (Object obj : VV()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            Integer num = ((TabFeedModel) obj).feedType;
            if (num != null && num.intValue() == 6) {
                return i;
            }
            i = i2;
        }
        return -1;
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        if (this.T1 && (OV() instanceof C882840YdT)) {
            BaseAdapter<SearchLiveStruct> baseAdapterOV = OV();
            Intrinsics.checkNotNull(baseAdapterOV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.live.SearchLiveAdapter");
            ((C882840YdT) baseAdapterOV).onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (!this.T1) {
            return;
        }
        C881900Ybx c881900Ybx = this.V1;
        if (c881900Ybx != null) {
            c881900Ybx.j = false;
        }
        if (OV() instanceof C882840YdT) {
            BaseAdapter<SearchLiveStruct> baseAdapterOV = OV();
            Intrinsics.checkNotNull(baseAdapterOV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.live.SearchLiveAdapter");
            ((C882840YdT) baseAdapterOV).onPause();
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0Z22] */
    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initAdapter() {
        C882840YdT c882840YdT;
        C882840YdT c882840YdT2 = new C882840YdT(getActivity(), this.c, AV(), this, getMRecyclerView());
        c882840YdT2.H = new InterfaceC872300Y3t() { // from class: X.0Z22
            @Override // X.InterfaceC872300Y3t
            public final String getIdentifier() {
                return "key_container_search_live";
            }

            @Override // X.InterfaceC872300Y3t
            public final Fragment getContainerFragment() {
                return this.a;
            }

            @Override // X.InterfaceC872300Y3t
            public final Object getAdapter() {
                return this.a.OV();
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean isActive() {
                return this.a.isViewValid();
            }

            @Override // X.InterfaceC872300Y3t
            public final boolean M() {
                if (this.a.getLifecycle().getCurrentState() == Lifecycle.State.RESUMED && this.a.getUserVisibleHint()) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC872300Y3t
            public final Context getContext() {
                FragmentActivity activity = this.a.getActivity();
                if (activity == null) {
                    RecyclerView mRecyclerView = this.a.getMRecyclerView();
                    if (mRecyclerView != null) {
                        return mRecyclerView.getContext();
                    }
                    return null;
                }
                return activity;
            }
        };
        C881900Ybx c881900Ybx = null;
        c882840YdT2.I = new SearchScrollStateManager(getMRecyclerView(), null, null);
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            SearchScrollStateManager mScrollStateManager = c882840YdT2.I;
            Intrinsics.checkNotNullExpressionValue(mScrollStateManager, "mScrollStateManager");
            c881900Ybx = new C881900Ybx(mRecyclerView, mScrollStateManager);
        }
        SearchScrollStateManager searchScrollStateManager = c882840YdT2.I;
        searchScrollStateManager.LJIIIIZZ = C0Z2L.LIZ;
        searchScrollStateManager.LJII = c881900Ybx;
        this.V1 = c881900Ybx;
        this.T = c882840YdT2;
        this.T1 = true;
        if (C0Z27.LIZ) {
            BaseAdapter<SearchLiveStruct> baseAdapterOV = OV();
            if ((baseAdapterOV instanceof C882840YdT) && (c882840YdT = (C882840YdT) baseAdapterOV) != null) {
                c882840YdT.G = (AbstractC1023460cdB) vW().getModel();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void initPresenter() {
        C882840YdT c882840YdT;
        this.L1 = new C0Z20(this);
        C0Z54<?> c0z54VW = vW();
        Intrinsics.checkNotNull(c0z54VW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.live.SearchLivePresenter");
        c0z54VW.bindModel(new SearchLiveModel());
        vW().LJJ(this);
        vW().b = this;
        vW().LJJLIIIJ(this);
        boolean z = C0Z27.LIZ;
        if (C0Z27.LIZIZ) {
            BaseAdapter<SearchLiveStruct> baseAdapterOV = OV();
            if ((baseAdapterOV instanceof C882840YdT) && (c882840YdT = (C882840YdT) baseAdapterOV) != null) {
                c882840YdT.G = (AbstractC1023460cdB) vW().getModel();
            }
        }
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            SearchIntermediateViewModel.Companion.LIZIZ(activity);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void setBackground(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setBackground(view);
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            viewGroup.setBackgroundResource(R.color.BGPrimary);
        }
    }

    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.T1 && (OV() instanceof C882840YdT)) {
            if (getUserVisibleHint()) {
                BaseAdapter<SearchLiveStruct> baseAdapterOV = OV();
                Intrinsics.checkNotNull(baseAdapterOV, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.live.SearchLiveAdapter");
                ((C882840YdT) baseAdapterOV).onResume();
            } else {
                BaseAdapter<SearchLiveStruct> baseAdapterOV2 = OV();
                Intrinsics.checkNotNull(baseAdapterOV2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.live.SearchLiveAdapter");
                ((C882840YdT) baseAdapterOV2).onPause();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void HV(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.HV(view);
        RecyclerView mRecyclerView = getMRecyclerView();
        if (mRecyclerView != null) {
            SimpleItemAnimator simpleItemAnimator = (SimpleItemAnimator) mRecyclerView.getItemAnimator();
            if (simpleItemAnimator != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            RecyclerView.ItemAnimator itemAnimator = mRecyclerView.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator);
            itemAnimator.setChangeDuration(0L);
            RecyclerView.ItemAnimator itemAnimator2 = mRecyclerView.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator2);
            itemAnimator2.setMoveDuration(0L);
            RecyclerView.ItemAnimator itemAnimator3 = mRecyclerView.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator3);
            itemAnimator3.setAddDuration(0L);
            RecyclerView.ItemAnimator itemAnimator4 = mRecyclerView.getItemAnimator();
            Intrinsics.checkNotNull(itemAnimator4);
            itemAnimator4.setRemoveDuration(0L);
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Aweme aweme;
        int iIntValue;
        RecyclerView mRecyclerView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21) {
            Object obj = event.LIZIZ;
            String aid = null;
            if (obj instanceof Aweme) {
                aweme = (Aweme) obj;
            } else {
                aweme = null;
            }
            BaseAdapter<SearchLiveStruct> baseAdapterOV = OV();
            if ((baseAdapterOV instanceof C882840YdT) && baseAdapterOV != null) {
                if (aweme != null) {
                    aid = aweme.getAid();
                }
                Iterator<SearchLiveStruct> it = baseAdapterOV.mItems.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        SearchLiveStruct next = it.next();
                        if ((next.getLiveAweme() != null && TextUtils.equals(aid, next.getLiveAweme().getAid())) || (next.getReplayAweme() != null && TextUtils.equals(aid, next.getReplayAweme().getAid()))) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                if (numValueOf != null && (iIntValue = numValueOf.intValue()) != -1 && (mRecyclerView = getMRecyclerView()) != null) {
                    mRecyclerView.smoothScrollToPosition(iIntValue);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0XH9
    public final void onRefreshResult(List<? extends SearchLiveStruct> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        C0Z2L.LIZIZ = true;
        super.onRefreshResult(list, z);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
    public final void WV(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.WV(view, bundle);
        UnitUtils.dp2px(8.0d);
        UnitUtils.dp2px(4.0d);
        DmtStatusView mStatusView = getMStatusView();
        if (mStatusView != null) {
            mStatusView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mStatusView.getContext(), R.color.SDQuaternary));
        }
    }
}
