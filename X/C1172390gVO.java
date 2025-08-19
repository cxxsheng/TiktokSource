package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchKeyDiffBlockKeySettings;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;
import org.json.JSONObject;

/* renamed from: X.0gVO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1172390gVO {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Map params, C0Z0P newRequestParamsWrapper) {
        int i;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(newRequestParamsWrapper, "newRequestParamsWrapper");
        C1172410gVQ c1172410gVQ = new C1172410gVQ();
        Set setUnion = CollectionsKt___CollectionsKt.union(params.keySet(), newRequestParamsWrapper.LIZIZ.keySet());
        ArrayList arrayList = new ArrayList();
        Iterator it = setUnion.iterator();
        while (true) {
            i = 1;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str = (String) next;
            String[] strArr = SearchKeyDiffBlockKeySettings.LIZ;
            if (str != null && str.length() != 0) {
                Lazy lazy = SearchKeyDiffBlockKeySettings.LIZIZ;
                if (((List) lazy.getValue()).isEmpty() || (true ^ ((List) lazy.getValue()).contains(str))) {
                }
            }
            arrayList.add(next);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            try {
                c1172410gVQ.LIZIZ(str2, (String) params.get(str2), newRequestParamsWrapper.LIZIZ.get(str2));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ne.par5.sea428", "difandr", "java/lang/Exception", ProfileManager.VERSION);
                CachalotALog.LIZJ("RefactorDiffReporter", "diffStrError", e);
            }
        }
        C1172270gVC c1172270gVCLIZ = c1172410gVQ.LIZ();
        if (!c1172270gVCLIZ.LIZ.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger", newRequestParamsWrapper.LIZ.LIZ.toString());
            jSONObject.put("request_type", String.valueOf(newRequestParamsWrapper.LIZ.LJII));
            jSONObject.put("tab_type", newRequestParamsWrapper.LIZIZ.get("nice_search_type"));
            jSONObject.put("keyword", newRequestParamsWrapper.LIZIZ.get("keyword"));
            jSONObject.put("search_source", newRequestParamsWrapper.LIZIZ.get("search_source"));
            jSONObject.put("time_cost", c1172270gVCLIZ.LIZIZ);
            Iterator<Map.Entry<String, Pair<String, String>>> it3 = c1172270gVCLIZ.LIZ.entrySet().iterator();
            do {
                if (it3.hasNext()) {
                    Map.Entry<String, Pair<String, String>> next2 = it3.next();
                    jSONObject.put("diff_key_" + i, next2.getKey());
                    jSONObject.put("diff_left_value_" + i, StringsKt___StringsKt.take(next2.getValue().getFirst(), 100));
                    jSONObject.put("diff_right_value_" + i, StringsKt___StringsKt.take(next2.getValue().getSecond(), 100));
                    CachalotALog.LJ("RefactorDiffReporter", "diff_key_" + i + ": " + next2.getKey() + " , diff_value_" + i + ": " + next2.getValue());
                }
                i++;
            } while (i < 6);
            CachalotALog.LJ("RefactorDiffReporter", "search_params_diff: " + jSONObject);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_params_refactor_diff", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorDiffReporter", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorDiffReporter", "diffAndReport", "(Ljava/util/Map;Lcom/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/page/module/net/NewRequestParamsWrapper;)V", "0");
        }
    }
}
