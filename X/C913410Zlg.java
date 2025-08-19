package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Zlg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913410Zlg {
    public static final /* synthetic */ int LIZ = 0;

    public static C913420Zlh LIZJ(int i) {
        List<? extends C2284211EMe> list;
        C926850a7M c926850a7MLIZ = C302960BnP.LIZ();
        C2284211EMe c2284211EMe = null;
        if (c926850a7MLIZ != null && (list = c926850a7MLIZ.d) != null && list.size() > i && i >= 0) {
            c2284211EMe = list.get(i);
        }
        return new C913420Zlh(i, c2284211EMe);
    }

    public static void LIZ(Object obj, String tag, String methodName, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("methodName", methodName);
        jSONObject.put("msg", msg);
        jSONObject.put("object_id", obj.hashCode());
        if (obj instanceof C0ZTI) {
            jSONObject.put("tab_info", ((C0ZTI) obj).getLogInfo());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_multi_tab_");
        sb.append(tag);
        C1EWD.LIZJ(4, StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public static void LIZIZ(Object obj, String tag, String methodName, String msg) throws JSONException {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(obj, "obj");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("methodName", methodName);
        jSONObject.put("msg", msg);
        jSONObject.put("object_id", obj.hashCode());
        jSONObject.put("trace", new Throwable());
        if (obj instanceof C0ZTI) {
            jSONObject.put("tab_info", ((C0ZTI) obj).getLogInfo());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttlive_multi_tab_");
        sb.append(tag);
        C1EWD.LIZJ(6, StringBuilderCache.release(sb), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }
}
