package X;

import Y.AObjectS159S0100000_21;
import Y.AObjectS77S0200000_21;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.deduplication.SearchDeleteItemAdapterHelper;
import com.ss.android.ugc.aweme.discover.model.suggest.RecomWordData;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.CachalotFeedViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.featurecenter.SearchGeneralCommonFeatureModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.feedback.RequestLayoutAfterDeleteItem;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo.CachalotMixRepoModule;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInnerRerankDeleteDuplicateCardAB;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.search.adapter.phone.SearchMultiColumnUtils;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.model.FlatFeedModelToListHelper$makeNodeEditTransaction$1;
import com.ss.ugc.android.cachalot.core.model.TreeEditApi;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yl9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887600Yl9 extends BaseModule implements InterfaceC887980Yll, InterfaceC888040Ylr {
    public InterfaceC887610YlA d;
    public InterfaceC891850Ys0<C898510Z6o> e;
    public Pair<String, ? extends List<Aweme>> f = new Pair<>(null, new ArrayList());
    public final boolean g;
    public final SearchDeleteItemAdapterHelper h;

    @Override // X.InterfaceC887980Yll
    public final int LLLLLLLLLL() {
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            return c0zhlB0.hashCode();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
    }

    @Override // X.InterfaceC888040Ylr
    public final boolean LLLLLZ() {
        int i;
        SearchDeleteItemAdapterHelper searchDeleteItemAdapterHelper = this.h;
        if (searchDeleteItemAdapterHelper != null) {
            i = searchDeleteItemAdapterHelper.LIZIZ;
        } else {
            i = 0;
        }
        if (i < C776670URy.LIZ.LIZ()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        SearchDeleteItemAdapterHelper searchDeleteItemAdapterHelper = this.h;
        if (searchDeleteItemAdapterHelper != null) {
            searchDeleteItemAdapterHelper.LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        SearchDeleteItemAdapterHelper searchDeleteItemAdapterHelper = this.h;
        if (searchDeleteItemAdapterHelper != null) {
            searchDeleteItemAdapterHelper.LIZIZ();
        }
    }

    public C887600Yl9() {
        boolean z;
        if (SearchInnerRerankDeleteDuplicateCardAB.LIZ() && MixSearchReRankExperiment.LIZ()) {
            z = true;
        } else {
            z = false;
        }
        this.g = z;
        this.h = new SearchDeleteItemAdapterHelper(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
    }

    public final void K0(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetInnerRerankAwemePair: ");
        sb.append(str);
        CachalotALog.LJ("DeleteItemModule", StringBuilderCache.release(sb));
        this.f = new Pair<>(str, new ArrayList());
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        InterfaceC887610YlA interfaceC887610YlA;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0;
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C874120YAt c874120YAt = moduleContext.LIZLLL;
        Object obj = null;
        if (c874120YAt != null) {
            Iterator<T> it = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    if (next3 instanceof InterfaceC887610YlA) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            if (!(next3 instanceof InterfaceC887610YlA)) {
                next3 = null;
            }
            interfaceC887610YlA = (InterfaceC887610YlA) next3;
        } else {
            interfaceC887610YlA = null;
        }
        this.d = interfaceC887610YlA;
        C874120YAt c874120YAt2 = moduleContext.LIZLLL;
        if (c874120YAt2 != null) {
            Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (!(next2 instanceof InterfaceC891850Ys0)) {
                next2 = null;
            }
            interfaceC891850Ys0 = (InterfaceC891850Ys0) next2;
        } else {
            interfaceC891850Ys0 = null;
        }
        this.e = interfaceC891850Ys0;
        if (interfaceC891850Ys0 != null) {
            interfaceC891850Ys0.LLII(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 268));
        }
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next = it3.next();
                if (next instanceof C0Z12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z12) {
            obj = next;
        }
        C0Z12 c0z12 = (C0Z12) obj;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 17));
        }
    }

    public final void L0(Aweme aweme) {
        Fragment fragment;
        int iLIZJ;
        Integer numValueOf;
        Set<Integer> set;
        C874120YAt c874120YAt;
        Object next;
        C898510Z6o c898510Z6oK0;
        List<FeedStructModel> flatList;
        Object data;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            int i = 0;
            if (aweme != null) {
                C0ZHL c0zhlB02 = B0();
                if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
                    Iterator<T> it = c874120YAt.LIZIZ().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof CachalotFeedViewModule) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    if (!(next instanceof CachalotFeedViewModule)) {
                        next = null;
                    }
                    CachalotFeedViewModule cachalotFeedViewModule = (CachalotFeedViewModule) next;
                    if (cachalotFeedViewModule != null && (c898510Z6oK0 = cachalotFeedViewModule.K0()) != null && (flatList = c898510Z6oK0.getFlatList()) != null) {
                        Iterator<FeedStructModel> it2 = flatList.iterator();
                        i = 0;
                        while (true) {
                            if (it2.hasNext()) {
                                BusinessDataItem businessDataItem = it2.next().getBusinessDataItem();
                                if (businessDataItem != null && (data = businessDataItem.getData()) != null && (data instanceof SearchMixFeed)) {
                                    SearchMixFeed searchMixFeed = (SearchMixFeed) data;
                                    if (searchMixFeed.isAweme() && searchMixFeed.getAweme() != null && Intrinsics.areEqual(aweme, searchMixFeed.getAweme())) {
                                        break;
                                    }
                                }
                                i++;
                            } else {
                                i = -1;
                                break;
                            }
                        }
                    }
                }
                RecomWordData value = ((SearchRecomWordModel) ViewModelProviders.of(fragment).get(SearchRecomWordModel.class)).cl1().getValue();
                if (value != null) {
                    iLIZJ = value.LIZJ();
                } else {
                    iLIZJ = -1;
                }
                RecomWordData value2 = ((SearchRecomWordModel) ViewModelProviders.of(fragment).get(SearchRecomWordModel.class)).cl1().getValue();
                if (iLIZJ > i) {
                    NextLiveData<RecomWordData> nextLiveDataCl1 = ((SearchRecomWordModel) ViewModelProviders.of(fragment).get(SearchRecomWordModel.class)).cl1();
                    if (value2 != null) {
                        value2.setDisplayingIndex(iLIZJ - 1);
                        value2.setPerformDelete(true);
                    }
                    nextLiveDataCl1.setValue(value2);
                }
                if (iLIZJ == i) {
                    NextLiveData<RecomWordData> nextLiveDataCl12 = ((SearchRecomWordModel) ViewModelProviders.of(fragment).get(SearchRecomWordModel.class)).cl1();
                    if (value2 != null) {
                        value2.setDisplayingIndex(-1);
                    }
                    nextLiveDataCl12.setValue(value2);
                }
                if (SearchMultiColumnOptV1.LIZ()) {
                    numValueOf = Integer.valueOf(SearchMultiColumnUtils.LIZIZ(fragment));
                } else {
                    Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
                    MultiColumnViewModel multiColumnViewModelLIZIZ = C886210Yiu.LIZIZ(fragment.getContext());
                    if (multiColumnViewModelLIZIZ != null) {
                        numValueOf = Integer.valueOf(multiColumnViewModelLIZIZ.al1());
                    } else {
                        return;
                    }
                }
                if (numValueOf != null) {
                    int iIntValue = numValueOf.intValue();
                    SearchRecomWordModel searchRecomWordModel = (SearchRecomWordModel) ViewModelProviders.of(fragment).get(SearchRecomWordModel.class);
                    if (searchRecomWordModel.Zk1(iIntValue)) {
                        set = searchRecomWordModel.f;
                    } else {
                        set = searchRecomWordModel.e;
                    }
                    HashSet hashSet = new HashSet();
                    Iterator<Integer> it3 = set.iterator();
                    while (it3.hasNext()) {
                        int iIntValue2 = it3.next().intValue();
                        if (i <= iIntValue2) {
                            iIntValue2--;
                        }
                        hashSet.add(Integer.valueOf(iIntValue2));
                    }
                    ((SearchRecomWordModel) ViewModelProviders.of(fragment).get(SearchRecomWordModel.class)).hl1(i, hashSet, iIntValue);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0337  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x033d  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0355  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v2, types: [com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.repo.CachalotMixRepoModule] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void J0(com.ss.android.ugc.aweme.feed.model.Aweme r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C887600Yl9.J0(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008c  */
    @Override // X.InterfaceC888040Ylr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFF(java.lang.String r13, com.ss.android.ugc.aweme.feed.model.Aweme r14, java.util.Map r15) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C887600Yl9.LLLFF(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, java.util.Map):void");
    }

    public final void I0(FeedStructModel feedStructModel, Object obj, FragmentActivity fragmentActivity, String str) {
        CachalotMixRepoModule cachalotMixRepoModule;
        C874120YAt c874120YAt;
        Object next;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        TreeEditApi treeEditApiLLZZ;
        FlatFeedModelToListHelper$makeNodeEditTransaction$1 flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ;
        List<Object> listLJJIIZ;
        C874120YAt c874120YAt2;
        Object next2;
        CachalotALog.LJ("DeleteItemModule", "remove feedStruct");
        InterfaceC887610YlA interfaceC887610YlA = this.d;
        Object obj2 = null;
        if (interfaceC887610YlA instanceof CachalotMixRepoModule) {
            cachalotMixRepoModule = (CachalotMixRepoModule) interfaceC887610YlA;
        } else {
            cachalotMixRepoModule = null;
        }
        if (cachalotMixRepoModule != null && (listLJJIIZ = cachalotMixRepoModule.LJJIIZ()) != null) {
            Iterator<Object> it = listLJJIIZ.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    if (it.next() == obj) {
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
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                C0ZHL c0zhlB0 = B0();
                if (c0zhlB0 != null && (c874120YAt2 = c0zhlB0.LIZLLL) != null) {
                    Iterator<T> it2 = c874120YAt2.LIZIZ().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            next2 = it2.next();
                            if (next2 instanceof SearchGeneralCommonFeatureModule) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (!(next2 instanceof SearchGeneralCommonFeatureModule)) {
                        next2 = null;
                    }
                    SearchGeneralCommonFeatureModule searchGeneralCommonFeatureModule = (SearchGeneralCommonFeatureModule) next2;
                    if (searchGeneralCommonFeatureModule != null) {
                        searchGeneralCommonFeatureModule.K0(iIntValue);
                    }
                }
            }
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (c874120YAt = c0zhlB02.LIZLLL) != null) {
            Iterator<T> it3 = c874120YAt.LIZIZ().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (next instanceof InterfaceC891850Ys0) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC891850Ys0) {
                obj2 = next;
            }
            InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) obj2;
            if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null && (treeEditApiLLZZ = interfaceC896970Z0qA0.LLZZ()) != null && (flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ = treeEditApiLLZZ.LIZ(feedStructModel)) != null) {
                flatFeedModelToListHelper$makeNodeEditTransaction$1LIZ.remove();
            }
        }
        this.h.LIZLLL(str);
        if (obj instanceof SearchMixFeed) {
            SearchCardUiInfo searchCardUiInfo = ((SearchMixFeed) obj).uiInfo;
            if (searchCardUiInfo != null) {
                Intrinsics.checkNotNull(searchCardUiInfo);
                if (searchCardUiInfo.isInBackGround() == 1) {
                    if (SearchAmbientOptimizeSettings.LJIIIIZZ) {
                        ScrollBackgroundManager scrollBackgroundManager = (ScrollBackgroundManager) ViewModelProviders.of(fragmentActivity).get(ScrollBackgroundManager.class);
                        scrollBackgroundManager.yS0(true);
                        InterfaceC1177480gdb interfaceC1177480gdb = scrollBackgroundManager.b;
                        if (interfaceC1177480gdb != null) {
                            interfaceC1177480gdb.co0();
                            return;
                        }
                        return;
                    }
                    ((InterfaceC900030ZCk) ViewModelProviders.of(fragmentActivity).get(ScrollBackgroundManager.class)).yS0(true);
                    return;
                }
                return;
            }
            return;
        }
        if (!(obj instanceof DynamicCardData)) {
            return;
        }
        DynamicCardData dynamicCardData = (DynamicCardData) obj;
        if (dynamicCardData.getUiInfo() == null) {
            return;
        }
        SearchCardUiInfo uiInfo = dynamicCardData.getUiInfo();
        Intrinsics.checkNotNull(uiInfo);
        if (uiInfo.isInBackGround() != 1) {
            return;
        }
        if (SearchAmbientOptimizeSettings.LJIIIIZZ) {
            ScrollBackgroundManager scrollBackgroundManager2 = (ScrollBackgroundManager) ViewModelProviders.of(fragmentActivity).get(ScrollBackgroundManager.class);
            scrollBackgroundManager2.yS0(true);
            InterfaceC1177480gdb interfaceC1177480gdb2 = scrollBackgroundManager2.b;
            if (interfaceC1177480gdb2 == null) {
                return;
            }
            interfaceC1177480gdb2.co0();
            return;
        }
        ((InterfaceC900030ZCk) ViewModelProviders.of(fragmentActivity).get(ScrollBackgroundManager.class)).yS0(true);
    }

    @Override // X.InterfaceC887980Yll
    public final void LLLLZIL(Aweme aweme, String str, String str2, String str3, Map map) {
        if ((!SearchIterationCodeSettings.LIZIZ("double_column_card_delete")) && Intrinsics.areEqual(str3, "jsb")) {
            return;
        }
        if (str2 != null && !Intrinsics.areEqual(str2, LiveAudienceAvatarConfig.DEFAULT)) {
            if (Intrinsics.areEqual(str2, "inner_rerank")) {
                J0(aweme, true);
            }
        } else {
            LLLFF(str, aweme, map);
        }
        if (((Boolean) RequestLayoutAfterDeleteItem.LIZ.getValue()).booleanValue()) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "DeleteItemModule_removeItem");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0YZZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewLJJIJL;
                    InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.a.e;
                    if (interfaceC891850Ys0 != null && (viewLJJIJL = interfaceC891850Ys0.LJJIJL()) != null) {
                        viewLJJIJL.requestLayout();
                    }
                }
            }, 100L);
        }
    }
}
