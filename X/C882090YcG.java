package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPageInstance;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.mixfeed.abtest.SearchCardStatusTriggerRefactorFirstExp;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.FeedViewConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.search.abtest.experiment.DoubleColumnRSOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.RsStyleOptEnableExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.VideoSearchCardRevisionVideo;
import com.ss.android.ugc.aweme.search.relatedword.SearchRecomWordModel;
import com.ss.android.ugc.aweme.settings.SearchVideoRecommendWordVhFindSettings;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.0YcG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C882090YcG extends C0Z6I {
    public static final /* synthetic */ int w = 0;
    public SearchRecomWordModel v;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.C0Z77
    public final int vL() {
        Double d;
        Integer numValueOf;
        Double d2;
        Map<String, Double> map = SearchLoadMoreRemainsAB.LIZ;
        if (SearchAbPreloadExp.LIZIZ) {
            Map map2 = (Map) SearchLoadMoreRemainsAB.LIZIZ.getValue();
            if (map2 != null && (d2 = (Double) map2.get(UGCMonitor.TYPE_VIDEO)) != null) {
                numValueOf = Integer.valueOf((int) d2.doubleValue());
            } else {
                return 1;
            }
        } else {
            Map map3 = (Map) ABManager.getInstance().getValueSafely(true, "search_trigger_load_more_remain_count", 31744, Map.class, SearchLoadMoreRemainsAB.LIZ);
            if (map3 != null && (d = (Double) map3.get(UGCMonitor.TYPE_VIDEO)) != null) {
                numValueOf = Integer.valueOf((int) d.doubleValue());
            } else {
                return 1;
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 1;
    }

    public final void Z0() {
        List<FeedStructModel> flatList;
        Integer numValueOf;
        Object data;
        FeedModel feedModelLJIJJLI;
        C0Z65 c0z65 = this.f;
        if (c0z65 != null && (feedModelLJIJJLI = c0z65.LJIJJLI()) != null) {
            flatList = feedModelLJIJJLI.getFlatList();
        } else {
            flatList = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flatListSize:");
        if (flatList != null) {
            numValueOf = Integer.valueOf(flatList.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
        if (flatList != null) {
            SearchRecomWordModel searchRecomWordModel = this.v;
            if (searchRecomWordModel != null) {
                ((HashSet) searchRecomWordModel.d).clear();
            }
            List listB1 = b1(flatList);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(" filterSize:");
            ArrayList arrayList = (ArrayList) listB1;
            sb2.append(arrayList.size());
            StringBuilderCache.release(sb2);
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                BusinessDataItem businessDataItem = ((FeedStructModel) next).getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if ((data instanceof BaseFlowFeed) && C0YQP.LIZ((BaseFlowFeed) data)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(" mark");
                    sb3.append(i);
                    StringBuilderCache.release(sb3);
                    SearchRecomWordModel searchRecomWordModel2 = this.v;
                    if (searchRecomWordModel2 != null) {
                        ((HashSet) searchRecomWordModel2.d).add(Integer.valueOf(i));
                    }
                }
                i = i2;
            }
        }
    }

    public C882090YcG(FeedViewConfig feedViewConfig) {
        super(feedViewConfig);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final /* bridge */ /* synthetic */ void LJJIIJ(Object obj) {
        LJJIIJ((C898510Z6o) obj);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    /* renamed from: P0 */
    public final void LJJIIJ(C898510Z6o data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJJIIJ(data);
        a1(data);
        Z0();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void U0(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        BtmSDK.INSTANCE.registerPageInstance(new BtmPageInstance(new WeakReference(moduleContext.LIZIZ), "a1128.b0534", true, false, false, null));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        Fragment fragment = moduleContext.LIZIZ;
        Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment");
        ((TabSearchModuleFeedFragment) fragment).A = C1165780gKj.LIZJ;
        SearchRecomWordModel searchRecomWordModel = (SearchRecomWordModel) ViewModelProviders.of(moduleContext.LIZIZ).get(SearchRecomWordModel.class);
        this.v = searchRecomWordModel;
        if (searchRecomWordModel != null) {
            Fragment fragment2 = moduleContext.LIZIZ;
            Intrinsics.checkNotNullParameter(fragment2, "fragment");
            searchRecomWordModel.a = new WeakReference<>(fragment2);
        }
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
    }

    public static List b1(List list) {
        BusinessDataItem businessDataItem;
        Integer type;
        Integer type2;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            FeedStructModel feedStructModel = (FeedStructModel) obj;
            BusinessDataItem businessDataItem2 = feedStructModel.getBusinessDataItem();
            if ((businessDataItem2 != null && (type2 = businessDataItem2.getType()) != null && type2.intValue() == 66667) || ((businessDataItem = feedStructModel.getBusinessDataItem()) != null && (type = businessDataItem.getType()) != null && type.intValue() == 1)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final void a1(C898510Z6o c898510Z6o) {
        Object data;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        if (RsStyleOptEnableExperiment.LIZ()) {
            for (FeedStructModel feedStructModel : c898510Z6o.getFlatList()) {
                BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                if (businessDataItem != null) {
                    data = businessDataItem.getData();
                } else {
                    data = null;
                }
                if ((data instanceof SearchAwemeFeed) && C0YQP.LIZ((BaseFlowFeed) data) && C0G0D.LIZ(((SearchAwemeFeed) data).getRelatedWordList()).size() < DoubleColumnRSOptExperiment.LIZ()) {
                    EnsureManager.ensureNotReachHere("video search rs data invalid, card will be removed");
                    C0Z65 c0z65 = this.f;
                    if (c0z65 != null && (treeEditApiLLZZ = c0z65.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModel)) != null) {
                        flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
                    }
                }
            }
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        String aid;
        String strR2;
        C0YBY c0yby;
        AbstractC874350YBq abstractC874350YBq;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 21) {
            C878160YQh.LIZ.LIZ(null);
            Object obj = event.LIZIZ;
            if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (((Boolean) SearchVideoRecommendWordVhFindSettings.LIZ.getValue()).booleanValue()) {
                C882100YcH c882100YcH = new C882100YcH(this);
                final long jCurrentTimeMillis = System.currentTimeMillis() - event.LJFF;
                if (aid != null && aid.length() != 0) {
                    View feedView = getFeedView();
                    RunnableC878050YPw runnableC878050YPw = new RunnableC878050YPw(0, feedView, new Consumer() { // from class: X.0Yb1
                        @Override // androidx.core.util.Consumer
                        public final void accept(Object obj2) {
                            C0YBY c0yby2 = (C0YBY) obj2;
                            if (c0yby2 != null) {
                                c0yby2.F2(jCurrentTimeMillis);
                            }
                        }
                    }, new C882100YcH(this), c882100YcH, aid);
                    long j = 0;
                    TimonTransmit.android_view_View_postDelayed(feedView, runnableC878050YPw, j);
                    if (VideoSearchCardRevisionVideo.LIZ() && !SearchCardStatusTriggerRefactorFirstExp.LIZ()) {
                        View feedView2 = getFeedView();
                        TimonTransmit.android_view_View_postDelayed(feedView2, new RunnableC878040YPv(0, feedView2, new Consumer() { // from class: X.0YaW
                            @Override // androidx.core.util.Consumer
                            public final void accept(Object obj2) {
                                InterfaceC880970YaS interfaceC880970YaS = (InterfaceC880970YaS) obj2;
                                if (interfaceC880970YaS != null) {
                                    interfaceC880970YaS.LIZJ(interfaceC880970YaS.LJIIJ());
                                }
                            }
                        }, new C882100YcH(this), c882100YcH, this, aid), j);
                        View feedView3 = getFeedView();
                        TimonTransmit.android_view_View_postDelayed(feedView3, new RunnableC878030YPu(0, feedView3, new Consumer() { // from class: X.0YaX
                            @Override // androidx.core.util.Consumer
                            public final void accept(Object obj2) {
                                InterfaceC880970YaS interfaceC880970YaS = (InterfaceC880970YaS) obj2;
                                if (interfaceC880970YaS != null) {
                                    interfaceC880970YaS.LIZJ(interfaceC880970YaS.LJIIJ());
                                }
                            }
                        }, new C882100YcH(this), c882100YcH, this, aid), j);
                        View feedView4 = getFeedView();
                        TimonTransmit.android_view_View_postDelayed(feedView4, new RunnableC882070YcE(0, feedView4, new Consumer() { // from class: X.0YaV
                            @Override // androidx.core.util.Consumer
                            public final void accept(Object obj2) {
                                InterfaceC880970YaS interfaceC880970YaS = (InterfaceC880970YaS) obj2;
                                if (interfaceC880970YaS != null) {
                                    interfaceC880970YaS.LJIJ();
                                    interfaceC880970YaS.LIZJ(interfaceC880970YaS.LJIIJ());
                                }
                            }
                        }, new C882100YcH(this), c882100YcH, this, aid), j);
                        return;
                    }
                    return;
                }
                return;
            }
            if (aid == null || aid.length() == 0) {
                return;
            }
            for (Object obj2 : new C882100YcH(this).LIZIZ()) {
                if ((obj2 instanceof C0YBY) && (abstractC874350YBq = (AbstractC874350YBq) obj2) != null) {
                    strR2 = abstractC874350YBq.r2();
                } else {
                    strR2 = null;
                }
                if (Intrinsics.areEqual(strR2, aid)) {
                    if (!(obj2 instanceof C0YBY) || (c0yby = (C0YBY) obj2) == null) {
                        return;
                    }
                    c0yby.F2(System.currentTimeMillis() - event.LJFF);
                    return;
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, X.InterfaceC891850Ys0
    public final /* bridge */ /* synthetic */ void LLLF(Object obj, C1184720gpH c1184720gpH) {
        T0((C898510Z6o) obj, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule
    public final void T0(C898510Z6o data, C1184720gpH<C898510Z6o> c1184720gpH) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.T0(data, c1184720gpH);
        SearchRecomWordModel searchRecomWordModel = this.v;
        if (searchRecomWordModel != null) {
            searchRecomWordModel.reset();
        }
        a1(data);
        Z0();
    }

    @Override // X.C0Z6I, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment;
        Integer numValueOf;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            Context context = fragment.getContext();
            if (context != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
            } else {
                numValueOf = null;
                if (fragment == null) {
                    return;
                }
            }
            View view3 = fragment.getView();
            if (view3 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z2u);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
            if (fragment != null && (view2 = fragment.getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0zj_res_0x7f0aaf7f)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                if (numValueOf != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(numValueOf.intValue());
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                layoutParams.height = (int) C938603ev.LIZ(372);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
        }
    }
}
