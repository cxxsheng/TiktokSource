package X;

import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_STATUS;
import com.bytedance.ies.android.loki_base.dev.model.METHOD_TYPE;
import com.lynx.react.bridge.ReadableMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pX1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519360pX1 {
    public static final void LIZ(LokiComponentContextHolder mark, String funcName, Map<String, Object> extra) {
        Intrinsics.checkNotNullParameter(mark, "$this$mark");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C1519230pWo.LIZ(16, "bridge_process", funcName, mark.LJ.LJI(), null, extra);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZLLL(LokiComponentContextHolder sendLog, String func, boolean z, long j, int i, String str) {
        final C1519380pX3 c1519380pX3;
        Intrinsics.checkNotNullParameter(sendLog, "$this$sendLog");
        Intrinsics.checkNotNullParameter(func, "func");
        C1519400pX5 c1519400pX5 = sendLog.LIZ;
        if (c1519400pX5 == null || (c1519380pX3 = (C1519380pX3) c1519400pX5.LIZ(C1519380pX3.class)) == null) {
            c1519380pX3 = new C1519380pX3();
            C1519400pX5 c1519400pX52 = sendLog.LIZ;
            if (c1519400pX52 != null) {
                InterfaceC1519390pX4 interfaceC1519390pX4 = new InterfaceC1519390pX4<T>(c1519380pX3) { // from class: X.0pX2
                    public T LIZ;

                    @Override // X.InterfaceC1519390pX4
                    public final void release() {
                        this.LIZ = null;
                    }

                    @Override // X.InterfaceC1519390pX4
                    public final T provideInstance() {
                        return this.LIZ;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        this.LIZ = c1519380pX3;
                    }
                };
                InterfaceC1519390pX4 interfaceC1519390pX42 = (InterfaceC1519390pX4) ((LinkedHashMap) c1519400pX52.LIZ).get(C1519380pX3.class);
                if (interfaceC1519390pX42 != null && interfaceC1519390pX42 != interfaceC1519390pX4) {
                    interfaceC1519390pX42.release();
                }
                c1519400pX52.LIZ.put(C1519380pX3.class, interfaceC1519390pX4);
            }
        }
        if (!c1519380pX3.LIZIZ.containsKey(func)) {
            c1519380pX3.LIZIZ.put(func, c1519380pX3.LIZ);
            C1553790qQY c1553790qQYLIZLLL = sendLog.LJ.LIZLLL();
            if (c1553790qQYLIZLLL != null) {
                String componentId = sendLog.LJFF.getComponentId();
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                Intrinsics.checkNotNullParameter(componentId, "componentId");
                C1519420pX7 c1519420pX7 = new C1519420pX7("loki_call_jsb", c1553790qQYLIZLLL.LIZJ);
                c1519420pX7.LIZIZ(c1553790qQYLIZLLL.LIZIZ);
                c1519420pX7.LIZ(Long.valueOf(jCurrentTimeMillis), "duration");
                c1519420pX7.LIZ(func, "method");
                c1519420pX7.LIZ(Integer.valueOf(z ? 1 : 0), "exist");
                c1519420pX7.LIZ(Integer.valueOf(i), "result");
                if (str == null) {
                    str = "";
                }
                c1519420pX7.LIZ(str, "fail_reason");
                c1519420pX7.LIZ(componentId, "component_id");
                c1519420pX7.LIZJ();
            }
        }
    }

    public static final void LIZIZ(LokiComponentContextHolder recordMethodInvoke, long j, String threadName, String func, ReadableMap params, JSONObject methodReturn, METHOD_STATUS status) {
        Intrinsics.checkNotNullParameter(recordMethodInvoke, "$this$recordMethodInvoke");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(methodReturn, "methodReturn");
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC1519220pWn interfaceC1519220pWn = recordMethodInvoke.LIZLLL;
        if (interfaceC1519220pWn != null) {
            METHOD_TYPE method_type = METHOD_TYPE.CALL;
            C1516610pSa.LIZ.getClass();
            JSONObject jSONObjectLIZLLL = C1516610pSa.LIZLLL(params);
            JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = jSONObjectLIZLLL;
            }
            new C1519150pWg(method_type, j, threadName, func, jSONObjectOptJSONObject, methodReturn, status, System.currentTimeMillis() - j);
            interfaceC1519220pWn.LIZ();
        }
    }

    public static final void LIZJ(LokiComponentContextHolder recordMethodInvoke, long j, String threadName, String func, JSONObject params, JSONObject methodReturn, METHOD_STATUS status) {
        Intrinsics.checkNotNullParameter(recordMethodInvoke, "$this$recordMethodInvoke");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        Intrinsics.checkNotNullParameter(func, "func");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(methodReturn, "methodReturn");
        Intrinsics.checkNotNullParameter(status, "status");
        InterfaceC1519220pWn interfaceC1519220pWn = recordMethodInvoke.LIZLLL;
        if (interfaceC1519220pWn != null) {
            METHOD_TYPE method_type = METHOD_TYPE.CALL;
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = params;
            }
            new C1519150pWg(method_type, j, threadName, func, jSONObjectOptJSONObject, methodReturn, status, System.currentTimeMillis() - j);
            interfaceC1519220pWn.LIZ();
        }
    }
}
