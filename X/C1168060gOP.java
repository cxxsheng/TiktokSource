package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediateExperienceFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.life.service.SearchLifeService;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediateCommonOptimizeExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIntermediateAnnieXBasicAbilityBlockList;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.ecommerce.api.ECSearchHybridService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gOP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168060gOP {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1168100gOT LIZ(Context context) {
        FragmentActivity fragmentActivity;
        Boolean boolValueOf = Boolean.valueOf(C1168120gOV.LIZ(context));
        if (boolValueOf != null && boolValueOf.booleanValue()) {
            return new InterfaceC1168100gOT() { // from class: X.0gOI
                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final boolean LIZIZ(SearchEnterParam searchEnterParam) {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LIZLLL() {
                    return 0;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJI() {
                    return "switch_tab";
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJII() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final IntermediateSettingsHistory LJIIIZ() {
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIJJI() {
                    return true;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILJJIL() {
                    return true;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIILL() {
                    return R.layout.__res_0x7f0d309d;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILLIIL() {
                    return false;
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
                    return true;
                }

                @Override // X.InterfaceC1168100gOT
                public final FeedModel LJIL() {
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJJI(SearchResultParam searchResultParam, SearchEnterParam searchEnterParam) {
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJJIIJ() {
                    return true;
                }

                @Override // X.InterfaceC1168100gOT
                public final InterfaceC1169700gR3 LJJIIZ() {
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIIJ() {
                    return C1168090gOS.LIZLLL();
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment LJIJ() {
                    return new C1165660gKX();
                }

                @Override // X.InterfaceC1168100gOT
                public final SearchResultFragment LJJIIJZLJL() {
                    return new SearchResultFragment() { // from class: X.0gG6
                        @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/discover/ui/hotspot/SearchResultHotSpotFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "SearchResultHotSpotFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment
                        public final void eW() {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            super.eW();
                            View view = getView();
                            if (view != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fl_intput_hint_container);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            }
                            TextView textView = this.l;
                            if (textView != null && textView.getVisibility() == 0) {
                                this.l.setVisibility(8);
                            }
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment
                        public final C1175810gau wX(SearchResultParam searchResultParam) {
                            int i = C1175810gau.P0;
                            Bundle bundle = new Bundle();
                            bundle.putSerializable("search_param", searchResultParam);
                            C1162920gG7 c1162920gG7 = new C1162920gG7();
                            c1162920gG7.setArguments(bundle);
                            return c1162920gG7;
                        }
                    };
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment getContainerFragment() {
                    return new C1162920gG7();
                }

                @Override // X.InterfaceC1168100gOT
                public final C896070Yyo LJFF() {
                    return new C896070Yyo(false, false, (Set) null, false, false, 63);
                }

                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final String LIZ(String labelName) {
                    Intrinsics.checkNotNullParameter(labelName, "labelName");
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJ(FragmentActivity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final Set<String> LJJ(Context context2) {
                    return C1168090gOS.LIZJ();
                }

                @Override // X.InterfaceC1168100gOT
                public final Drawable LJJII(Context context2) {
                    return C1168090gOS.LIZIZ(this, context2);
                }

                @Override // X.InterfaceC1168100gOT
                public final void LJJIFFI(DmtTabLayout dmtTabLayout, ViewGroup viewGroup) {
                    C1168090gOS.LJ(dmtTabLayout, viewGroup);
                }

                @Override // X.InterfaceC1168100gOT
                public final View LJJIII(int i, Context context2) {
                    return C1168090gOS.LIZ(context2, i);
                }

                @Override // X.InterfaceC1168100gOT
                public final void LIZJ(FragmentActivity fragmentActivity2, String str, View view) {
                    C1168090gOS.LJFF(view, fragmentActivity2);
                }
            };
        }
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return LIZIZ(C1168140gOX.LJIJJLI(fragmentActivity));
    }

    public static InterfaceC1168100gOT LIZIZ(SearchEnterParam searchEnterParam) {
        C1167980gOH c1167980gOHLJJIIZ;
        if (C1168140gOX.LIZLLL(searchEnterParam)) {
            ECSearchHybridService.LIZ.getClass();
            ECSearchHybridService eCSearchHybridServiceLIZ = C0YDX.LIZ();
            if (eCSearchHybridServiceLIZ != null && (c1167980gOHLJJIIZ = eCSearchHybridServiceLIZ.LJJIIZ()) != null) {
                return c1167980gOHLJJIIZ;
            }
            return C1168050gOO.LIZ;
        }
        if (C1168140gOX.LJIIIZ(searchEnterParam)) {
            return new InterfaceC1168100gOT() { // from class: X.0gOL
                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final boolean LIZIZ(SearchEnterParam searchEnterParam2) {
                    return true;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LIZLLL() {
                    return 0;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJI() {
                    return "switch_tab";
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJII() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIJJI() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILJJIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIILL() {
                    return R.layout.__res_0x7f0d309d;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILLIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJIJI() {
                    return "";
                }

                @Override // X.InterfaceC1168100gOT
                public final void LJIJJ() {
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIJJLI(SearchEnterParam searchEnterParam2) {
                    return false;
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
                public final IntermediateSettingsHistory LJIIIZ() {
                    return SearchIntermediateContainerSettingsHistory.LIZJ;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIIJ() {
                    return C1168090gOS.LIZLLL();
                }

                @Override // X.InterfaceC1168100gOT
                public final InterfaceC1168590gPG LJIIZILJ() {
                    return new C1168570gPE();
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment LJIJ() {
                    return new C1165660gKX();
                }

                @Override // X.InterfaceC1168100gOT
                public final FeedModel LJIL() {
                    return C1163940gHl.LIZ();
                }

                @Override // X.InterfaceC1168100gOT
                public final SearchResultFragment LJJIIJZLJL() {
                    return new SearchResultFragment();
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment getContainerFragment() {
                    return new C1163930gHk();
                }

                @Override // X.InterfaceC1168100gOT
                public final C896070Yyo LJFF() {
                    return new C896070Yyo(SearchIntermediateCommonOptimizeExperiment.LIZ().LJ(), !SearchIntermediateCommonOptimizeExperiment.LIZ().LIZ(), SearchIntermediateAnnieXBasicAbilityBlockList.LIZ(), true, SearchIntermediateCommonOptimizeExperiment.LIZ().LIZ(), 32);
                }

                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final String LIZ(String labelName) {
                    Intrinsics.checkNotNullParameter(labelName, "labelName");
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJ(FragmentActivity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final Set<String> LJJ(Context context) {
                    return C1168090gOS.LIZJ();
                }

                @Override // X.InterfaceC1168100gOT
                public final Drawable LJJII(Context context) {
                    return C1168090gOS.LIZIZ(this, context);
                }

                @Override // X.InterfaceC1168100gOT
                public final void LJJIFFI(DmtTabLayout dmtTabLayout, ViewGroup viewGroup) {
                    C1168090gOS.LJ(dmtTabLayout, viewGroup);
                }

                @Override // X.InterfaceC1168100gOT
                public final View LJJIII(int i, Context context) {
                    return C1168090gOS.LIZ(context, i);
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJJI(SearchResultParam searchResultParam, SearchEnterParam searchEnterParam2) {
                    SearchEnterParam searchEnterParam3;
                    int iLJJIJIIJIL;
                    if (searchResultParam != null) {
                        searchEnterParam3 = searchResultParam.getSearchEnterParam();
                    } else {
                        searchEnterParam3 = null;
                    }
                    if (C1168140gOX.LJIIIZ(searchEnterParam3)) {
                        C0ZA5.LIZ.getClass();
                        List listLIZ = C0ZA5.LIZ(true);
                        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
                        if (iSearchCommonMobParamProviderLIZ != null) {
                            iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
                        } else {
                            iLJJIJIIJIL = 0;
                        }
                        String tabType = ((TabFeedModel) listLIZ.get(iLJJIJIIJIL)).getTabType();
                        Intrinsics.checkNotNull(tabType);
                        return C0ZA5.LIZIZ(tabType);
                    }
                    return "others_homepage_work";
                }

                @Override // X.InterfaceC1168100gOT
                public final void LIZJ(FragmentActivity fragmentActivity, String str, View view) {
                    C1168090gOS.LJFF(view, fragmentActivity);
                }
            };
        }
        if (C1168140gOX.LJIIL(searchEnterParam)) {
            return new InterfaceC1168100gOT() { // from class: X.0gOM
                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final boolean LIZIZ(SearchEnterParam searchEnterParam2) {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LIZLLL() {
                    return 0;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJI() {
                    return "switch_tab";
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJII() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIJJI() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILJJIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIILL() {
                    return R.layout.__res_0x7f0d309d;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILLIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJIJI() {
                    return "";
                }

                @Override // X.InterfaceC1168100gOT
                public final void LJIJJ() {
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIJJLI(SearchEnterParam searchEnterParam2) {
                    return false;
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
                public final IntermediateSettingsHistory LJIIIZ() {
                    return SearchIntermediateContainerSettingsHistory.LIZJ;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIIJ() {
                    return C1168090gOS.LIZLLL();
                }

                @Override // X.InterfaceC1168100gOT
                public final InterfaceC1168590gPG LJIIZILJ() {
                    return new C1168570gPE();
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment LJIJ() {
                    return new C1165660gKX();
                }

                @Override // X.InterfaceC1168100gOT
                public final FeedModel LJIL() {
                    return C1163940gHl.LIZ();
                }

                @Override // X.InterfaceC1168100gOT
                public final SearchResultFragment LJJIIJZLJL() {
                    return new SearchResultFragment();
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment getContainerFragment() {
                    return new C1163930gHk();
                }

                @Override // X.InterfaceC1168100gOT
                public final C896070Yyo LJFF() {
                    return new C896070Yyo(SearchIntermediateCommonOptimizeExperiment.LIZ().LJ(), !SearchIntermediateCommonOptimizeExperiment.LIZ().LIZ(), SearchIntermediateAnnieXBasicAbilityBlockList.LIZ(), true, SearchIntermediateCommonOptimizeExperiment.LIZ().LIZ(), 32);
                }

                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final String LIZ(String labelName) {
                    Intrinsics.checkNotNullParameter(labelName, "labelName");
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJ(FragmentActivity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final Set<String> LJJ(Context context) {
                    return C1168090gOS.LIZJ();
                }

                @Override // X.InterfaceC1168100gOT
                public final Drawable LJJII(Context context) {
                    return C1168090gOS.LIZIZ(this, context);
                }

                @Override // X.InterfaceC1168100gOT
                public final void LJJIFFI(DmtTabLayout dmtTabLayout, ViewGroup viewGroup) {
                    C1168090gOS.LJ(dmtTabLayout, viewGroup);
                }

                @Override // X.InterfaceC1168100gOT
                public final View LJJIII(int i, Context context) {
                    return C1168090gOS.LIZ(context, i);
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJJI(SearchResultParam searchResultParam, SearchEnterParam searchEnterParam2) {
                    if (!C1168140gOX.LIZIZ(searchEnterParam2)) {
                        return "others_homepage_work";
                    }
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final void LIZJ(FragmentActivity fragmentActivity, String str, View view) {
                    C1168090gOS.LJFF(view, fragmentActivity);
                }
            };
        }
        if (C1168140gOX.LJIILJJIL(searchEnterParam)) {
            C1168000gOJ c1168000gOJLIZIZ = SearchLifeService.LJIIJ().LIZIZ();
            Intrinsics.checkNotNull(c1168000gOJLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.config.ISearchPageStrategy");
            return c1168000gOJLIZIZ;
        }
        if (C1168140gOX.LJIIZILJ(searchEnterParam)) {
            return new InterfaceC1168100gOT() { // from class: X.0gOK
                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final boolean LIZIZ(SearchEnterParam searchEnterParam2) {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LIZLLL() {
                    return 0;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJI() {
                    return "switch_tab";
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJII() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIJJI() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILJJIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIILL() {
                    return R.layout.__res_0x7f0d309d;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILLIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJIJI() {
                    return "";
                }

                @Override // X.InterfaceC1168100gOT
                public final void LJIJJ() {
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIJJLI(SearchEnterParam searchEnterParam2) {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJJI(SearchResultParam searchResultParam, SearchEnterParam searchEnterParam2) {
                    return "personal_homepage_history";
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
                public final IntermediateSettingsHistory LJIIIZ() {
                    return SearchIntermediateContainerSettingsHistory.LIZJ;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIIJ() {
                    return C1168090gOS.LIZLLL();
                }

                @Override // X.InterfaceC1168100gOT
                public final InterfaceC1168590gPG LJIIZILJ() {
                    return new InterfaceC1168590gPG() { // from class: X.0gPD
                        @Override // X.InterfaceC1168590gPG
                        public final Map<String, Object> LIZLLL(SearchEnterParam searchEnterParam2) {
                            return C1168540gPB.LIZ(searchEnterParam2);
                        }

                        @Override // X.InterfaceC1168590gPG
                        public final TemplateData LJ(SearchEnterParam searchEnterParam2) {
                            return C1168540gPB.LIZIZ(searchEnterParam2);
                        }

                        @Override // X.InterfaceC893620Yur
                        public final TemplateData LIZ(Context context, C893960YvP c893960YvP) {
                            return C1168540gPB.LJ(this, context, c893960YvP);
                        }

                        @Override // X.InterfaceC893620Yur
                        public final Map<String, Object> LIZIZ(Context context, C893960YvP c893960YvP) {
                            return C1168540gPB.LIZJ(this, context, c893960YvP);
                        }

                        @Override // X.InterfaceC893620Yur
                        public final Map<String, Object> LIZJ(DynamicCardContext dynamicCardContext, C893960YvP c893960YvP) {
                            return C1168540gPB.LIZLLL(dynamicCardContext, c893960YvP);
                        }
                    };
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment LJIJ() {
                    return new C1165660gKX();
                }

                @Override // X.InterfaceC1168100gOT
                public final SearchResultFragment LJJIIJZLJL() {
                    return new SearchResultFragment();
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment getContainerFragment() {
                    return new ContainerIntermediateFragment() { // from class: X.0gHh
                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
                        public final String CV() {
                            return "history";
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/discover/ui/intermediate/ContainerIntermediateHistoryFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "ContainerIntermediateHistoryFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
                        public final void EV() {
                            BtmSDK.INSTANCE.registerPageInstance(this, "a1128.b5813", true);
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
                        public final FeedModel BV(SearchEnterParam searchEnterParam2) {
                            FeedModel feedModelLIZ = C898090Z4y.LIZ((FeedModel) SettingsManager.getInstance().getValueSafely("dynamic_config_search_transfer_history", FeedModel.class, null), "history");
                            if (feedModelLIZ == null) {
                                return wV(getContext(), "intermediate/search_main_v2_profile.json");
                            }
                            return feedModelLIZ;
                        }
                    };
                }

                @Override // X.InterfaceC1168100gOT
                public final FeedModel LJIL() {
                    return C898090Z4y.LIZ((FeedModel) SettingsManager.getInstance().getValueSafely("dynamic_config_search_transfer_history", FeedModel.class, null), "history");
                }

                @Override // X.InterfaceC1168100gOT
                public final C896070Yyo LJFF() {
                    return new C896070Yyo(SearchIntermediateCommonOptimizeExperiment.LIZ().LJ(), !SearchIntermediateCommonOptimizeExperiment.LIZ().LIZ(), SearchIntermediateAnnieXBasicAbilityBlockList.LIZ(), true, SearchIntermediateCommonOptimizeExperiment.LIZ().LIZ(), 32);
                }

                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final String LIZ(String labelName) {
                    Intrinsics.checkNotNullParameter(labelName, "labelName");
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJ(FragmentActivity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final Set<String> LJJ(Context context) {
                    return C1168090gOS.LIZJ();
                }

                @Override // X.InterfaceC1168100gOT
                public final Drawable LJJII(Context context) {
                    return C1168090gOS.LIZIZ(this, context);
                }

                @Override // X.InterfaceC1168100gOT
                public final void LJJIFFI(DmtTabLayout dmtTabLayout, ViewGroup viewGroup) {
                    C1168090gOS.LJ(dmtTabLayout, viewGroup);
                }

                @Override // X.InterfaceC1168100gOT
                public final View LJJIII(int i, Context context) {
                    return C1168090gOS.LIZ(context, i);
                }

                @Override // X.InterfaceC1168100gOT
                public final void LIZJ(FragmentActivity fragmentActivity, String str, View view) {
                    C1168090gOS.LJFF(view, fragmentActivity);
                }
            };
        }
        if (C1168140gOX.LJII(searchEnterParam)) {
            return new InterfaceC1168100gOT() { // from class: X.0gON
                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final boolean LIZIZ(SearchEnterParam searchEnterParam2) {
                    return true;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LIZLLL() {
                    return 0;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJI() {
                    return "switch_tab";
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJII() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIIIZZ() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIJJI() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILJJIL() {
                    return true;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIILL() {
                    return R.layout.__res_0x7f0d309d;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIILLIIL() {
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJIJI() {
                    return "";
                }

                @Override // X.InterfaceC1168100gOT
                public final void LJIJJ() {
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJIJJLI(SearchEnterParam searchEnterParam2) {
                    return true;
                }

                @Override // X.InterfaceC1168100gOT
                public final String LJJI(SearchResultParam searchResultParam, SearchEnterParam searchEnterParam2) {
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJJIIJ() {
                    return true;
                }

                @Override // X.InterfaceC1168100gOT
                public final InterfaceC1169700gR3 LJJIIZ() {
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final IntermediateSettingsHistory LJIIIZ() {
                    return C1163920gHj.LIZ;
                }

                @Override // X.InterfaceC1168100gOT
                public final int LJIIJ() {
                    return C1168090gOS.LIZLLL();
                }

                @Override // X.InterfaceC1168100gOT
                public final InterfaceC1168590gPG LJIIZILJ() {
                    return new InterfaceC1168590gPG() { // from class: X.0gPC
                        @Override // X.InterfaceC1168590gPG
                        public final Map<String, Object> LIZLLL(SearchEnterParam searchEnterParam2) {
                            return C1168540gPB.LIZ(searchEnterParam2);
                        }

                        @Override // X.InterfaceC1168590gPG
                        public final TemplateData LJ(SearchEnterParam searchEnterParam2) {
                            return C1168540gPB.LIZIZ(searchEnterParam2);
                        }

                        @Override // X.InterfaceC893620Yur
                        public final TemplateData LIZ(Context context, C893960YvP c893960YvP) {
                            return C1168540gPB.LJ(this, context, c893960YvP);
                        }

                        @Override // X.InterfaceC893620Yur
                        public final Map<String, Object> LIZIZ(Context context, C893960YvP c893960YvP) {
                            return C1168540gPB.LIZJ(this, context, c893960YvP);
                        }

                        @Override // X.InterfaceC893620Yur
                        public final Map<String, Object> LIZJ(DynamicCardContext dynamicCardContext, C893960YvP c893960YvP) {
                            return C1168540gPB.LIZLLL(dynamicCardContext, c893960YvP);
                        }
                    };
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment LJIJ() {
                    return new SearchIntermediateExperienceFragment();
                }

                @Override // X.InterfaceC1168100gOT
                public final SearchResultFragment LJJIIJZLJL() {
                    return new SearchResultFragment() { // from class: X.0gOR
                        @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/discover/ui/SearchResultExperienceFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.SearchResultFragment, com.ss.android.ugc.aweme.discover.ui.BaseDiscoveryAndSearchFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "SearchResultExperienceFragment";
                        }
                    };
                }

                @Override // X.InterfaceC1168100gOT
                public final Fragment getContainerFragment() {
                    return new ContainerIntermediateFragment() { // from class: X.0gHi
                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
                        public final String CV() {
                            return "experience";
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneFullName() {
                            return "com/ss/android/ugc/aweme/discover/ui/intermediate/ContainerIntermediateExperienceFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                        public final String getSceneSimpleName() {
                            return "ContainerIntermediateExperienceFragment";
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment, androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
                        public final IntermediateSettingsHistory zV() {
                            return C1163920gHj.LIZ;
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
                        public final Integer AV() {
                            IntermediateSettingsHistory intermediateSettingsHistory = C1163920gHj.LIZ;
                            if (intermediateSettingsHistory != null) {
                                return intermediateSettingsHistory.LIZIZ();
                            }
                            return null;
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
                        public final void EV() {
                            BtmSDK.INSTANCE.registerPageInstance(this, "a1128.b06089", true);
                        }

                        @Override // com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment
                        public final FeedModel BV(SearchEnterParam searchEnterParam2) {
                            FeedModel feedModelLIZ = C898090Z4y.LIZ((FeedModel) SettingsManager.getInstance().getValueSafely("dynamic_config_search_transfer_experience", FeedModel.class, null), "experience");
                            if (feedModelLIZ == null) {
                                return wV(getContext(), "intermediate/search_experience_fallback.json");
                            }
                            return feedModelLIZ;
                        }
                    };
                }

                @Override // X.InterfaceC1168100gOT
                public final FeedModel LJIL() {
                    return C898090Z4y.LIZ((FeedModel) SettingsManager.getInstance().getValueSafely("dynamic_config_search_transfer_experience", FeedModel.class, null), "experience");
                }

                @Override // X.InterfaceC1168100gOT
                public final C896070Yyo LJFF() {
                    return new C896070Yyo(SearchIntermediateCommonOptimizeExperiment.LIZ().LJ(), !SearchIntermediateCommonOptimizeExperiment.LIZ().LIZ(), SearchIntermediateAnnieXBasicAbilityBlockList.LIZ(), true, SearchIntermediateCommonOptimizeExperiment.LIZ().LIZ(), 32);
                }

                @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
                public final String LIZ(String labelName) {
                    Intrinsics.checkNotNullParameter(labelName, "labelName");
                    return null;
                }

                @Override // X.InterfaceC1168100gOT
                public final boolean LJ(FragmentActivity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    return false;
                }

                @Override // X.InterfaceC1168100gOT
                public final Set<String> LJJ(Context context) {
                    return C1168090gOS.LIZJ();
                }

                @Override // X.InterfaceC1168100gOT
                public final Drawable LJJII(Context context) {
                    return C1168090gOS.LIZIZ(this, context);
                }

                @Override // X.InterfaceC1168100gOT
                public final void LJJIFFI(DmtTabLayout dmtTabLayout, ViewGroup viewGroup) {
                    C1168090gOS.LJ(dmtTabLayout, viewGroup);
                }

                @Override // X.InterfaceC1168100gOT
                public final View LJJIII(int i, Context context) {
                    return C1168090gOS.LIZ(context, i);
                }

                @Override // X.InterfaceC1168100gOT
                public final void LIZJ(FragmentActivity fragmentActivity, String str, View view) {
                    C1168090gOS.LJFF(view, fragmentActivity);
                }
            };
        }
        return C1168050gOO.LIZ;
    }
}
