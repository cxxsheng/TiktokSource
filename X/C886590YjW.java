package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.BusinessConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YjW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886590YjW {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ(InterfaceC886530YjQ cardContext) {
        Object obj;
        Object next;
        C898510Z6o c898510Z6oH;
        BusinessConfig businessConfig;
        GlobalDoodleConfig globalDoodleConfig;
        SearchEnterParam searchEnterParam;
        String groupId;
        Intrinsics.checkNotNullParameter(cardContext, "cardContext");
        JSONObject jSONObject = new JSONObject();
        try {
            String str = cardContext.LJJJIL().LJIIJ;
            String str2 = UGCMonitor.TYPE_VIDEO;
            if (!Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO)) {
                str2 = "general";
            }
            jSONObject.putOpt("search_type", str2);
            SearchResultParam searchResultParamLJJJZ = cardContext.LJJJZ();
            if (searchResultParamLJJJZ != null && (searchEnterParam = searchResultParamLJJJZ.getSearchEnterParam()) != null && (groupId = searchEnterParam.getGroupId()) != null) {
                jSONObject.putOpt("feed_id", groupId);
            }
            Iterator<T> it = cardContext.getModuleContext().LIZLLL.LIZIZ().iterator();
            while (true) {
                obj = null;
                if (it.hasNext()) {
                    next = it.next();
                    if (((IModule) next) instanceof InterfaceC887880Ylb) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof InterfaceC887880Ylb) {
                obj = next;
            }
            InterfaceC887880Ylb interfaceC887880Ylb = (InterfaceC887880Ylb) obj;
            if (interfaceC887880Ylb != null && (c898510Z6oH = interfaceC887880Ylb.h()) != null && (businessConfig = c898510Z6oH.c) != null && (globalDoodleConfig = businessConfig.getGlobalDoodleConfig()) != null) {
                Map<String, Object> ecomIntentMap = globalDoodleConfig.getEcomIntentMap();
                if (ecomIntentMap != null) {
                    JSONObject jSONObject2 = new JSONObject();
                    for (Map.Entry<String, Object> entry : ecomIntentMap.entrySet()) {
                        jSONObject2.putOpt(entry.getKey(), entry.getValue());
                    }
                    jSONObject.putOpt("ecom_intent_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
                String srpAlgoForWindVane = globalDoodleConfig.getSrpAlgoForWindVane();
                if (srpAlgoForWindVane != null) {
                    jSONObject.putOpt("srp_algo_for_wind_vane", srpAlgoForWindVane);
                    return jSONObject;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.car.pop24.ext2.PopularRecommendImageParam", "grep", "java/lang/Exception", ProfileManager.VERSION);
            SearchTool.LJIIL("SearchCommonCustomCrash", e);
        }
        return jSONObject;
    }
}
