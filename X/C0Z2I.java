package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Z2I, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z2I {
    public static final /* synthetic */ int LIZJ = 0;
    public final Function2<RequestType, ResponseType, String> LIZ;
    public boolean LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0Z2I(Function2<? super RequestType, ? super ResponseType, String> getRequestPath) {
        Intrinsics.checkNotNullParameter(getRequestPath, "getRequestPath");
        this.LIZ = getRequestPath;
        this.LIZIZ = true;
    }

    public final void LIZJ(C0Z2J data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", data.LJIIL);
            jSONObject.put("search_error_code", data.LJIIIIZZ);
            jSONObject.put("search_error_msg", data.LJIIIZ);
            jSONObject.put("search_nil_type", data.LJIIJ);
            jSONObject.put("search_nil_item", data.LJIIJJI);
            if (this.LIZIZ) {
                this.LIZIZ = false;
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject.put("is_first_search", str);
            jSONObject.put("impr_id", data.LIZ);
            jSONObject.put("api_request_trigger_type", data.LIZIZ);
            jSONObject.put("search_id", data.LIZJ);
            jSONObject.put("search_keyword", data.LIZLLL);
            jSONObject.put("search_type", data.LJ);
            jSONObject.put("search_cursor", data.LJFF);
            jSONObject.put("request_path", data.LJI);
            jSONObject.put("traffic_identification", data.LJII);
            ExtKt.merge(jSONObject, data.LJIILIIL, false);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("search_network_monitor", jSONObject, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.SearchNetworkMonitor", "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl.SearchNetworkMonitor", "post", "(Lcom/ss/android/ugc/aweme/discover/ui/feedcontainer/modules/page/module/impl/SearchNetworkMonitor$NetworkData;)V", "0");
            ApmAgent.monitorEvent("search_network_monitor", jSONObject, null, null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.im.sea452", "po", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LIZ(C0Z15 dataFetchStatus, C0Z2H searchPageConfig, JSONObject jSONObject) {
        Object obj;
        String str;
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(dataFetchStatus, "dataFetchStatus");
        Intrinsics.checkNotNullParameter(searchPageConfig, "searchPageConfig");
        String str4 = searchPageConfig.LIZLLL;
        if (!C3303019u.LIZ(str4)) {
            return;
        }
        Map<String, Object> map = dataFetchStatus.LJ;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("keyword");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Map<String, Object> map2 = dataFetchStatus.LJ;
        if (map2 != null) {
            obj2 = map2.get("cursor");
        }
        if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
            str2 = "0";
        }
        Throwable th = dataFetchStatus.LJI;
        RequestType requestType = dataFetchStatus.LIZ;
        String strInvoke = this.LIZ.invoke(requestType, dataFetchStatus.LIZIZ);
        if (dataFetchStatus.LIZLLL) {
            str3 = "prefetch_search";
        } else if (requestType == RequestType.LOAD_MORE) {
            str3 = "loadmore_search";
        } else {
            RequestType requestType2 = RequestType.REFRESH;
            str3 = "normal_search";
        }
        LIZJ(new C0Z2J(null, str3, null, str, str4, str2, strInvoke, null, String.valueOf(-2), String.valueOf(th), null, null, "error", jSONObject));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r20, X.C898510Z6o r21, X.C0Z15 r22, X.C0Z2H r23, org.json.JSONObject r24) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Z2I.LIZIZ(java.util.Map, X.0Z6o, X.0Z15, X.0Z2H, org.json.JSONObject):void");
    }
}
