package X;

import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19rW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21712719rW implements InterfaceC1349820l7Z {
    public final String LIZ;

    public C21712719rW(String module) {
        Intrinsics.checkNotNullParameter(module, "module");
        this.LIZ = module;
    }

    public final void LIZJ(String event, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(4, event, jSONObject);
    }

    public final void LIZLLL(String event, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(5, event, jSONObject);
    }

    @Override // X.InterfaceC1349820l7Z
    public final void d(String event, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZ(3, event, jSONObject);
    }

    public final void LIZIZ(String event, JSONObject jSONObject, Throwable th) {
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (jSONObject == null) {
            jSONObject2 = new JSONObject();
        } else {
            jSONObject2 = jSONObject;
        }
        if (th != null) {
            StringWriter stringWriter = new StringWriter(256);
            PrintWriter printWriter = new PrintWriter((Writer) stringWriter, false);
            th.printStackTrace(printWriter);
            printWriter.flush();
            String string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            jSONObject2.put("stack_trace", string);
        }
        LIZ(6, event, jSONObject);
    }

    public final void LIZ(int i, String str, JSONObject jSONObject) throws JSONException {
        Iterator<String> itKeys;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("module", this.LIZ);
        jSONObject2.put("event", str);
        if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        CrashlyticsWrapper.log(i, "aweme_dsp_log", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (i >= 4) {
            ApmAgent.monitorCommonLog("aweme_dsp_log", jSONObject2);
        }
    }
}
