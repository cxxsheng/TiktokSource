package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.reflect.TypeToken;
import com.ss.android.common.applog.GlobalContext;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.api.ModelChecker;
import com.ss.android.ugc.aweme.discover.absettings.SearchLoadMoreRemainsAB;
import com.ss.android.ugc.aweme.discover.api.SearchApi;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.android.ugc.aweme.discover.model.SearchChallengeList;
import com.ss.android.ugc.aweme.discover.presenter.SearchMusicFragment;
import com.ss.android.ugc.aweme.discover.presenter.SearchUserFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.SearchLiveFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.TabModuleFragmentGenerator;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildContainerConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildSearchTabConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.CardConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.SearchCloudTabConfigSettings;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalDualAutoPlayExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalStyleOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.experiment.SearchLiveVerticalUIOpt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.IPageModuleRegistry;
import com.ss.android.ugc.aweme.search.components.absettings.MonitorSearchEventExperiment;
import com.ss.android.ugc.aweme.search.components.event.VerticalSearchMonitorEvent;
import com.ss.android.ugc.aweme.search.ecommerce.api.ISearchEcommercePageProvider;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.monitor.card.RenderType;
import com.ss.android.ugc.aweme.search.synthesis.SearchSynthesisFragment;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* renamed from: X.0ZFj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900800ZFj {
    public static final C900800ZFj LIZ;
    public static boolean LIZIZ;

    static {
        C900800ZFj c900800ZFj = new C900800ZFj();
        LIZ = c900800ZFj;
        c900800ZFj.LIZ();
    }

    public final synchronized void LIZ() {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZDA
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 2;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new C898190Z5i();
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZD9
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 3;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new SearchUserFragment();
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZDB
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 4;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new SearchMusicFragment();
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZDC
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 5;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new C0ZC7<SearchChallenge>() { // from class: X.0Z1z
                    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment, X.C0Z53
                    public final String cx() {
                        return "search_challenge";
                    }

                    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/discover/presenter/SearchChallengeFragment";
                    }

                    @Override // X.C0ZC7, com.ss.android.ugc.aweme.discover.ui.SearchFragment, com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "SearchChallengeFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
                    public final void nW() {
                    }

                    @Override // X.InterfaceC1176160gbT
                    public final String o2() {
                        return "tag";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
                    public final void initAdapter() {
                        this.T = new AbstractC882860YdV<SearchChallenge>(this.c, AV(), this) { // from class: X.0YdU
                            @Override // X.AbstractC882860YdV, com.ss.android.ugc.aweme.common.adapter.BaseAdapter
                            public final void setData(List<SearchChallenge> list) {
                                this.D.LJFF = Integer.MIN_VALUE;
                                super.setData(list);
                            }

                            @Override // X.AbstractC1331840keZ
                            public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) {
                                try {
                                    C0Z8G.LJIIJJI(i, "hashtag");
                                    C1347120l3D c1347120l3DT2 = C1347120l3D.t2(viewGroup, null);
                                    c1347120l3DT2.o = "search_result";
                                    return c1347120l3DT2;
                                } finally {
                                    C0Z8G.LJIIL(i, "hashtag");
                                }
                            }

                            @Override // X.AbstractC1331840keZ
                            public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
                                try {
                                    C0Z8G.LJIIIZ(viewHolder.getItemViewType(), i, "hashtag");
                                    ((C1347120l3D) viewHolder).LJJII(LLLZI((SearchChallenge) this.mItems.get(i), i));
                                    ((C1347120l3D) viewHolder).q = i;
                                    ((C1347120l3D) viewHolder).s2((SearchChallenge) this.mItems.get(i), getKeyword());
                                    this.D.LIZ(i, getBasicItemCount());
                                } finally {
                                    int itemViewType = viewHolder.getItemViewType();
                                    RenderType renderType = RenderType.NATIVE;
                                    boolean z = this.E;
                                    Map mapEmptyMap = Collections.emptyMap();
                                    C0Z8G.LJIIJ(new C0Z8H("hashtag", itemViewType, i, renderType, viewHolder, z ? 1 : 0, 0L, mapEmptyMap));
                                }
                            }

                            public final ItemMobParam LLLZI(SearchChallenge searchChallenge, int i) {
                                String str;
                                String str2;
                                ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                                int iLIZIZ = C1165780gKj.LIZIZ("hashtag");
                                if (iSearchCommonMobParamProviderLIZ == null) {
                                    str = "";
                                    str2 = "";
                                } else {
                                    str2 = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
                                    str = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
                                }
                                LogPbBean logPbBean = searchChallenge.logPbBean;
                                if (logPbBean == null) {
                                    logPbBean = new LogPbBean();
                                    logPbBean.setImprId("");
                                }
                                String imprId = logPbBean.getImprId();
                                String strLJFF = C1972707hK.LIZ.LJFF(imprId);
                                C0Y5X.LIZ.getClass();
                                String strLIZ = C0YEU.LIZ(2);
                                ISearchContext.LIZ.getClass();
                                String strLIZ2 = C0YET.LIZ(2);
                                ItemMobParam.LJLIL.getClass();
                                ItemMobParam itemMobParam = new ItemMobParam();
                                itemMobParam.LJII = "search_result";
                                itemMobParam.LIZ = false;
                                itemMobParam.LJIIZILJ(str2);
                                itemMobParam.LJIIJ(imprId);
                                itemMobParam.LJIILL(strLJFF);
                                itemMobParam.LJIILL = logPbBean;
                                itemMobParam.LJIIZILJ = i;
                                itemMobParam.LJIJ(str);
                                itemMobParam.LIZIZ = 2;
                                itemMobParam.LJJ(strLIZ);
                                itemMobParam.LJIJI(strLIZ2);
                                return itemMobParam;
                            }

                            {
                                int iLIZ = SearchLoadMoreRemainsAB.LIZ("hashtag");
                            }
                        };
                    }

                    {
                        BtmSDK.INSTANCE.registerPageClass(C897320Z1z.class, "a1128.b3509", true);
                        this.f = C1165780gKj.LJI;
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
                            if (num != null && num.intValue() == 5) {
                                return i;
                            }
                            i = i2;
                        }
                        return -1;
                    }

                    @Override // com.ss.android.ugc.aweme.discover.ui.SearchFragment
                    public final void initPresenter() {
                        this.L1 = new C0Z54<C895990Yyg>() { // from class: X.0Z29
                        };
                        C0Z54<?> c0z54VW = vW();
                        Intrinsics.checkNotNull(c0z54VW, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.presenter.SearchChallengePresenter");
                        c0z54VW.bindModel(new AbstractC897200Z1n<SearchChallenge, SearchChallengeList>() { // from class: X.0Yyg
                            @Override // X.AbstractC897200Z1n
                            public final int LJJJJJ() {
                                return 2;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final boolean isHasMore() {
                                T t2 = this.mData;
                                if (t2 != 0 && ((SearchChallengeList) t2).hasMore()) {
                                    return true;
                                }
                                return false;
                            }

                            @Override // X.AbstractC897200Z1n, X.C0G80
                            /* renamed from: LJJLL, reason: merged with bridge method [inline-methods] */
                            public final void handleData(SearchChallengeList searchChallengeList) {
                                try {
                                    super.handleData(searchChallengeList);
                                    LJJZ(searchChallengeList);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea228", "hd", "java/lang/Throwable", ProfileManager.VERSION);
                                    C0Z5W c0z5wLIZ = C888730Ymy.LIZ(hashCode(), C888370YmO.class);
                                    c0z5wLIZ.LJFF();
                                    c0z5wLIZ.LJ(this);
                                    c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0Yyh
                                        @Override // X.C0Z5Y
                                        public final void LIZIZ(Throwable th2) {
                                            this.LIZIZ.mData = null;
                                        }
                                    });
                                    c0z5wLIZ.LIZLLL(th);
                                }
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC1023460cdB
                            public final void loadMoreList(Object... objArr) throws JSONException {
                                int cursor;
                                if (isDataEmpty()) {
                                    cursor = 0;
                                } else {
                                    cursor = ((SearchChallengeList) this.mData).getCursor();
                                }
                                LJJZZI(cursor, 1, 20, ((Integer) objArr[2]).intValue(), LJJJJ(), LJJJIL());
                                C1184950gpe.LIZJ(2, LJJJJI(), LJJII(objArr), false, false);
                            }

                            @Override // X.AbstractC1023460cdB
                            public final void refreshList(Object... objArr) throws JSONException {
                                if (objArr.length >= 4) {
                                    LJJZZI(0, ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue(), ((Integer) objArr[3]).intValue(), "", LJJJIL());
                                } else {
                                    LJJZZI(0, ((Integer) objArr[1]).intValue(), 20, ((Integer) objArr[2]).intValue(), "", LJJJIL());
                                }
                                C1184950gpe.LIZJ(2, LJJJJI(), LJJII(objArr), true, false);
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            public final void LJJZ(SearchChallengeList searchChallengeList) {
                                List<SearchChallenge> challengeList = searchChallengeList.getChallengeList();
                                boolean zIsEmpty = CollectionUtils.isEmpty(challengeList);
                                this.mIsNewDataEmpty = zIsEmpty;
                                int size = 0;
                                boolean z = true;
                                if (!zIsEmpty) {
                                    for (SearchChallenge searchChallenge : challengeList) {
                                        if (searchChallenge.getChallenge() != null) {
                                            searchChallenge.getChallenge().setRequestId(LJJJ());
                                        }
                                        searchChallenge.setRequestId(searchChallengeList.getRequestId());
                                        searchChallenge.logPbBean = searchChallengeList.getLogPb();
                                    }
                                    int i = this.mListQueryType;
                                    if (i != 1) {
                                        if (i == 4) {
                                            LJIIZILJ(null, challengeList);
                                            SearchChallengeList searchChallengeList2 = (SearchChallengeList) this.mData;
                                            if (!searchChallengeList.hasMore() || !((SearchChallengeList) this.mData).hasMore()) {
                                                z = false;
                                            }
                                            searchChallengeList2.setHasMore(z);
                                            ((SearchChallengeList) this.mData).setCursor(searchChallengeList.getCursor());
                                        }
                                    } else {
                                        this.mData = searchChallengeList;
                                        searchChallengeList.setChallengeList(new ArrayList());
                                        LJJLIIIJ(null, challengeList);
                                    }
                                } else {
                                    if (this.mListQueryType == 1) {
                                        this.mData = searchChallengeList;
                                        LJIL(null);
                                    }
                                    T t2 = this.mData;
                                    if (t2 != 0) {
                                        ((SearchChallengeList) t2).setHasMore(false);
                                    }
                                }
                                C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(LJJJJI());
                                if (challengeList != null) {
                                    size = challengeList.size();
                                }
                                c1184960gpfLIZIZ.LIZJ(size);
                                c1184960gpfLIZIZ.LIZ();
                            }

                            public final void LJJZZI(final int i, final int i2, final int i3, final int i4, final String str, final String str2) {
                                AbstractCallableC897150Z1i abstractCallableC897150Z1i = new AbstractCallableC897150Z1i(i, i2, i3, str, i4, str2) { // from class: X.0Z5I
                                    public final int c;
                                    public final int d;
                                    public final int e;
                                    public final String f;
                                    public final int g;
                                    public final String h;

                                    @Override // X.AbstractCallableC897150Z1i
                                    public final Object LIZJ() throws ExecutionException, InterruptedException {
                                        String str3;
                                        String str4;
                                        String str5;
                                        String str6;
                                        String str7;
                                        if (TextUtils.isEmpty(LJJIJIL())) {
                                            String str8 = SearchApi.LIZ;
                                            try {
                                                SearchChallengeList searchChallengeList = SearchApi.LIZ().recommendChallengeList(this.c, this.e).get();
                                                Intrinsics.checkNotNullExpressionValue(searchChallengeList, "get(...)");
                                                return searchChallengeList;
                                            } catch (ExecutionException e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.api.SearchApi", "recommendChallengeList", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                                                throw ModelChecker.getCompatibleException(e);
                                            }
                                        }
                                        C0ZDW c0zdwLIZIZ = C888640Ymp.LIZIZ();
                                        String str9 = null;
                                        if (c0zdwLIZIZ != null) {
                                            str4 = c0zdwLIZIZ.f;
                                            str5 = c0zdwLIZIZ.d;
                                            str6 = c0zdwLIZIZ.e;
                                            if (this.c == 0) {
                                                str7 = c0zdwLIZIZ.g;
                                                if (TextUtils.equals("switch_tab", LJJJJIZL()) && !TextUtils.isEmpty(c0zdwLIZIZ.a)) {
                                                    str3 = c0zdwLIZIZ.a;
                                                    str9 = c0zdwLIZIZ.c;
                                                } else {
                                                    str3 = null;
                                                }
                                            } else {
                                                str3 = null;
                                                str7 = null;
                                            }
                                        } else {
                                            str3 = null;
                                            str4 = null;
                                            str5 = null;
                                            str6 = null;
                                            str7 = null;
                                        }
                                        C1183650gnY c1183650gnY = new C1183650gnY(LJJIJIL());
                                        int i5 = this.c;
                                        C1183900gnx c1183900gnx = c1183650gnY.LIZLLL;
                                        KProperty<?>[] kPropertyArr = C1183650gnY.LJIIIIZZ;
                                        c1183900gnx.setValue(c1183650gnY, kPropertyArr[0], Integer.valueOf(i5));
                                        c1183650gnY.LJIILL(this.e);
                                        c1183650gnY.LJFF.setValue(c1183650gnY, kPropertyArr[2], Integer.valueOf(this.d));
                                        c1183650gnY.LJ.setValue(c1183650gnY, kPropertyArr[1], Integer.valueOf(LJJIIZI()));
                                        c1183650gnY.LJJIIZI(this.f);
                                        c1183650gnY.LJJIJIIJI(LJJJJIZL());
                                        c1183650gnY.LJII.setValue(c1183650gnY, kPropertyArr[4], Integer.valueOf(this.g));
                                        c1183650gnY.LJIJ(this.h);
                                        c1183650gnY.LJJIIJ(str9);
                                        c1183650gnY.LJJIII(str7);
                                        if (!TextUtils.isEmpty(str6)) {
                                            c1183650gnY.LJIL(str6);
                                            c1183650gnY.LJJ(str5);
                                        }
                                        c1183650gnY.LJIJJLI(str4);
                                        c1183650gnY.LJJIJIIJIL(str3);
                                        c1183650gnY.LJI.setValue(c1183650gnY, kPropertyArr[3], "challenge");
                                        return LJJJJL(c1183650gnY);
                                    }

                                    {
                                        this.c = i;
                                        this.d = i2;
                                        this.e = i3;
                                        this.f = str;
                                        this.g = i4;
                                        this.h = str2;
                                    }
                                };
                                abstractCallableC897150Z1i.b = LJJJJI();
                                LJJJJZI(abstractCallableC897150Z1i);
                                C1008460cEz.LIZIZ().LIZ(this.mHandler, abstractCallableC897150Z1i, 0);
                            }
                        });
                        vW().b = this;
                        vW().LJJ(this);
                        vW().LJJLIIIJ(this);
                    }
                };
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZDD
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 6;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new SearchLiveFeedFragment();
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZFi
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 13;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                C901250ZHc c901250ZHcLIZ;
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                C0Z8C.LIZ("SearchFrameworkService_createEcommercePageFragment", "");
                ISearchEcommercePageProvider iSearchEcommercePageProvider = (ISearchEcommercePageProvider) ServiceManagerExt.getOrNull(ISearchEcommercePageProvider.class);
                if (iSearchEcommercePageProvider == null || (c901250ZHcLIZ = iSearchEcommercePageProvider.LIZ()) == null) {
                    return C900770ZFg.a;
                }
                return c901250ZHcLIZ;
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZFh
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 9;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return C900770ZFg.a;
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZFl
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 10;
            }

            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                return new SearchSynthesisFragment();
            }
        });
        LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZHP
            @Override // X.InterfaceC1170300gS1
            public final int getFeedType() {
                return 1023;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r10v16 */
            /* JADX WARN: Type inference failed for: r10v17, types: [B extends X.0ZHN, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r10v21 */
            /* JADX WARN: Type inference failed for: r11v10 */
            /* JADX WARN: Type inference failed for: r11v5 */
            /* JADX WARN: Type inference failed for: r11v6, types: [B extends X.0ZHN, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r4v14, types: [X.0ZHc, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment] */
            /* JADX WARN: Type inference failed for: r4v7, types: [X.0ZHc, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.container.ModuleFragment] */
            @Override // X.InterfaceC1170300gS1
            public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                C0ZHR c0zhr;
                Object objCreateFailure;
                Object objCreateFailure2;
                String enterFrom;
                String searchType;
                boolean z;
                ResponseType responseType;
                C0ZHR c0zhr2;
                INetworkModule iNetworkModule;
                InterfaceC901450ZHw interfaceC901450ZHw;
                ?? r11;
                ?? r10;
                C0ZHQ c0zhq;
                String tabType;
                TabSearchModuleFeedFragment tabSearchModuleFeedFragment;
                C0ZHZ c0zhzLIZ;
                VerticalSearchMonitorEvent verticalSearchMonitorEvent;
                C0ZHR c0zhr3;
                String tabType2;
                BuildSearchTabConfig buildSearchTabConfigLJIIIZ;
                String tabType3;
                InterfaceC901450ZHw c0zhs;
                C0YI7 c0yi7;
                InterfaceC884600YgJ interfaceC884600YgJ;
                String tabType4;
                String tabType5;
                String tabType6;
                JsonElement jsonElement;
                Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                String str = "build_unknown";
                String str2 = "";
                if (Intrinsics.areEqual(tabFeedModel.tabType, "hashtag")) {
                    Map<String, Class<?>> map = TabModuleFragmentGenerator.LIZ;
                    InterfaceC897940Z4j interfaceC897940Z4j = tabFeedModel.buildFragmentConfig;
                    if (!(interfaceC897940Z4j instanceof C0ZHR) || (c0zhr3 = (C0ZHR) interfaceC897940Z4j) == null) {
                        c0zhr3 = new C0ZHR();
                    }
                    SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(fragmentActivity);
                    String strLIZIZ = TabModuleFragmentGenerator.LIZIZ(c0zhr3, searchEnterParamLJIJJLI);
                    String strLIZLLL = TabModuleFragmentGenerator.LIZLLL(c0zhr3, searchEnterParamLJIJJLI);
                    String strLJII = c0zhr3.LJII();
                    if (strLJII == null) {
                        strLJII = "";
                    }
                    BuildSearchTabConfig buildSearchTabConfigLJIIIZ2 = c0zhr3.LJIIIZ();
                    if (buildSearchTabConfigLJIIIZ2 == null || (tabType2 = buildSearchTabConfigLJIIIZ2.getTabType()) == null) {
                        tabType2 = "";
                    }
                    BuildContainerConfig buildContainerConfigLIZJ = c0zhr3.LIZJ();
                    if ((buildContainerConfigLIZJ != null && (tabType3 = buildContainerConfigLIZJ.getSearchType()) != null) || ((buildSearchTabConfigLJIIIZ = c0zhr3.LJIIIZ()) != null && (tabType3 = buildSearchTabConfigLJIIIZ.getTabType()) != null)) {
                        str2 = tabType3;
                    }
                    try {
                        JsonObject jsonObjectLIZLLL = c0zhr3.LIZLLL();
                        Gson gsonLIZJ = TabModuleFragmentGenerator.LIZJ();
                        if (jsonObjectLIZLLL != null) {
                            jsonElement = jsonObjectLIZLLL.get("network_config");
                        } else {
                            jsonElement = null;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.ass2.tab11", "gbunetcon", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    C0ZJ1 c0zj1 = new C0ZJ1(strLJII, tabType2, str2, strLIZIZ, strLIZLLL);
                    c0zhr3.LJIIJ = strLIZIZ;
                    c0zhr3.LJIIJJI = strLIZLLL;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    try {
                        JsonObject jsonObjectLIZLLL2 = c0zhr3.LIZLLL();
                        if (jsonObjectLIZLLL2 != null) {
                            jsonObjectLIZLLL2.remove("status_view_config");
                            jsonObjectLIZLLL2.remove("network_config");
                            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObjectLIZLLL2.entrySet();
                            if (setEntrySet != null) {
                                Iterator it = setEntrySet.iterator();
                                while (it.hasNext()) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    Object key = entry.getKey();
                                    Map<String, Class<? extends C0ZHN>> map2 = C900830ZFm.LIZ;
                                    Object key2 = entry.getKey();
                                    Intrinsics.checkNotNullExpressionValue(key2, "<get-key>(...)");
                                    C0ZHN c0zhnLIZ = C900830ZFm.LIZ((String) key2);
                                    if (c0zhnLIZ instanceof C897970Z4m) {
                                        ((C897970Z4m) c0zhnLIZ).d = c0zhr3;
                                    }
                                    if (c0zhnLIZ instanceof C872660Y5d) {
                                        ((C872660Y5d) c0zhnLIZ).getClass();
                                        ((C872660Y5d) c0zhnLIZ).getClass();
                                    }
                                    linkedHashMap.put(key, c0zhnLIZ);
                                }
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.ass2.tab11", "geregmod9", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    Object objRemove = linkedHashMap.remove("status_view");
                    if (!(objRemove instanceof InterfaceC901450ZHw) || (c0zhs = (InterfaceC901450ZHw) objRemove) == null) {
                        c0zhs = new C0ZHS();
                    }
                    Object objRemove2 = linkedHashMap.remove("enable_auto_play");
                    if (objRemove2 instanceof C0YI7) {
                        c0yi7 = (C0YI7) objRemove2;
                    } else {
                        c0yi7 = null;
                    }
                    Object objRemove3 = linkedHashMap.remove("jump");
                    if (objRemove3 instanceof InterfaceC884600YgJ) {
                        interfaceC884600YgJ = (InterfaceC884600YgJ) objRemove3;
                    } else {
                        interfaceC884600YgJ = null;
                    }
                    BuildSearchTabConfig buildSearchTabConfigLJIIIZ3 = c0zhr3.LJIIIZ();
                    if (buildSearchTabConfigLJIIIZ3 != null) {
                        tabType4 = buildSearchTabConfigLJIIIZ3.getTabType();
                    } else {
                        tabType4 = null;
                    }
                    if (Intrinsics.areEqual(tabType4, "hashtag")) {
                        linkedHashMap.put("mob_show", new C0ZI2());
                    }
                    BuildSearchTabConfig buildSearchTabConfigLJIIIZ4 = c0zhr3.LJIIIZ();
                    if (buildSearchTabConfigLJIIIZ4 != null) {
                        tabType5 = buildSearchTabConfigLJIIIZ4.getTabType();
                    } else {
                        tabType5 = null;
                    }
                    linkedHashMap.put("feel_good", new C1195500h6f(tabType5, null));
                    int i = C901250ZHc.f2658J;
                    CachalotViewModule cachalotViewModule = new CachalotViewModule(c0zhr3, interfaceC884600YgJ, c0yi7) { // from class: X.0ZEX
                        public final C0ZHR j;

                        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule
                        public final String LJIL() {
                            BuildSearchTabConfig buildSearchTabConfigLJIIIZ5;
                            String tabType7;
                            C0ZHR c0zhr4 = this.j;
                            if (c0zhr4 == null || (buildSearchTabConfigLJIIIZ5 = c0zhr4.LJIIIZ()) == null || (tabType7 = buildSearchTabConfigLJIIIZ5.getTabType()) == null) {
                                return "CachalotViewModule";
                            }
                            return tabType7;
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.feedview.CachalotViewModule
                        public final void LJJII(C0ZF3 c0zf3) {
                            super.LJJII(c0zf3);
                        }

                        {
                            super(interfaceC884600YgJ, c0yi7);
                            this.j = c0zhr3;
                        }
                    };
                    String strLIZ = TabModuleFragmentGenerator.LIZ(c0zhr3, searchEnterParamLJIJJLI);
                    BuildSearchTabConfig buildSearchTabConfigLJIIIZ5 = c0zhr3.LJIIIZ();
                    if (buildSearchTabConfigLJIIIZ5 != null && (tabType6 = buildSearchTabConfigLJIIIZ5.getTabType()) != null) {
                        str = tabType6;
                    }
                    C901350ZHm c901350ZHm = new C901350ZHm(c0zj1, c0zhs, cachalotViewModule, strLIZ, str, (List<? extends C0ZHN>) CollectionsKt___CollectionsKt.toList(linkedHashMap.values()));
                    ?? c901250ZHc = new C901250ZHc();
                    ModuleFragment.D.getClass();
                    C901340ZHl.LIZ(c901250ZHc, c901350ZHm);
                    tabSearchModuleFeedFragment = c901250ZHc;
                } else {
                    if (Intrinsics.areEqual(tabFeedModel.tabType, "ecom_shop")) {
                        Map<String, Class<?>> map3 = TabModuleFragmentGenerator.LIZ;
                        InterfaceC897940Z4j interfaceC897940Z4j2 = tabFeedModel.buildFragmentConfig;
                        if (!(interfaceC897940Z4j2 instanceof C0ZHR) || (c0zhr2 = (C0ZHR) interfaceC897940Z4j2) == null) {
                            c0zhr2 = new C0ZHR();
                        }
                        SearchEnterParam searchEnterParamLJIJJLI2 = C1168140gOX.LJIJJLI(fragmentActivity);
                        String strLIZIZ2 = TabModuleFragmentGenerator.LIZIZ(c0zhr2, searchEnterParamLJIJJLI2);
                        String strLIZLLL2 = TabModuleFragmentGenerator.LIZLLL(c0zhr2, searchEnterParamLJIJJLI2);
                        c0zhr2.LJIIJ = strLIZIZ2;
                        c0zhr2.LJIIJJI = strLIZLLL2;
                        ArrayList arrayList = new ArrayList();
                        List<PageConfig.RegisterModuleConfig> listLJIIIIZZ = c0zhr2.LJIIIIZZ();
                        if (listLJIIIIZZ != null) {
                            Iterator it2 = listLJIIIIZZ.iterator();
                            while (it2.hasNext()) {
                                String moduleType = ((PageConfig.RegisterModuleConfig) it2.next()).getModuleType();
                                if (moduleType == null) {
                                    moduleType = "";
                                }
                                C0ZHN c0zhnLIZ2 = C900830ZFm.LIZ(moduleType);
                                if (c0zhnLIZ2 != null) {
                                    arrayList.add(c0zhnLIZ2);
                                }
                            }
                        }
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            if (next instanceof INetworkModule) {
                                if (next instanceof INetworkModule) {
                                    iNetworkModule = (INetworkModule) next;
                                } else {
                                    iNetworkModule = null;
                                }
                                Iterator it4 = arrayList.iterator();
                                while (it4.hasNext()) {
                                    Object c0zhs2 = (C0ZHN) it4.next();
                                    if (c0zhs2 instanceof InterfaceC901450ZHw) {
                                        if (c0zhs2 == null) {
                                            c0zhs2 = new C0ZHS();
                                        }
                                        if (c0zhs2 instanceof InterfaceC901450ZHw) {
                                            interfaceC901450ZHw = (InterfaceC901450ZHw) c0zhs2;
                                        } else {
                                            interfaceC901450ZHw = null;
                                        }
                                        Iterator it5 = arrayList.iterator();
                                        while (it5.hasNext()) {
                                            Object next2 = it5.next();
                                            if (next2 instanceof C0YI7) {
                                                if (next2 instanceof C0YI7) {
                                                    r11 = (B) next2;
                                                } else {
                                                    r11 = 0;
                                                }
                                                Iterator it6 = arrayList.iterator();
                                                while (it6.hasNext()) {
                                                    Object next3 = it6.next();
                                                    if (next3 instanceof InterfaceC884600YgJ) {
                                                        if (next3 instanceof InterfaceC884600YgJ) {
                                                            r10 = (B) next3;
                                                        } else {
                                                            r10 = 0;
                                                        }
                                                        Iterator it7 = arrayList.iterator();
                                                        while (it7.hasNext()) {
                                                            Object next4 = it7.next();
                                                            if (next4 instanceof C0ZHQ) {
                                                                if (next4 instanceof C0ZHQ) {
                                                                    c0zhq = (C0ZHQ) next4;
                                                                } else {
                                                                    c0zhq = null;
                                                                }
                                                                if (c0zhq != null) {
                                                                    C0ZHV c0zhv = c0zhq.f;
                                                                    KProperty<Object> property = C0ZHQ.g[1];
                                                                    c0zhv.getClass();
                                                                    Intrinsics.checkNotNullParameter(property, "property");
                                                                    c0zhv.LIZ = r11;
                                                                    C0ZHT c0zht = c0zhv.LIZIZ;
                                                                    if (r11 == 0) {
                                                                        c0zht.getClass();
                                                                    } else {
                                                                        c0zht.d.add(r11);
                                                                    }
                                                                    C0ZHV c0zhv2 = c0zhq.e;
                                                                    KProperty<Object> property2 = C0ZHQ.g[0];
                                                                    c0zhv2.getClass();
                                                                    Intrinsics.checkNotNullParameter(property2, "property");
                                                                    c0zhv2.LIZ = r10;
                                                                    C0ZHT c0zht2 = c0zhv2.LIZIZ;
                                                                    if (r10 == 0) {
                                                                        c0zht2.getClass();
                                                                    } else {
                                                                        c0zht2.d.add(r10);
                                                                    }
                                                                }
                                                                Lazy lazy = SearchTools.LIZ;
                                                                if (SearchTools.LJIJ()) {
                                                                    Context context = GlobalContext.getContext();
                                                                    StringBuilder sb = StringBuilderCache.get();
                                                                    sb.append("使用业务生产方式搭建");
                                                                    sb.append(tabFeedModel.tabType);
                                                                    sb.append("垂搜");
                                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, StringBuilderCache.release(sb), 0));
                                                                }
                                                                int i2 = C901250ZHc.f2658J;
                                                                Intrinsics.checkNotNull(iNetworkModule);
                                                                String strLIZ2 = TabModuleFragmentGenerator.LIZ(c0zhr2, searchEnterParamLJIJJLI2);
                                                                BuildSearchTabConfig buildSearchTabConfigLJIIIZ6 = c0zhr2.LJIIIZ();
                                                                if (buildSearchTabConfigLJIIIZ6 != null && (tabType = buildSearchTabConfigLJIIIZ6.getTabType()) != null) {
                                                                    str = tabType;
                                                                }
                                                                C901350ZHm c901350ZHm2 = new C901350ZHm(iNetworkModule, interfaceC901450ZHw, c0zhq, strLIZ2, str, 32);
                                                                ?? c901250ZHc2 = new C901250ZHc();
                                                                ModuleFragment.D.getClass();
                                                                C901340ZHl.LIZ(c901250ZHc2, c901350ZHm2);
                                                                tabSearchModuleFeedFragment = c901250ZHc2;
                                                            }
                                                        }
                                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                                    }
                                                }
                                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                }
                                throw new NoSuchElementException("Collection contains no element matching the predicate.");
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    Map<String, Class<?>> map4 = TabModuleFragmentGenerator.LIZ;
                    InterfaceC897940Z4j interfaceC897940Z4j3 = tabFeedModel.buildFragmentConfig;
                    if (!(interfaceC897940Z4j3 instanceof C0ZHR) || (c0zhr = (C0ZHR) interfaceC897940Z4j3) == null) {
                        c0zhr = new C0ZHR();
                    }
                    TabSearchModuleFeedFragment tabSearchModuleFeedFragment2 = new TabSearchModuleFeedFragment();
                    String strLJI = c0zhr.LJI();
                    if (strLJI == null) {
                        strLJI = "";
                    }
                    C0Z2H c0z2h = new C0Z2H(strLJI);
                    try {
                        objCreateFailure = TabModuleFragmentGenerator.LIZJ().toJson(c0zhr, new TypeToken<C0ZHR>() { // from class: X.0ZHX
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.ass2.tab11", "getabseamod2fr", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    Result.m1872isFailureimpl(objCreateFailure);
                    try {
                        objCreateFailure2 = TabModuleFragmentGenerator.LIZJ().toJson(tabFeedModel, new TypeToken<TabFeedModel>() { // from class: X.0ZHY
                        }.getType());
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.d.ui.fee1.ass2.tab11", "getabseamod2fr", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    Result.m1872isFailureimpl(objCreateFailure2);
                    String strLJIIJ = c0zhr.LJIIJ();
                    if (strLJIIJ == null) {
                        strLJIIJ = "";
                    }
                    c0z2h.LIZJ = strLJIIJ;
                    C1168140gOX.LJIJJLI(fragmentActivity);
                    BuildContainerConfig buildContainerConfigLIZJ2 = c0zhr.LIZJ();
                    if (buildContainerConfigLIZJ2 == null || (enterFrom = buildContainerConfigLIZJ2.getEnterFrom()) == null) {
                        enterFrom = "";
                    }
                    c0z2h.LJFF = enterFrom;
                    BuildContainerConfig buildContainerConfigLIZJ3 = c0zhr.LIZJ();
                    if (buildContainerConfigLIZJ3 == null || (searchType = buildContainerConfigLIZJ3.getSearchType()) == null) {
                        searchType = "";
                    }
                    c0z2h.LJI = searchType;
                    int iLJIIJJI = c0zhr.LJIIJJI();
                    if (iLJIIJJI == null) {
                        iLJIIJJI = -1;
                    }
                    c0z2h.LJII = iLJIIJJI;
                    c0z2h.LIZLLL = tabFeedModel.tabType;
                    c0z2h.LJ = tabFeedModel;
                    c0z2h.LJIIIIZZ = c0zhr.LIZIZ();
                    c0z2h.LIZ("SearchOptimizeModule", "");
                    Map<String, Object> map5 = C894520YwJ.LIZ;
                    if (C894520YwJ.LJ(tabFeedModel.tabType)) {
                        c0z2h.LIZ("DynamicDocumentConfig", "");
                    }
                    c0z2h.LIZ("ByteSyncConnectModule", "");
                    c0z2h.LIZ("MultiColumnMobModule", "");
                    if (!Intrinsics.areEqual(tabFeedModel.tabType, "poi") && !Intrinsics.areEqual(tabFeedModel.tabType, "life_service_live") && !Intrinsics.areEqual(tabFeedModel.tabType, "life_service_video")) {
                        z = false;
                    } else {
                        z = true;
                    }
                    List<PageConfig.RegisterModuleConfig> listLJIIIIZZ2 = c0zhr.LJIIIIZZ();
                    if (listLJIIIIZZ2 != null) {
                        for (PageConfig.RegisterModuleConfig registerModuleConfig : listLJIIIIZZ2) {
                            String moduleType2 = registerModuleConfig.getModuleType();
                            if (moduleType2 != null) {
                                Iterator it8 = ((ArrayList) c0z2h.LIZIZ).iterator();
                                while (it8.hasNext()) {
                                    if (Intrinsics.areEqual(((PageConfig.RegisterModuleConfig) it8.next()).getModuleType(), moduleType2)) {
                                        it8.remove();
                                    }
                                }
                            }
                            if (registerModuleConfig.getModuleConfig() != null) {
                                if ((registerModuleConfig.getModuleConfig() instanceof LinkedTreeMap) && registerModuleConfig.getModuleType() != null) {
                                    Class cls = (Class) ((LinkedHashMap) TabModuleFragmentGenerator.LIZ).get(registerModuleConfig.getModuleType());
                                    if (cls != null) {
                                        registerModuleConfig.setModuleConfig(GsonProtectorUtils.fromJson(TabModuleFragmentGenerator.LIZJ(), GsonProtectorUtils.toJsonTree(TabModuleFragmentGenerator.LIZJ(), registerModuleConfig.getModuleConfig()), cls));
                                    }
                                    if (registerModuleConfig.getModuleConfig() instanceof NetworkConfig) {
                                        Object moduleConfig = registerModuleConfig.getModuleConfig();
                                        Intrinsics.checkNotNull(moduleConfig, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkConfig");
                                        NetworkConfig networkConfig = (NetworkConfig) moduleConfig;
                                        String str3 = tabFeedModel.tabType;
                                        if (Intrinsics.areEqual(str3, "poi")) {
                                            if (ABManager.getInstance().getIntValue(true, "search_poi_chunk_stream", 31744, 1) == 1) {
                                                responseType = ResponseType.CHUNK_STREAM;
                                            } else {
                                                responseType = ResponseType.COMMON;
                                            }
                                        } else if (Intrinsics.areEqual(str3, "experience") && C015J.LIZ()) {
                                            responseType = ResponseType.CHUNK_STREAM;
                                        } else {
                                            responseType = ResponseType.COMMON;
                                        }
                                        networkConfig.setResponseType(responseType);
                                    }
                                    if (registerModuleConfig.getModuleConfig() instanceof C0ZH3) {
                                        Object moduleConfig2 = registerModuleConfig.getModuleConfig();
                                        Intrinsics.checkNotNull(moduleConfig2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.perform.PerformanceEventConfig");
                                        ((C0ZH3) moduleConfig2).LIZ = C1183200gmp.LIZ;
                                    }
                                }
                                if (z && Intrinsics.areEqual(registerModuleConfig.getModuleType(), "network")) {
                                    Object moduleConfig3 = registerModuleConfig.getModuleConfig();
                                    Intrinsics.checkNotNull(moduleConfig3);
                                    ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig("network", "refactor", null));
                                    Map<String, Map<String, IModule.IFactory>> map6 = C0ZHH.LIZ;
                                    String str4 = c0z2h.LIZ;
                                    Map<String, C0ZHG> map7 = C0ZHH.LIZJ;
                                    C0ZHG c0zhg = (C0ZHG) ((LinkedHashMap) map7).get(str4);
                                    if (c0zhg == null) {
                                        c0zhg = new C0ZHG();
                                        map7.put(str4, c0zhg);
                                    }
                                    c0zhg.LIZ("network", moduleConfig3);
                                } else {
                                    String moduleType3 = registerModuleConfig.getModuleType();
                                    if (moduleType3 == null) {
                                        moduleType3 = "";
                                    }
                                    String moduleId = registerModuleConfig.getModuleId();
                                    if (moduleId == null) {
                                        moduleId = "";
                                    }
                                    Object moduleConfig4 = registerModuleConfig.getModuleConfig();
                                    Intrinsics.checkNotNull(moduleConfig4);
                                    ((ArrayList) c0z2h.LIZIZ).add(new PageConfig.RegisterModuleConfig(moduleType3, moduleId, null));
                                    Map<String, Map<String, IModule.IFactory>> map8 = C0ZHH.LIZ;
                                    String str5 = c0z2h.LIZ;
                                    Map<String, C0ZHG> map9 = C0ZHH.LIZJ;
                                    C0ZHG c0zhg2 = (C0ZHG) ((LinkedHashMap) map9).get(str5);
                                    if (c0zhg2 == null) {
                                        c0zhg2 = new C0ZHG();
                                        map9.put(str5, c0zhg2);
                                    }
                                    c0zhg2.LIZ(moduleType3, moduleConfig4);
                                }
                            } else if (!z || !Intrinsics.areEqual(registerModuleConfig.getModuleType(), "RequestParamsModule")) {
                                String moduleType4 = registerModuleConfig.getModuleType();
                                if (moduleType4 == null) {
                                    moduleType4 = "";
                                }
                                String moduleId2 = registerModuleConfig.getModuleId();
                                if (moduleId2 == null) {
                                    moduleId2 = "";
                                }
                                c0z2h.LIZ(moduleType4, moduleId2);
                            }
                        }
                    }
                    if (Intrinsics.areEqual(tabFeedModel.tabType, "live")) {
                        if (SearchLiveVerticalUIOpt.LIZ()) {
                            CardConfig cardConfig = c0z2h.LJIIIIZZ;
                            if (cardConfig != null) {
                                cardConfig.setEnableAmbient(true);
                                cardConfig.setUiQualityUpgrade(true);
                                cardConfig.setUseWrapContentLayout(true);
                            }
                            c0z2h.LIZ("ambient", "");
                        }
                        if (SearchLiveVerticalStyleOpt.LIZ() && SearchLiveVerticalDualAutoPlayExp.LIZ()) {
                            c0z2h.LIZ("LiveTabMultiColumnAutoPlayModule", "live");
                        }
                    }
                    tabSearchModuleFeedFragment2.uV(c0z2h);
                    Lazy lazy2 = SearchTools.LIZ;
                    tabSearchModuleFeedFragment = tabSearchModuleFeedFragment2;
                    if (SearchTools.LJIJ()) {
                        Context context2 = GlobalContext.getContext();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("使用业务生产方式搭建");
                        sb2.append(tabFeedModel.tabType);
                        sb2.append("垂搜");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, StringBuilderCache.release(sb2), 0));
                        tabSearchModuleFeedFragment = tabSearchModuleFeedFragment2;
                    }
                }
                if (MonitorSearchEventExperiment.LIZIZ && (c0zhzLIZ = C0ZHU.LIZ(fragmentActivity)) != null && (verticalSearchMonitorEvent = c0zhzLIZ.a) != null) {
                    verticalSearchMonitorEvent.LJJJJI("generate_fragment");
                    String tabType7 = tabFeedModel.tabType;
                    Intrinsics.checkNotNullExpressionValue(tabType7, "tabType");
                    verticalSearchMonitorEvent.LJJJJJ(tabType7);
                    verticalSearchMonitorEvent.LJJI("is_generate_success", ProfileManager.VERSION);
                    verticalSearchMonitorEvent.post();
                }
                return tabSearchModuleFeedFragment;
            }
        });
        for (final C0ZHR c0zhr : SearchCloudTabConfigSettings.LIZIZ()) {
            if (c0zhr.LIZ()) {
                Integer numLJFF = c0zhr.LJFF();
                if (numLJFF != null) {
                    numLJFF.intValue();
                    if (C900840ZFn.LIZ(numLJFF.intValue()) == null) {
                    }
                }
                LIZIZ(new InterfaceC1170300gS1() { // from class: X.0ZFk
                    @Override // X.InterfaceC1170300gS1
                    public final int getFeedType() {
                        Integer numLJFF2 = c0zhr.LJFF();
                        if (numLJFF2 != null) {
                            return numLJFF2.intValue();
                        }
                        return -1;
                    }

                    @Override // X.InterfaceC1170300gS1
                    public final ITabFeed LIZ(TabFeedModel tabFeedModel, FragmentActivity fragmentActivity) {
                        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
                        return new TabSearchModuleFeedFragment();
                    }
                });
            }
        }
        ServiceManager.get();
        Set setCom_ss_android_ugc_aweme_search_IPageModuleRegistry = MonsterSingleTon.com_ss_android_ugc_aweme_search_IPageModuleRegistry(false);
        if (setCom_ss_android_ugc_aweme_search_IPageModuleRegistry != null) {
            Iterator it = setCom_ss_android_ugc_aweme_search_IPageModuleRegistry.iterator();
            while (it.hasNext()) {
                ((IPageModuleRegistry) it.next()).LIZ();
            }
        }
    }

    public static void LIZIZ(InterfaceC1170300gS1 interfaceC1170300gS1) {
        C900840ZFn.LIZ.LIZIZ(interfaceC1170300gS1);
    }
}
