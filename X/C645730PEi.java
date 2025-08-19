package X;

import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GetGameCPDetailPageNodeDataResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0PEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C645730PEi extends AbstractC667610Q0m<C645750PEk, GetGameCPDetailPageNodeDataResultModel> {
    public static JSONObject LJIIIIZZ(JSONObject jSONObject, Regex regex) {
        JSONObject jSONObjectLJIIIIZZ;
        if (jSONObject != null && jSONObject.length() != 0) {
            String strOptString = jSONObject.optString("id");
            Intrinsics.checkNotNull(strOptString);
            if (regex.matches(strOptString)) {
                return jSONObject;
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("children");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    if ((jSONArrayOptJSONArray.get(i) instanceof JSONObject) && (jSONObjectLJIIIIZZ = LJIIIIZZ((JSONObject) jSONArrayOptJSONArray.get(i), regex)) != null) {
                        return jSONObjectLJIIIIZZ;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.0PEj] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        JSONObject jSONObjectC;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C645750PEk params = (C645750PEk) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        ?? r3 = new Object() { // from class: X.0PEj

            @SerializedName("nodeDataList")
            public List<String> LIZ;

            @SerializedName("commonParams")
            public String LIZIZ;

            public final void LIZ(String str) {
                this.LIZIZ = str;
            }

            public final void LIZIZ(List<String> list) {
                this.LIZ = list;
            }
        };
        ArrayList arrayList = new ArrayList();
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        String strH = null;
        if (iGameCPService != null) {
            jSONObjectC = iGameCPService.C();
        } else {
            jSONObjectC = null;
        }
        List<String> listLIZ = params.LIZ();
        if (listLIZ != null) {
            Iterator<T> it = listLIZ.iterator();
            while (it.hasNext()) {
                try {
                    JSONObject jSONObjectLJIIIIZZ = LJIIIIZZ(jSONObjectC, new Regex((String) it.next()));
                    if (jSONObjectLJIIIIZZ == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJIIIIZZ)) == null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                    }
                    arrayList.add(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.get113", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[getNodeFromRegex] error ");
                    sb.append(th.getMessage());
                    sb.append('.');
                    C1EWE.LIZIZ(6, "GetGameCPDetailPageNodeDataMethod", StringBuilderCache.release(sb));
                }
            }
        }
        IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService2 != null) {
            strH = iGameCPService2.h();
        }
        r3.LIZ(strH);
        r3.LIZIZ(arrayList);
        GetGameCPDetailPageNodeDataResultModel getGameCPDetailPageNodeDataResultModel = new GetGameCPDetailPageNodeDataResultModel();
        getGameCPDetailPageNodeDataResultModel.LIZ(GetGameCPDetailPageNodeDataResultModel.Code.Success);
        getGameCPDetailPageNodeDataResultModel.LIZIZ(r3);
        finishWithResult(getGameCPDetailPageNodeDataResultModel);
    }
}
