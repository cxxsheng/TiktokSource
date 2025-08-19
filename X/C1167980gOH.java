package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.fragment.SearchIntermediateCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.fragment.SearchResultCommodityFragment;
import com.ss.android.ugc.aweme.discover.commodity.helper.CommodityHasMoreTabHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.ECSearchIntermediateHelper;
import com.ss.android.ugc.aweme.discover.commodity.helper.EcomSearchLynxTemplateDecodeHelper;
import com.ss.android.ugc.aweme.discover.commodity.settings.CommodityIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.commodity.settings.LegouSearchCommodityNewFrameworkAB;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchStateViewModel;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffCenter;
import com.ss.android.ugc.aweme.search.ecommerce.api.middlepage.IEcMiddlePageBffManager;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchInternal;
import com.ss.android.ugc.aweme.settings.ECPredictPrefetchOptAB;
import com.ss.android.ugc.aweme.settings.ECSearchPredictAB;
import com.ss.android.ugc.aweme.settings.ECSearchPredictEntranceAB;
import com.ss.android.ugc.aweme.settings.SearchLifeHistorySettings;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0gOH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167980gOH implements InterfaceC1168100gOT {
    public static final C1167980gOH LIZ = new C1167980gOH();

    @Override // X.InterfaceC1168100gOT
    public final String LJI() {
        return "ecommerce_subtab_switch";
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJII() {
        return true;
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // X.InterfaceC1168100gOT
    public final IntermediateSettingsHistory LJIIIZ() {
        return null;
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJIIL() {
        return true;
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC1168100gOT
    public final int LJIILL() {
        return R.layout.__res_0x7f0d2f5c;
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJIILLIIL() {
        return true;
    }

    @Override // X.InterfaceC1168100gOT
    public final InterfaceC1168590gPG LJIIZILJ() {
        return null;
    }

    @Override // X.InterfaceC1168100gOT
    public final String LJIJI() {
        return "";
    }

    @Override // X.InterfaceC1168100gOT
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJIJJLI(SearchEnterParam searchEnterParam) {
        return false;
    }

    @Override // X.InterfaceC1168100gOT
    public final FeedModel LJIL() {
        return null;
    }

    @Override // X.InterfaceC1168100gOT
    public final void LJJIFFI(DmtTabLayout dmtTabLayout, ViewGroup viewGroup) {
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // X.InterfaceC1168100gOT
    public final InterfaceC1169700gR3 LJJIIZ() {
        return null;
    }

    @Override // X.InterfaceC1168100gOT
    public final Fragment LJIJ() {
        return new SearchIntermediateCommodityFragment();
    }

    @Override // X.InterfaceC1168100gOT
    public final SearchResultFragment LJJIIJZLJL() {
        return new SearchResultCommodityFragment();
    }

    @Override // X.InterfaceC1168100gOT
    public final Fragment getContainerFragment() {
        return new ContainerIntermediateFragment() { // from class: X.0gOE
            public IEcMiddlePageBffManager k;

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
            public final String CV() {
                return "commodity";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/discover/commodity/fragment/ContainerIntermediateCommodityFragment";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "ContainerIntermediateCommodityFragment";
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
            public final IntermediateSettingsHistory zV() {
                return CommodityIntermediateContainerSettingsHistory.LIZJ;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
            public final Integer AV() {
                return 10;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
            public final void EV() {
                String sourceBtmToken;
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                SearchEnterParam searchEnterParamXV = xV();
                if (searchEnterParamXV != null) {
                    sourceBtmToken = searchEnterParamXV.getSourceBtmToken();
                } else {
                    sourceBtmToken = null;
                }
                btmSDK.registerBtmPageOnCreate(this, "a1128.b1925", sourceBtmToken);
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
            public final FeedModel BV(SearchEnterParam searchEnterParam) {
                FeedModel feedModel = (FeedModel) SettingsManager.getInstance().getValueSafely("dynamic_config_search_transfer_commodity", FeedModel.class, null);
                if (feedModel == null) {
                    return wV(getContext(), "intermediate/search_commodity_fallback.json");
                }
                return feedModel;
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onCreate(Bundle bundle) {
                IEcMiddlePageBffCenter middlePageBffCenter;
                super.onCreate(bundle);
                ECSearchIntermediateHelper.LIZ = System.currentTimeMillis();
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null && (middlePageBffCenter = ecommerceServiceLIZIZ.getMiddlePageBffCenter()) != null && middlePageBffCenter.isMiddlePageBffEnable() && xV() != null) {
                    IEcMiddlePageBffManager iEcMiddlePageBffManagerCreate = middlePageBffCenter.get();
                    if (iEcMiddlePageBffManagerCreate == null) {
                        iEcMiddlePageBffManagerCreate = middlePageBffCenter.create();
                        SearchEnterParam searchEnterParamXV = xV();
                        if (searchEnterParamXV != null) {
                            C1167960gOF.LIZ(searchEnterParamXV, iEcMiddlePageBffManagerCreate);
                        }
                    }
                    this.k = iEcMiddlePageBffManagerCreate;
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
            @Subscribe(threadMode = ThreadMode.MAIN)
            public void onMessageEvent(C1168240gOh event) throws JSONException {
                String word;
                Intrinsics.checkNotNullParameter(event, "event");
                FragmentActivity activity = getActivity();
                if (activity != null && event.LJ == activity.hashCode() && (word = event.LIZ.getWord()) != null && word.length() != 0) {
                    super.onMessageEvent(event);
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
            public final JSONObject vV(FeedModel feedModel) throws JSONException {
                JSONObject jSONObjectLIZ = ECSearchIntermediateHelper.LIZ(getActivity(), feedModel, xV(), CommodityIntermediateContainerSettingsHistory.LIZJ, AV(), this.k);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ContainerIntermediateFragment: GlobalProps = ");
                sb.append(jSONObjectLIZ);
                C1181120gjT.LIZLLL("SearchLog", StringBuilderCache.release(sb));
                return jSONObjectLIZ;
            }

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onPredictECSearch(C1167970gOG event) throws JSONException {
                FragmentActivity activity;
                String word;
                String str;
                SearchStateViewModel searchStateViewModelSl1;
                SearchEnterParam searchEnterParam;
                SearchEnterParam searchEnterParam2;
                String extra;
                JSONObject jSONObject;
                String strOptString;
                SearchStateViewModel searchStateViewModelSl12;
                SearchEnterParam searchEnterParam3;
                Intrinsics.checkNotNullParameter(event, "event");
                if (ECSearchPredictAB.isOpen() && (activity = getActivity()) != null && event.LJ == activity.hashCode() && (word = event.LIZ.getWord()) != null && word.length() != 0) {
                    if (Intrinsics.areEqual(event.LIZIZ, "suggest")) {
                        str = "recom_search";
                    } else if (Intrinsics.areEqual(event.LIZIZ, "history")) {
                        str = "search_history";
                    } else {
                        return;
                    }
                    if (!ECSearchPredictEntranceAB.isEntranceEnable(str)) {
                        return;
                    }
                    String str2 = "";
                    String extra2 = null;
                    if (Intrinsics.areEqual(event.LIZIZ, "suggest")) {
                        SearchResultParam searchResultParam = new SearchResultParam();
                        searchResultParam.setSearchFrom(str);
                        searchResultParam.setKeyword(event.LIZ.getWord());
                        searchResultParam.setClientEngineExtra(event.LJI);
                        searchResultParam.setClientServerExtra(event.LJII);
                        JSONObject jSONObject2 = event.LJFF;
                        if (jSONObject2 != null) {
                            strOptString = jSONObject2.optString("recommend_word_session_id");
                        } else {
                            strOptString = null;
                        }
                        searchResultParam.setQrecImprId(strOptString);
                        JSONObject jSONObject3 = event.LJFF;
                        if (jSONObject3 != null) {
                            JSONObject jSONObject4 = new JSONObject();
                            SearchEnterParam searchEnterParam4 = searchResultParam.getSearchEnterParam();
                            if (searchEnterParam4 != null) {
                                extra2 = searchEnterParam4.getExtra();
                            }
                            C0Z1B.LIZLLL(extra2, jSONObject4);
                            C0Z1B.LJ(jSONObject4, jSONObject3, true);
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            SearchEnterParam searchEnterParam5 = searchResultParam.getSearchEnterParam();
                            if (searchEnterParam5 != null) {
                                searchEnterParam5.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                            }
                        }
                        searchResultParam.targetTab = event.LIZLLL;
                        String str3 = event.LJIIJJI;
                        if (str3 == null) {
                            str3 = "";
                        }
                        searchResultParam.setSaleType(str3);
                        String str4 = event.LJIIL;
                        if (str4 == null) {
                            str4 = "";
                        }
                        searchResultParam.setSaleStyle(str4);
                        String str5 = event.LJIILIIL;
                        if (str5 == null) {
                            str5 = "";
                        }
                        searchResultParam.setSaleTextContent(str5);
                        String str6 = event.LJIIJ;
                        if (str6 != null) {
                            str2 = str6;
                        }
                        searchResultParam.setTransEventExtra(str2);
                        if (!TextUtils.isEmpty(searchResultParam.targetTab) && (searchEnterParam3 = searchResultParam.getSearchEnterParam()) != null) {
                            String targetTab = searchResultParam.targetTab;
                            Intrinsics.checkNotNullExpressionValue(targetTab, "targetTab");
                            searchEnterParam3.setTargetTabName(targetTab);
                        }
                        searchResultParam.setIsFromPredict(true);
                        if (ECPredictPrefetchOptAB.isOpen()) {
                            Intrinsics.checkNotNull(searchResultParam);
                            SearchInternal.LJIIIZ(searchResultParam);
                            return;
                        }
                        SearchIntermediateViewModel searchIntermediateViewModel = this.d;
                        if (searchIntermediateViewModel != null && (searchStateViewModelSl12 = searchIntermediateViewModel.sl1()) != null && searchStateViewModelSl12.hasSearchContainerCreated) {
                            return;
                        }
                        Intrinsics.checkNotNull(searchResultParam);
                        SearchInternal.LJIIIZ(searchResultParam);
                        return;
                    }
                    SearchResultParam searchResultParam2 = new SearchResultParam();
                    searchResultParam2.setSearchFrom(str);
                    searchResultParam2.setKeyword(event.LIZ.getWord());
                    JSONObject jSONObject5 = event.LJFF;
                    if (jSONObject5 != null) {
                        JSONObject jSONObject6 = new JSONObject();
                        SearchEnterParam searchEnterParam6 = searchResultParam2.getSearchEnterParam();
                        if (searchEnterParam6 != null) {
                            extra2 = searchEnterParam6.getExtra();
                        }
                        C0Z1B.LIZLLL(extra2, jSONObject6);
                        C0Z1B.LJ(jSONObject6, jSONObject5, true);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject6);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                        SearchEnterParam searchEnterParam7 = searchResultParam2.getSearchEnterParam();
                        if (searchEnterParam7 != null) {
                            searchEnterParam7.setExtra(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
                        }
                        JSONObject jSONObject7 = new JSONObject();
                        jSONObject7.put("enter_from_second", jSONObject5.optString("enter_from_second", ""));
                        searchResultParam2.setLynxExtra(jSONObject7);
                    }
                    if (Intrinsics.areEqual("ecom_search_middle_newer_area", event.LIZIZ)) {
                        searchResultParam2.setClientEngineExtra(event.LJI);
                    }
                    searchResultParam2.targetTab = event.LIZLLL;
                    searchResultParam2.setSearchFrom(event.LJIIIIZZ);
                    searchResultParam2.setWordReason(event.LJIIIZ);
                    searchResultParam2.setTransEventExtra(event.LJIIJ);
                    searchResultParam2.setClientServerExtra(event.LJII);
                    try {
                        if (SearchLifeHistorySettings.LIZ() && (searchEnterParam2 = searchResultParam2.getSearchEnterParam()) != null && (extra = searchEnterParam2.getExtra()) != null && (jSONObject = FormatExtensionKtKt.toJSONObject(extra)) != null) {
                            jSONObject.put("search_log_extra", event.LJIILL);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.com5.fra.con112", "opre7ecsea", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                    EcommerceService.LIZ.getClass();
                    EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                    if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJIIZ(getContext()) && !TextUtils.isEmpty(searchResultParam2.targetTab) && (searchEnterParam = searchResultParam2.getSearchEnterParam()) != null) {
                        String targetTab2 = searchResultParam2.targetTab;
                        Intrinsics.checkNotNullExpressionValue(targetTab2, "targetTab");
                        searchEnterParam.setTargetTabName(targetTab2);
                    }
                    searchResultParam2.setIsFromPredict(true);
                    if (ECPredictPrefetchOptAB.isOpen()) {
                        Intrinsics.checkNotNull(searchResultParam2);
                        SearchInternal.LJIIIZ(searchResultParam2);
                        return;
                    }
                    SearchIntermediateViewModel searchIntermediateViewModel2 = this.d;
                    if (searchIntermediateViewModel2 != null && (searchStateViewModelSl1 = searchIntermediateViewModel2.sl1()) != null && searchStateViewModelSl1.hasSearchContainerCreated) {
                        return;
                    }
                    Intrinsics.checkNotNull(searchResultParam2);
                    SearchInternal.LJIIIZ(searchResultParam2);
                }
            }

            @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
            public final void onViewCreated(View view, Bundle bundle) throws JSONException {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onViewCreated(view, bundle);
                C938603ev.LIZ(150);
                EcommerceService.LIZ.getClass();
                EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
                if (ecommerceServiceLIZIZ != null) {
                    ecommerceServiceLIZIZ.snapBoostEcomSearchClass();
                }
                EcomSearchLynxTemplateDecodeHelper.LIZ();
            }
        };
    }

    @Override // X.InterfaceC1168100gOT
    public final C896070Yyo LJFF() {
        return new C896070Yyo(false, false, (Set) null, false, false, 63);
    }

    @Override // X.InterfaceC1168100gOT
    public final int LIZLLL() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1168100gOT
    public final int LJIIJ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJIILIIL() {
        if (((Number) LegouSearchCommodityNewFrameworkAB.LIZ.getValue()).intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
    public final boolean LIZIZ(SearchEnterParam searchEnterParam) {
        return CommodityHasMoreTabHelper.LIZ(searchEnterParam, false);
    }

    @Override // X.InterfaceC1168100gOT
    public final Set<String> LJJ(Context context) {
        return C1168090gOS.LIZJ();
    }

    @Override // X.InterfaceC1168100gOT
    public final Drawable LJJII(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840c0);
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C895630Yy6.LIZ(activity).LIZIZ(activity, C1168140gOX.LJIJJLI(activity));
    }

    @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
    public final String LIZ(String labelName) {
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        switch (labelName.hashCode()) {
            case -1413448802:
                if (!labelName.equals("ecom_instant")) {
                    return null;
                }
                return "ecom_instant";
            case -1205365:
                if (!labelName.equals("ecommerce_live")) {
                    return null;
                }
                return "ecommerce_live";
            case 1235639208:
                if (!labelName.equals("ecommerce_on_sale")) {
                    return null;
                }
                return "ecommerce_on_sale";
            case 1528280640:
                if (!labelName.equals("ecommerce")) {
                    return null;
                }
                return "ecommerce_synthesis";
            case 1875479094:
                if (!labelName.equals("ecom_content")) {
                    return null;
                }
                return "ecom_content";
            default:
                return null;
        }
    }

    @Override // X.InterfaceC1168100gOT
    public final String LJJI(SearchResultParam searchResultParam, SearchEnterParam searchEnterParam) {
        if (searchEnterParam != null) {
            return searchEnterParam.getEnterSearchFrom();
        }
        return null;
    }

    @Override // X.InterfaceC1168100gOT
    public final View LJJIII(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C1186310grq(context, i);
    }

    @Override // X.InterfaceC1168100gOT
    public final void LIZJ(FragmentActivity activity, String str, View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        C895630Yy6.LIZ(activity).LIZJ(activity, str, anchorView);
    }
}
