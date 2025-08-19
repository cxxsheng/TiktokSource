package X;

import com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0oM7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1474160oM7 {
    public final InterfaceC1474210oMC LIZ;

    public C1474160oM7(InterfaceC1474210oMC callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
    }

    public final void LIZJ(JSONObject jSONObject) {
        InterfaceC1474210oMC interfaceC1474210oMC = this.LIZ;
        C1474190oMA c1474190oMA = new C1474190oMA(OpenApiErrorInfo.SUCCESS.getErrorCode());
        c1474190oMA.LIZJ = jSONObject;
        interfaceC1474210oMC.LIZIZ(c1474190oMA.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.Throwable r8) {
        /*
            r7 = this;
            X.0oMC r5 = r7.LIZ
            boolean r0 = r8 instanceof com.bytedance.android.live.core.network.CustomApiServerException
            r6 = 0
            if (r0 == 0) goto L4e
            com.bytedance.android.live.base.exception.ApiServerException r8 = (com.bytedance.android.live.base.exception.ApiServerException) r8
            java.lang.String r0 = "error"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r1 = r8.getExtra()
            if (r1 == 0) goto L6c
            int r0 = r1.length()
            if (r0 <= 0) goto L6c
            com.google.gson.JsonParser r0 = X.C0E5W.LIZLLL     // Catch: java.lang.Exception -> L60
            com.google.gson.JsonElement r0 = r0.parse(r1)     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L6c
            com.google.gson.JsonObject r2 = r0.getAsJsonObject()     // Catch: java.lang.Exception -> L60
            if (r2 == 0) goto L6c
            com.google.gson.Gson r1 = com.bytedance.android.live.GsonHelper.get()     // Catch: java.lang.Exception -> L60
            java.lang.Class<com.bytedance.android.live.openplatform.impl.base.api.response.OpenPlatformRespExtra> r0 = com.bytedance.android.live.openplatform.impl.base.api.response.OpenPlatformRespExtra.class
            java.lang.Object r0 = r1.fromJson(r2, r0)     // Catch: java.lang.Exception -> L60
            com.bytedance.android.live.openplatform.impl.base.api.response.OpenPlatformRespExtra r0 = (com.bytedance.android.live.openplatform.impl.base.api.response.OpenPlatformRespExtra) r0     // Catch: java.lang.Exception -> L60
            if (r0 == 0) goto L47
            int r1 = r0.errorCode     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = r0.errorMsg     // Catch: java.lang.Exception -> L60
            if (r0 != 0) goto L42
        L3c:
            com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo.INTERNAL_ERROR     // Catch: java.lang.Exception -> L60
            java.lang.String r0 = r0.getErrorMsg()     // Catch: java.lang.Exception -> L60
        L42:
            X.0oMA r0 = X.C1474200oMB.LIZ(r1, r0, r6)     // Catch: java.lang.Exception -> L60
            goto L72
        L47:
            com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo.INTERNAL_ERROR     // Catch: java.lang.Exception -> L60
            int r1 = r0.getErrorCode()     // Catch: java.lang.Exception -> L60
            goto L3c
        L4e:
            boolean r0 = r8 instanceof com.bytedance.android.live.base.model.exception.NetworkErrorException
            if (r0 == 0) goto L59
            com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo.NETWORK_ERROR
            X.0oMA r0 = X.C1474200oMB.LIZIZ(r0, r6)
            goto L72
        L59:
            com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo.INTERNAL_ERROR
            X.0oMA r0 = X.C1474200oMB.LIZIZ(r0, r6)
            goto L72
        L60:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.o.im.ba.ope9.ope128"
            java.lang.String r2 = "cusapiser1fa"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L6c:
            com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo r0 = com.bytedance.android.live.openplatform.impl.base.openapi.OpenApiErrorInfo.INTERNAL_ERROR
            X.0oMA r0 = X.C1474200oMB.LIZIZ(r0, r6)
        L72:
            X.0oET r0 = r0.LIZ()
            r5.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1474160oM7.LIZ(java.lang.Throwable):void");
    }

    public static void LIZIZ(C1474160oM7 c1474160oM7, OpenApiErrorInfo errorInfo) {
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        c1474160oM7.LIZ.LIZ(C1474200oMB.LIZIZ(errorInfo, null).LIZ());
    }
}
