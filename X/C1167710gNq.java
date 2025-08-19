package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarConfig;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBarStyleExperiment;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchButtonConfig;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0gNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1167710gNq {
    public static final List<String> LIZ;
    public static final int LIZIZ;
    public static final int LIZJ;
    public static final Map<String, SearchBarStyleExperiment.Config> LIZLLL;

    public static SearchBarStyleExperiment.Config LJI() {
        return (SearchBarStyleExperiment.Config) ((LinkedHashMap) LIZLLL).get("mid");
    }

    public static SearchBarStyleExperiment.Config LJII() {
        return (SearchBarStyleExperiment.Config) ((LinkedHashMap) LIZLLL).get("result");
    }

    public static SearchBarStyleExperiment.Config LJIIIZ() {
        return (SearchBarStyleExperiment.Config) ((LinkedHashMap) LIZLLL).get("sug");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    public static int LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 0;
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Integer] */
    public static int LIZIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = 40;
        }
        return ((Number) callScope.getCallResult().value).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v28, types: [T, kotlin.Unit] */
    static {
        Set<Map.Entry> setEntrySet;
        C1167710gNq c1167710gNq = new C1167710gNq();
        List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"mid", "sug", "result"});
        LIZ = listListOf;
        LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF");
        LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823");
        C546101xo.LIZIZ(c1167710gNq.hashCode(), "search_bar_config_map_build");
        LinkedHashMap linkedHashMap = new LinkedHashMap(3);
        try {
            if (((Map) SearchBarStyleExperiment.LIZ.getValue()) == null) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Unit.INSTANCE;
                }
            } else {
                for (String str : listListOf) {
                    Map map = (Map) SearchBarStyleExperiment.LIZ.getValue();
                    if (map == null || ((Map) map.get(str)) == null) {
                        linkedHashMap.put("mid", new SearchBarStyleExperiment.Config(true, new SearchBarConfig(LIZ(), LIZIZ(), true, true, false, true), new SearchButtonConfig(true, -1, -1, "#00FFFFFF", "#00FFFFFF", 0, 15, "#FF161823", "#E5FFFFFF")));
                        linkedHashMap.put("sug", new SearchBarStyleExperiment.Config(true, new SearchBarConfig(LIZ(), LIZIZ(), true, false, true, true), new SearchButtonConfig(true, -1, -1, "#00FFFFFF", "#00FFFFFF", 0, 15, "#FF161823", "#E5FFFFFF")));
                        linkedHashMap.put("result", new SearchBarStyleExperiment.Config(true, new SearchBarConfig(LIZ(), LIZIZ(), true, false, true, true), new SearchButtonConfig(true, -1, -1, "#00FFFFFF", "#00FFFFFF", 0, 15, "#FF161823", "#E5FFFFFF")));
                        break;
                    }
                }
                Gson gson = GsonUtil.getGson();
                Map map2 = (Map) SearchBarStyleExperiment.LIZ.getValue();
                if (map2 != null && (setEntrySet = map2.entrySet()) != null) {
                    for (Map.Entry entry : setEntrySet) {
                        linkedHashMap.put(entry.getKey(), (SearchBarStyleExperiment.Config) gson.fromJson(gson.toJson(entry.getValue()), SearchBarStyleExperiment.Config.class));
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.sea88", "buconma", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchBarStyleConfig", "SearchBarStyleConfig build config error", e);
        }
        C546101xo.LIZ(c1167710gNq.hashCode(), "search_bar_config_map_build");
        LIZLLL = linkedHashMap;
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @JvmStatic
    public static final boolean LIZJ(FragmentActivity fragmentActivity) {
        try {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (((Map) SearchBarStyleExperiment.LIZ.getValue()) == null) {
                    return false;
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            EcommerceService.LIZ.getClass();
            EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
            if (ecommerceServiceLIZIZ == null) {
                return false;
            }
            if (ecommerceServiceLIZIZ.LJJIIZ(fragmentActivity)) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.sea88", "ena", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchBarStyleConfig", "SearchBarStyleConfig enable error", e);
            return false;
        }
    }

    @JvmStatic
    public static final SearchBarStyleExperiment.Config LJFF(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            SearchIntermediateViewModel.Companion.getClass();
            Integer value = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity).yl1().getValue();
            if (value != null) {
                if (value.intValue() == 1) {
                    return LJI();
                }
                if (value.intValue() != 2 && value.intValue() != 3) {
                    if (value.intValue() == 0) {
                        return LJII();
                    }
                } else {
                    return LJIIIZ();
                }
            }
            return LJI();
        }
        return null;
    }

    public static int LJIIJ(String str, int i) {
        try {
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ab.ex.sea88", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            C1181120gjT.LIZJ("SearchBarStyleConfig", "parseColor fail", e);
        }
        return i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, android.graphics.drawable.Drawable] */
    public static Drawable LIZLLL(Context context, SearchBarConfig searchBarConfig, boolean z) {
        int i;
        Integer numValueOf;
        SearchBarStyleExperiment.Config configLJFF;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        if (z) {
            i = 3;
        } else {
            i = 0;
        }
        if ((searchBarConfig == null && ((configLJFF = LJFF((FragmentActivity) context)) == null || (searchBarConfig = configLJFF.getSearchBarConfig()) == null)) || (numValueOf = Integer.valueOf(searchBarConfig.getBgRes())) == null) {
            return null;
        }
        if (numValueOf.intValue() == 0) {
            return C1166390gLi.LIZJ(context, R.drawable.__res_0x7f085441, R.color.BGInput, i);
        }
        if (numValueOf.intValue() != 1) {
            return null;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = C1166390gLi.LIZJ(context, R.drawable.__res_0x7f085442, R.color.TextPrimary, i);
        }
        return (Drawable) callScope.getCallResult().value;
    }

    public static C04AS LJIIIIZZ(Context context, SearchButtonConfig searchButtonConfig, boolean z, int i) {
        int iLJIIJ;
        SearchBarStyleExperiment.Config configLJFF;
        if ((i & 2) != 0) {
            searchButtonConfig = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zIsNightMode = TiktokSkinHelper.isNightMode();
        if (z) {
            if (!zIsNightMode) {
                zIsNightMode = true;
            } else {
                zIsNightMode = false;
            }
        }
        if (!(context instanceof FragmentActivity)) {
            return null;
        }
        if (searchButtonConfig == null && ((configLJFF = LJFF((FragmentActivity) context)) == null || (searchButtonConfig = configLJFF.getSearchButtonConfig()) == null)) {
            return null;
        }
        if (zIsNightMode) {
            iLJIIJ = LJIIJ(searchButtonConfig.getBgColorDark(), 0);
        } else {
            iLJIIJ = LJIIJ(searchButtonConfig.getBgColorLight(), 0);
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, searchButtonConfig.getBgRadius(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C1167730gNs c1167730gNs = new C1167730gNs();
        c1167730gNs.LJII = 0;
        c1167730gNs.LJFF[0] = iLJIIJ;
        c1167730gNs.LIZ = iRoundToInt;
        c1167730gNs.LIZIZ = 0;
        c1167730gNs.LIZJ = 0;
        c1167730gNs.LIZLLL = 0;
        c1167730gNs.LJ = 0;
        return c1167730gNs.LIZ();
    }
}
