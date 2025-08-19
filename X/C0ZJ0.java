package X;

import Y.AObjectS77S0200000_21;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.ss.android.ugc.aweme.discover.commodity.absettings.ECSearchTabFilterExperimrnt;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.SelectStatusViewModel;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.tab.ISearchCommodityTabViewModel;
import com.ss.android.ugc.aweme.discover.ui.SearchBaseFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildSearchTabConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.ExtensionKt;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.legou.biz.api.goldbooster.ILegouGoldBoosterBizService;
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.api.business.commodity.ICommodityBusinessService;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchFragmentAddressService;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.ecommerce.api.IECSearchAddressService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.model.commodity.CommodityResultParam;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import com.ss.android.ugc.aweme.settings.SearchCommodityTabRequestRollBackSettings;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0ZJ0, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZJ0 extends SearchTabNetworkModule<C1181670gkM, C898510Z6o> {
    public boolean u;
    public final C901750ZJa v = new C901750ZJa();
    public ISearchCommodityTabViewModel w;
    public C0ZJB x;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.NiceNetworkModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final void cancelRequest() {
        C901750ZJa c901750ZJa = this.v;
        if (c901750ZJa != null) {
            c901750ZJa.LIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.base.proto.INetworkModule
    public final C1183850gns<?> rK() {
        return new C1181670gkM();
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule
    public final String LJJ() {
        if (LJJIIZ()) {
            return "ecommerce_subtab_switch";
        }
        return "switch_tab";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule
    public final String LJJI() {
        String strLJJIIJZLJL = LJJIIJZLJL();
        if (strLJJIIJZLJL == null) {
            return "shop";
        }
        return strLJJIIJZLJL;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule
    public final boolean LJJIFFI() {
        if (!SearchCommodityTabRequestRollBackSettings.INSTANCE.getChangeConfig()) {
            return false;
        }
        return true;
    }

    public final boolean LJJIIZ() {
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null) {
            return ecommerceServiceLIZIZ.LJJIIZ(LJIILLIIL().LIZ);
        }
        return false;
    }

    public final String LJJIIJZLJL() {
        String tabType;
        BuildSearchTabConfig buildSearchTabConfigLJIIIZ;
        BuildSearchTabConfig buildSearchTabConfigLJIIIZ2;
        C0ZHR c0zhrLIZ = C901440ZHv.LIZ(LJIILLIIL());
        if (c0zhrLIZ != null && (buildSearchTabConfigLJIIIZ2 = c0zhrLIZ.LJIIIZ()) != null) {
            tabType = buildSearchTabConfigLJIIIZ2.getTabType();
        } else {
            tabType = null;
        }
        if (!TextUtils.isEmpty(tabType)) {
            C0ZHR c0zhrLIZ2 = C901440ZHv.LIZ(LJIILLIIL());
            if (c0zhrLIZ2 == null || (buildSearchTabConfigLJIIIZ = c0zhrLIZ2.LJIIIZ()) == null) {
                return null;
            }
            return buildSearchTabConfigLJIIIZ.getTabType();
        }
        return "shop";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule
    public final void LJJII(String keyword) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        LJIILLIIL().LIZLLL.Rx(new C1181670gkM(keyword));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.NiceNetworkModule
    public final void LJIJI(C0ZJ6<C898510Z6o> response) {
        Intrinsics.checkNotNullParameter(response, "response");
        super.LJIJI(response);
        Iterator it = ((ArrayList) ExtensionKt.LIZIZ(response.LIZIZ)).iterator();
        while (it.hasNext()) {
            SearchAggregateCommodity searchAggregateCommodity = (SearchAggregateCommodity) it.next();
            LogPbBean logPb = response.LIZIZ.getLogPb();
            Commodity commodity = searchAggregateCommodity.getCommodity();
            if (commodity != null) {
                commodity.setLogPb(logPb);
            }
            searchAggregateCommodity.setLogPbBean(logPb);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule, X.C901390ZHq, X.C0ZHN
    public final void LJIIJJI(C901330ZHk moduleContext) {
        ISearchCommodityTabViewModel iSearchCommodityTabViewModelLJJLL;
        NextLiveData nextLiveDataYM;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LJIIJJI(moduleContext);
        this.e.LIZ(moduleContext.LIZIZ, new AObjectS77S0200000_21(this, moduleContext, 32));
        FragmentActivity fragmentActivity = moduleContext.LIZJ;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        C1178130gee c1178130geeLJJJJLL = null;
        if (ecommerceServiceLIZIZ != null) {
            iSearchCommodityTabViewModelLJJLL = ecommerceServiceLIZIZ.LJJLL(fragmentActivity);
        } else {
            iSearchCommodityTabViewModelLJJLL = null;
        }
        this.w = iSearchCommodityTabViewModelLJJLL;
        if (iSearchCommodityTabViewModelLJJLL != null && (nextLiveDataYM = iSearchCommodityTabViewModelLJJLL.YM()) != null) {
            nextLiveDataYM.observe(moduleContext.LIZIZ, new AObjectS77S0200000_21(fragmentActivity, moduleContext, 33));
        }
        EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ2 != null) {
            c1178130geeLJJJJLL = ecommerceServiceLIZIZ2.LJJJJLL();
        }
        this.x = c1178130geeLJJJJLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006a  */
    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIII(X.C0ZDV r4) {
        /*
            r3 = this;
            java.lang.String r0 = "searchEventParam"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0ZHk r0 = r3.LJIILLIIL()
            X.0ZHR r0 = X.C901440ZHv.LIZ(r0)
            r2 = 0
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildContainerConfig r0 = r0.LIZJ()
            if (r0 == 0) goto L6c
            java.lang.String r0 = r0.getSearchType()
        L1a:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4e
            X.0ZHk r0 = r3.LJIILLIIL()
            X.0ZHR r0 = X.C901440ZHv.LIZ(r0)
            if (r0 == 0) goto L6a
            com.ss.android.ugc.aweme.discover.ui.feedcontainer.assembly.config.BuildContainerConfig r0 = r0.LIZJ()
            if (r0 == 0) goto L6a
            java.lang.String r0 = r0.getSearchType()
        L34:
            r4.LIZ = r0
            java.lang.String r0 = "ecommerce_shop"
            r4.LJJJJIZL = r0
            X.0Z14 r0 = r3.o
            if (r0 == 0) goto L44
            com.ss.android.ugc.aweme.search.model.SearchResultParam r0 = r0.a
            if (r0 == 0) goto L44
            java.lang.String r2 = r0.targetTab
        L44:
            r4.LJJLIIIJLLLLLLLZ = r2
            java.lang.String r0 = r3.f9512t
            r4.LJIILL = r0
            super.LJJIII(r4)
            return
        L4e:
            X.0YMq r0 = com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService r1 = X.C877210YMq.LIZIZ()
            if (r1 == 0) goto L6a
            X.0ZHk r0 = r3.LJIILLIIL()
            android.content.Context r0 = r0.LIZ
            com.ss.android.ugc.aweme.search.model.SearchEnterParam r0 = r1.LJJJZ(r0)
            if (r0 == 0) goto L6a
            java.lang.String r0 = r0.getEnterSearchFrom()
            goto L34
        L6a:
            r0 = r2
            goto L34
        L6c:
            r0 = r2
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ZJ0.LJJIII(X.0ZDV):void");
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.SearchTabNetworkModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.net.NiceNetworkModule, X.InterfaceC901430ZHu
    public final void Rv(C901420ZHt requestAction, C1183850gns<?> request) throws Throwable {
        SearchEnterParam searchEnterParamLJJJZ;
        String enterFromSecond;
        SearchBaseFragment searchBaseFragment;
        String str;
        String str2;
        String enterSearchFrom;
        String strLJ;
        String enterFromSecond2;
        String ecomSceneId;
        String str3;
        C1178160geh c1178160geh;
        String str4;
        SearchResultParam searchResultParam;
        C0ZHR c0zhrLIZ;
        SearchResultParam searchResultParam2;
        String originSearchId;
        String sortParams;
        SearchResultParam searchResultParam3;
        SearchEnterParam searchEnterParamLJJJZ2;
        String enterSearchFrom2;
        C0ZJB c0zjb;
        SearchBaseFragment searchBaseFragment2;
        Intrinsics.checkNotNullParameter(requestAction, "requestAction");
        Intrinsics.checkNotNullParameter(request, "request");
        if (!(request instanceof C1181670gkM)) {
            return;
        }
        String str5 = "";
        if (LJJIIZ()) {
            boolean z = LJIILLIIL().LIZIZ instanceof C901250ZHc;
            if (requestAction.LIZ == INetworkModule.RequestType.REFRESH) {
                Fragment fragment = LJIILLIIL().LIZIZ;
                if (fragment instanceof C901250ZHc) {
                    searchBaseFragment2 = (SearchBaseFragment) fragment;
                } else {
                    searchBaseFragment2 = null;
                }
                if (!SearchCommodityTabRequestRollBackSettings.INSTANCE.getChangeConfig() ? !(searchBaseFragment2 == null || C1176270gbe.LJIIL != searchBaseFragment2.l) : !(Intrinsics.areEqual(LJIL(requestAction), "switch_tab") || Intrinsics.areEqual(LJIL(requestAction), "ecommerce_subtab_switch"))) {
                    JSONObject jSONObject = new JSONObject();
                    String strLJIIJ = request.LJIIJ();
                    if (strLJIIJ == null) {
                        strLJIIJ = "";
                    }
                    jSONObject.put("search_channel", strLJIIJ);
                    jSONObject.put("search_source", LJIL(requestAction));
                    jSONObject.put("tab_type", LJJIIJZLJL());
                    jSONObject.put("keyword", request.LJI());
                    C901750ZJa c901750ZJa = this.v;
                    if (c901750ZJa != null) {
                        c901750ZJa.LIZ();
                    }
                    this.v.LIZIZ(jSONObject, LJIILLIIL().LIZJ);
                }
            }
        }
        C1187770guC.LIZIZ(LJIILLIIL().LIZIZ).d = 1;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(LJIILLIIL().LIZ);
        } else {
            searchEnterParamLJJJZ = null;
        }
        C1181670gkM c1181670gkM = (C1181670gkM) request;
        String strLJI = c1181670gkM.LJI();
        if (searchEnterParamLJJJZ != null) {
            enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        Fragment fragment2 = LJIILLIIL().LIZIZ;
        if (fragment2 instanceof C901250ZHc) {
            searchBaseFragment = (SearchBaseFragment) fragment2;
        } else {
            searchBaseFragment = null;
        }
        INetworkModule.RequestType requestType = requestAction.LIZ;
        INetworkModule.RequestType requestType2 = INetworkModule.RequestType.REFRESH;
        if (requestType == requestType2 && searchBaseFragment != null && C1176270gbe.LJIIL == searchBaseFragment.l) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("search_source", LJIL(requestAction));
            jSONObject2.put("enter_from", LJIJJLI());
            if (enterFromSecond == null) {
                enterFromSecond = "";
            }
            jSONObject2.put("enter_from_second", enterFromSecond);
            if (strLJI != null) {
                str5 = strLJI;
            }
            jSONObject2.put("keyword", str5);
            FragmentActivity fragmentActivity = LJIILLIIL().LIZJ;
            if (fragmentActivity != null && (c0zjb = this.x) != null) {
                c0zjb.LIZ(jSONObject2, fragmentActivity);
            }
            ISearchBusinessService iSearchBusinessServiceLIZIZ2 = C877210YMq.LIZIZ();
            if (iSearchBusinessServiceLIZIZ2 != null) {
                searchEnterParamLJJJZ2 = iSearchBusinessServiceLIZIZ2.LJJJZ(LJIILLIIL().LIZ);
            } else {
                searchEnterParamLJJJZ2 = null;
            }
            ILegouGoldBoosterBizService iLegouGoldBoosterBizService = ILegouGoldBoosterBizService.Companion.get();
            if (iLegouGoldBoosterBizService != null) {
                LJIILLIIL();
                if (searchEnterParamLJJJZ2 != null) {
                    enterSearchFrom2 = searchEnterParamLJJJZ2.getEnterSearchFrom();
                } else {
                    enterSearchFrom2 = null;
                }
                Intrinsics.areEqual("search_task_legou_task_page", enterSearchFrom2);
                iLegouGoldBoosterBizService.LIZJ();
            }
        }
        if (C1176270gbe.LJIJJ) {
            C0Z14 c0z14LIZ = C0YSH.LIZ(LJIILLIIL().LIZIZ);
            if (c0z14LIZ != null) {
                searchResultParam3 = c0z14LIZ.a;
                if (searchResultParam3 != null) {
                    searchResultParam3.setEnterMethod("switch_tab");
                    searchResultParam3.setSearchFrom("switch_tab");
                }
            } else {
                searchResultParam3 = null;
            }
            float f = SelectStatusViewModel.o;
            SelectStatusViewModel selectStatusViewModelLIZ = C0ZJ7.LIZ(LJIILLIIL().LIZJ);
            if (selectStatusViewModelLIZ != null) {
                selectStatusViewModelLIZ.h = searchResultParam3;
            }
            C1187770guC.LIZIZ(LJIILLIIL().LIZIZ).Yk1();
        }
        C0Z14 c0z14LIZ2 = C0YSH.LIZ(LJIILLIIL().LIZIZ);
        if (c0z14LIZ2 != null && (searchResultParam2 = c0z14LIZ2.a) != null) {
            CommodityResultParam commodityResultParam = searchResultParam2.getCommodityResultParam();
            if (commodityResultParam != null) {
                originSearchId = commodityResultParam.getOriginSearchId();
            } else {
                originSearchId = null;
            }
            C1183910gny c1183910gny = c1181670gkM.LJIIJJI;
            KProperty<?>[] kPropertyArr = C1181670gkM.LJIILJJIL;
            c1183910gny.setValue(c1181670gkM, kPropertyArr[9], originSearchId);
            CommodityResultParam commodityResultParam2 = searchResultParam2.getCommodityResultParam();
            if (commodityResultParam2 != null) {
                sortParams = commodityResultParam2.getSortParams();
            } else {
                sortParams = null;
            }
            c1181670gkM.LJIIL.setValue(c1181670gkM, kPropertyArr[10], sortParams);
        }
        C0ZHR c0zhrLIZ2 = C901440ZHv.LIZ(LJIILLIIL());
        if (c0zhrLIZ2 != null) {
            str = c0zhrLIZ2.LJIIJJI;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str) && (c0zhrLIZ = C901440ZHv.LIZ(LJIILLIIL())) != null) {
            str2 = c0zhrLIZ.LJIIJJI;
        } else {
            str2 = null;
        }
        c1181670gkM.LJJIIZ(str2);
        if (searchEnterParamLJJJZ != null) {
            enterSearchFrom = searchEnterParamLJJJZ.getEnterSearchFrom();
        } else {
            enterSearchFrom = null;
        }
        c1181670gkM.LJIJ(enterSearchFrom);
        ICommodityBusinessService.LIZ.getClass();
        ICommodityBusinessService iCommodityBusinessServiceLIZ = C877770YOu.LIZ();
        if (iCommodityBusinessServiceLIZ != null) {
            strLJ = iCommodityBusinessServiceLIZ.LJ(searchEnterParamLJJJZ);
        } else {
            strLJ = null;
        }
        C1183910gny c1183910gny2 = c1181670gkM.LIZLLL;
        KProperty<?>[] kPropertyArr2 = C1181670gkM.LJIILJJIL;
        c1183910gny2.setValue(c1181670gkM, kPropertyArr2[1], strLJ);
        if (searchEnterParamLJJJZ != null) {
            enterFromSecond2 = searchEnterParamLJJJZ.getEnterFromSecond();
        } else {
            enterFromSecond2 = null;
        }
        c1181670gkM.LJ.setValue(c1181670gkM, kPropertyArr2[2], enterFromSecond2);
        if (requestAction.LIZ == requestType2) {
            if (SearchBcmChainSettings.LIZ()) {
                c1181670gkM.LJI.setValue(c1181670gkM, kPropertyArr2[4], C1211500hWT.LIZIZ());
            }
            if (searchEnterParamLJJJZ == null || searchEnterParamLJJJZ.isFirstOpenContainerPage()) {
                C0Z14 c0z14 = this.o;
                if (c0z14 != null && (searchResultParam = c0z14.a) != null) {
                    str4 = searchResultParam.targetTab;
                } else {
                    str4 = null;
                }
                c1181670gkM.LJFF.setValue(c1181670gkM, kPropertyArr2[3], str4);
            }
            String address$default = IECSearchAddressService.DefaultImpls.getAddress$default(ECSearchAddressService.INSTANCE, LJIILLIIL().LIZIZ, null, "xiaodian.supermarket_pop", 2, null);
            c1181670gkM.LJII.setValue(c1181670gkM, kPropertyArr2[5], address$default);
            ECSearchFragmentAddressService.INSTANCE.setInstantAddress(LJIILLIIL().LIZIZ, address$default);
        } else {
            if (SearchBcmChainSettings.LIZ()) {
                c1181670gkM.LJI.setValue(c1181670gkM, kPropertyArr2[4], null);
            }
            c1181670gkM.LJFF.setValue(c1181670gkM, kPropertyArr2[3], null);
        }
        if (searchEnterParamLJJJZ != null) {
            ecomSceneId = searchEnterParamLJJJZ.getEcomSceneId();
        } else {
            ecomSceneId = null;
        }
        c1181670gkM.LJIIIIZZ.setValue(c1181670gkM, kPropertyArr2[6], ecomSceneId);
        if (!LJJIIZ()) {
            c1181670gkM.LJIIIZ.setValue(c1181670gkM, kPropertyArr2[7], ISearchService.Companion.LIZ(ISearchService.LIZ).getSearchSessionId());
        }
        if (LJIILLIIL().LIZIZ != null && (c1178160geh = (C1178160geh) ViewModelProviders.of(LJIILLIIL().LIZJ).get(C1178160geh.class)) != null) {
            str3 = c1178160geh.d;
            c1178160geh.d = null;
        } else {
            str3 = null;
        }
        c1181670gkM.LJIIJ.setValue(c1181670gkM, kPropertyArr2[8], str3);
        c1181670gkM.LJIILIIL.setValue(c1181670gkM, kPropertyArr2[11], Integer.valueOf(ECSearchTabFilterExperimrnt.LIZ()));
        super.Rv(requestAction, request);
    }
}
