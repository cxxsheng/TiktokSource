package com.benchmark.port.nativePort;

import X.C1784050wPw;
import X.C1787380wVJ;
import X.C1791950wcg;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ApplogUtilsInvoker {
    public static native void nativeInit();

    public static void Init() {
        if (C1787380wVJ.LIZJ) {
            nativeInit();
        }
    }

    static {
        C1787380wVJ.LIZ();
        if (!C1787380wVJ.LIZJ) {
            C1787380wVJ.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0028 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean isInSampleList(java.lang.String r3) {
        /*
            r3.getClass()
            int r0 = r3.hashCode()
            r2 = 1
            r1 = 0
            switch(r0) {
                case -1204796109: goto L1f;
                case 1066706310: goto L16;
                case 1600846586: goto Ld;
                default: goto Lc;
            }
        Lc:
            return r1
        Ld:
            java.lang.String r0 = "bytebench_strategy_request"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L28
            return r1
        L16:
            java.lang.String r0 = "bytebench_collection_report_task"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L28
            return r1
        L1f:
            java.lang.String r0 = "bytebench_strategy_get_operation_result"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L28
            return r1
        L28:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.benchmark.port.nativePort.ApplogUtilsInvoker.isInSampleList(java.lang.String):boolean");
    }

    public static void onNativeCallback_onAppLogJson(String str, String str2) {
        JSONObject jSONObject;
        isInSampleList(str);
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            jSONObject = null;
        }
        C1784050wPw.LIZ("ByteBench AppLogCenternot json");
        C1791950wcg.onEvent(str, jSONObject);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Event:");
        sb.append(str);
        sb.append(",json: ");
        sb.append(str2);
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("ApplogUtilsInvoker");
    }
}
