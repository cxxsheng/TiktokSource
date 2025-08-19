package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.PoiLifeMallIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.ui.SearchIntermediatePoiLifeMallFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.SearchResultPoiLifeMallFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediatePoiLifeMallFragment;
import com.ss.android.ugc.aweme.search.abtest.experiment.PoiSearchBarGuessSseExp;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediatePoiContextFreePreloadExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediatePoiUpdateDataOptExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediatePoiUseAnnieXExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLifeIntermediateDecodeExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLifeIntermediateMobOptExp;
import com.ss.android.ugc.aweme.search.abtest.settings.LifeMallSearchSettings;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIntermediateAnnieXBasicAbilityBlockList;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.intermediate.PoiLifeSearchIntermediateLynxHelper;
import com.ss.android.ugc.aweme.search.life.api.LifeMallConfig;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gOJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168000gOJ implements InterfaceC1168100gOT {
    public static final C1168000gOJ LIZ = new C1168000gOJ();

    @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
    public final boolean LIZIZ(SearchEnterParam searchEnterParam) {
        return false;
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
    public final String LJJI(SearchResultParam searchResultParam, SearchEnterParam searchEnterParam) {
        return null;
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJJIIJ() {
        return false;
    }

    @Override // X.InterfaceC1168100gOT
    public final IntermediateSettingsHistory LJIIIZ() {
        return PoiLifeMallIntermediateContainerSettingsHistory.LIZJ;
    }

    @Override // X.InterfaceC1168100gOT
    public final InterfaceC1169700gR3 LJJIIZ() {
        return PoiLifeSearchIntermediateLynxHelper.LIZ;
    }

    @Override // X.InterfaceC1168100gOT
    public final InterfaceC1168590gPG LJIIZILJ() {
        return new InterfaceC1168590gPG() { // from class: X.0gP8
            @Override // X.InterfaceC1168590gPG
            public final TemplateData LJ(SearchEnterParam searchEnterParam) {
                return C1168540gPB.LIZIZ(searchEnterParam);
            }

            /* JADX WARN: Removed duplicated region for block: B:66:0x01a1  */
            /* JADX WARN: Type inference failed for: r0v117, types: [T, kotlin.Unit] */
            /* JADX WARN: Type inference failed for: r0v22, types: [T, org.json.JSONObject] */
            @Override // X.InterfaceC1168590gPG
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.util.Map<java.lang.String, java.lang.Object> LIZLLL(com.ss.android.ugc.aweme.search.model.SearchEnterParam r27) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1073
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1168510gP8.LIZLLL(com.ss.android.ugc.aweme.search.model.SearchEnterParam):java.util.Map");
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
        return new SearchIntermediatePoiLifeMallFragment();
    }

    @Override // X.InterfaceC1168100gOT
    public final FeedModel LJIL() {
        return C1163890gHg.LIZ();
    }

    @Override // X.InterfaceC1168100gOT
    public final SearchResultFragment LJJIIJZLJL() {
        return new SearchResultPoiLifeMallFragment();
    }

    @Override // X.InterfaceC1168100gOT
    public final Fragment getContainerFragment() {
        return new ContainerIntermediatePoiLifeMallFragment();
    }

    @Override // X.InterfaceC1168100gOT
    public final int LIZLLL() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1168100gOT
    public final int LJIIJ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.InterfaceC1168100gOT
    public final C896070Yyo LJFF() {
        return new C896070Yyo(((Boolean) SearchIntermediatePoiUseAnnieXExperiment.LIZ.getValue()).booleanValue(), !((Boolean) r1.getValue()).booleanValue(), (Set<String>) SearchIntermediateAnnieXBasicAbilityBlockList.LIZ(), ((Boolean) SearchIntermediatePoiUpdateDataOptExperiment.LIZ.getValue()).booleanValue(), ((Boolean) SearchIntermediatePoiContextFreePreloadExperiment.LIZ.getValue()).booleanValue(), PoiSearchBarGuessSseExp.LIZ());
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
    public final Drawable LJJII(Context context) {
        return C1168090gOS.LIZIZ(this, context);
    }

    @Override // X.InterfaceC1168100gOT
    public final Set<String> LJJ(Context context) {
        Set<String> setLIZJ = C1168090gOS.LIZJ();
        if (((Boolean) SearchLifeIntermediateMobOptExp.LIZ.getValue()).booleanValue()) {
            setLIZJ.remove("SearchIntermediateSuggestDataAbility");
            setLIZJ.add("SearchPoiIntermediateSuggestDataAbility");
        }
        if (((Boolean) SearchLifeIntermediateDecodeExperiment.LIZ.getValue()).booleanValue()) {
            setLIZJ.add("SearchIntermediateDecodeStandaloneAbility");
        }
        return setLIZJ;
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJIJJLI(SearchEnterParam searchEnterParam) {
        String intermediatePageParams;
        String str;
        LifeMallSearchSettings lifeMallSearchSettings = LifeMallSearchSettings.LIZ;
        if (lifeMallSearchSettings.LIZ(searchEnterParam) != null) {
            LifeMallConfig lifeMallConfigLIZ = lifeMallSearchSettings.LIZ(searchEnterParam);
            if (lifeMallConfigLIZ == null) {
                return false;
            }
            return lifeMallConfigLIZ.isShowGuess();
        }
        String enterSearchFrom = null;
        if (searchEnterParam != null) {
            enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        }
        if (!Intrinsics.areEqual(enterSearchFrom, "poi_page")) {
            return false;
        }
        if (searchEnterParam != null && (intermediatePageParams = searchEnterParam.getIntermediatePageParams()) != null && intermediatePageParams.length() != 0 && (str = (String) ((LinkedHashMap) C02JM.LIZ(intermediatePageParams)).get("poi_search_entry_ab_key")) != null && str.length() != 0 && !(!Intrinsics.areEqual("0", ((LinkedHashMap) C02JM.LIZ(str)).get("guess_search")))) {
            return false;
        }
        return true;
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
}
