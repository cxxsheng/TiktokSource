package X;

import com.bytedance.apm.ApmAgent;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1AHV, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AHV {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.Throwable r2, org.json.JSONObject r3) throws org.json.JSONException {
        /*
            java.lang.String r1 = java.lang.String.valueOf(r2)
            java.lang.String r0 = "error_msg"
            r3.put(r0, r1)
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.base.api.exceptions.ApiException
            r1 = 0
            if (r0 == 0) goto L57
            r0 = r2
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r0 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r0
            int r0 = r0.getErrorCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L19:
            if (r0 != 0) goto L31
        L1b:
            if (r2 == 0) goto L21
            java.lang.Throwable r1 = r2.getCause()
        L21:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.ApiException
            if (r0 == 0) goto L3b
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r1
            int r0 = r1.getErrorCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L2f:
            if (r0 == 0) goto L3a
        L31:
            int r1 = r0.intValue()
            java.lang.String r0 = "error_code"
            r3.put(r0, r1)
        L3a:
            return
        L3b:
            boolean r0 = r1 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L4a
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r1 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r1
            int r0 = r1.getStatusCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L2f
        L4a:
            boolean r0 = r1 instanceof com.bytedance.article.common.monitor.stack.HttpResponseException
            if (r0 == 0) goto L3a
            com.bytedance.article.common.monitor.stack.HttpResponseException r1 = (com.bytedance.article.common.monitor.stack.HttpResponseException) r1
            int r0 = r1.statusCode
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L2f
        L57:
            boolean r0 = r2 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L67
            r0 = r2
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r0 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r0
            int r0 = r0.getStatusCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L19
        L67:
            boolean r0 = r2 instanceof com.bytedance.article.common.monitor.stack.HttpResponseException
            if (r0 == 0) goto L1b
            r0 = r2
            com.bytedance.article.common.monitor.stack.HttpResponseException r0 = (com.bytedance.article.common.monitor.stack.HttpResponseException) r0
            int r0 = r0.statusCode
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1AHV.LIZ(java.lang.Throwable, org.json.JSONObject):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(C1ADO request, boolean z, String enterFrom) {
        String str;
        String string;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1AHU c1ahu = (C1AHU) request.LIZIZ;
        if (c1ahu != null) {
            C1ADX c1adx = request.LIZ;
            if (!(c1adx instanceof C1ADF)) {
                int i = C414450G6u.LIZ[c1adx.LIZ().ordinal()];
                int i2 = 1;
                if (i != 1) {
                    if (i == 2 && !(c1adx instanceof C1ADG)) {
                        str = "load_more";
                    } else {
                        return;
                    }
                } else {
                    str = "refresh";
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("request_type", str);
                jSONObject.put("is_code_refresh", !z ? 1 : 0);
                Integer num = c1ahu.LJII;
                if (num == null || (string = num.toString()) == null) {
                    string = "0";
                }
                jSONObject.put("tab_id", string);
                jSONObject.put("enter_from", enterFrom);
                jSONObject.put("is_inner", 0);
                JSONObject jSONObject2 = new JSONObject();
                if (c1adx instanceof C1ADJ) {
                    LIZ(((C1ADJ) c1adx).LIZIZ, jSONObject2);
                } else if (c1adx instanceof C1ADG) {
                    LIZ(new Throwable("empty"), jSONObject2);
                } else {
                    i2 = 0;
                }
                ApmAgent.monitorStatusAndEvent("learning_response_result", i2, jSONObject, null, jSONObject2);
            }
        }
    }
}
