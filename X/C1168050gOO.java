package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.ICrossDeviceSearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryHelper;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.settings.IntermediateSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsHistory;
import com.ss.android.ugc.aweme.discover.settings.SearchIntermediateContainerSettingsMain;
import com.ss.android.ugc.aweme.discover.ui.SearchResultFragment;
import com.ss.android.ugc.aweme.discover.ui.intermediate.ContainerIntermediateFragment;
import com.ss.android.ugc.aweme.search.abtest.experiment.CrossDeviceSearchHistoryNumExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchInputBarAiConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediateContextFreePreloadExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchIntermediateFeedDataOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLiveStatusTouchPrefetch;
import com.ss.android.ugc.aweme.search.abtest.experiment.VoiceSearchExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIntermediateAnnieXBasicAbilityBlockList;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.entrance.api.SearchEntranceService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gOO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168050gOO implements InterfaceC1168100gOT {
    public static final C1168050gOO LIZ = new C1168050gOO();

    @Override // X.InterfaceC1168100gOT, X.InterfaceC1168110gOU
    public final boolean LIZIZ(SearchEnterParam searchEnterParam) {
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
    public final String LJIJI() {
        return "feed";
    }

    @Override // X.InterfaceC1168100gOT
    public final void LJIJJ() {
    }

    @Override // X.InterfaceC1168100gOT
    public final boolean LJIJJLI(SearchEnterParam searchEnterParam) {
        return true;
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
    public final IntermediateSettingsHistory LJIIIZ() {
        return SearchIntermediateContainerSettingsHistory.LIZJ;
    }

    @Override // X.InterfaceC1168100gOT
    public final InterfaceC1169700gR3 LJJIIZ() {
        return C1193220h2z.LIZ;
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
    public final FeedModel LJIL() {
        return SearchIntermediateContainerSettingsMain.LIZ();
    }

    @Override // X.InterfaceC1168100gOT
    public final SearchResultFragment LJJIIJZLJL() {
        return new SearchResultFragment();
    }

    @Override // X.InterfaceC1168100gOT
    public final Fragment getContainerFragment() {
        return new ContainerIntermediateFragment();
    }

    @Override // X.InterfaceC1168100gOT
    public final InterfaceC1168590gPG LJIIZILJ() {
        Lazy lazy = SearchIntermediateFeedDataOpt.LIZ;
        if (((Boolean) SearchIntermediateFeedDataOpt.LIZ.getValue()).booleanValue()) {
            return C1168530gPA.LIZ;
        }
        return new InterfaceC1168590gPG() { // from class: X.0gP9
            @Override // X.InterfaceC1168590gPG
            public final TemplateData LJ(SearchEnterParam enterParam) {
                IntermediateSettingsHistory intermediateSettingsHistoryLJIIIZ;
                Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.beginSection(0L, "qqq#generalGetTemplateData");
                }
                try {
                    InterfaceC1168100gOT interfaceC1168100gOTLIZIZ = C1168060gOP.LIZIZ(enterParam);
                    TemplateData templateDataEmpty = TemplateData.empty();
                    Intrinsics.checkNotNullExpressionValue(templateDataEmpty, "empty(...)");
                    ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(enterParam);
                    if ((iSearchHistoryManagerLJ instanceof ICrossDeviceSearchHistoryManager) && (intermediateSettingsHistoryLJIIIZ = interfaceC1168100gOTLIZIZ.LJIIIZ()) != null) {
                        List<String> listLIZ = intermediateSettingsHistoryLJIIIZ.LIZ();
                        if (listLIZ == null) {
                            listLIZ = new ArrayList<>();
                        }
                        SearchHistoryHelper.LIZLLL((ICrossDeviceSearchHistoryManager) iSearchHistoryManagerLJ, listLIZ, CrossDeviceSearchHistoryNumExperiment.LIZ(), templateDataEmpty);
                    }
                    return templateDataEmpty;
                } finally {
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "qqq#generalGetTemplateData");
                    }
                }
            }

            @Override // X.InterfaceC1168590gPG
            public final Map<String, Object> LIZLLL(SearchEnterParam enterParam) {
                Object obj;
                Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.beginSection(0L, "qqq#generalGetGlobalProps");
                }
                try {
                    FeedModel feedModelLJIL = C1168060gOP.LIZIZ(enterParam).LJIL();
                    Map<String, Object> mutableMap = MapsKt__MapsKt.toMutableMap(JsonExtKt.toMap(LJFF(enterParam)));
                    mutableMap.put("settings", C1168500gP7.LIZLLL(feedModelLJIL));
                    mutableMap.put("isAnnieX", 1);
                    mutableMap.put("use_native_performance", 1);
                    mutableMap.put("deep_think", Integer.valueOf(SearchInputBarAiConfig.LIZ().getEnable() ? 1 : 0));
                    boolean zIsEnable = SearchEntranceService.INSTANCE.getSearchC2VariableCollector().isEnable();
                    String str = ProfileManager.VERSION;
                    if (!zIsEnable) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    mutableMap.put("enable_new_dc_sar", obj);
                    if (!SearchLiveStatusTouchPrefetch.LIZ()) {
                        str = "0";
                    }
                    mutableMap.put("search_history_enable_frequent", str);
                    return mutableMap;
                } finally {
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "qqq#generalGetGlobalProps");
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:101:0x02a1  */
            /* JADX WARN: Removed duplicated region for block: B:116:0x02cf  */
            /* JADX WARN: Removed duplicated region for block: B:119:0x02e2  */
            /* JADX WARN: Removed duplicated region for block: B:123:0x02f5  */
            /* JADX WARN: Removed duplicated region for block: B:132:0x0338  */
            /* JADX WARN: Removed duplicated region for block: B:133:0x033b  */
            /* JADX WARN: Removed duplicated region for block: B:134:0x033e  */
            /* JADX WARN: Removed duplicated region for block: B:140:0x0361  */
            /* JADX WARN: Removed duplicated region for block: B:143:0x036a  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x0378  */
            /* JADX WARN: Removed duplicated region for block: B:149:0x0383  */
            /* JADX WARN: Removed duplicated region for block: B:154:0x0344 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Type inference failed for: r0v103, types: [T, kotlin.Unit] */
            /* JADX WARN: Type inference failed for: r0v38, types: [T, org.json.JSONObject] */
            @kotlin.Deprecated(message = "不再添加新字段，新字段根据是否会变化，放到 getGlobalProps 或者 getTemplateData 中")
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final org.json.JSONObject LJFF(com.ss.android.ugc.aweme.search.model.SearchEnterParam r27) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 901
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1168520gP9.LJFF(com.ss.android.ugc.aweme.search.model.SearchEnterParam):org.json.JSONObject");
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
    public final C896070Yyo LJFF() {
        return new C896070Yyo(true, !((Boolean) r1.getValue()).booleanValue(), SearchIntermediateAnnieXBasicAbilityBlockList.LIZ(), true, ((Boolean) SearchIntermediateContextFreePreloadExperiment.LIZ.getValue()).booleanValue(), 32);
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
        setLIZJ.add("SearchIntermediateDataPrefetchAbility");
        VoiceSearchExperiment.Config config = VoiceSearchExperiment.LIZ;
        if (config != null && config.enableMidFullPageEntrance(context)) {
            setLIZJ.add("SearchIntermediateScrollAbility");
        }
        setLIZJ.add("SearchIntermediateDecodeStandaloneAbility");
        if (SearchLiveStatusTouchPrefetch.LIZ()) {
            setLIZJ.add("SearchIntermediateLiveStatusPrefetchAbility");
        }
        return setLIZJ;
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
