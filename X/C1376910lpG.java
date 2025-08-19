package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.face2face.group.api.ApiBaseLogResponse;
import com.ss.android.ugc.aweme.location.LocationException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376910lpG {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(C1376920lpH c1376920lpH) {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("url_type", c1376920lpH.LIZ);
        eventMapBuilder.appendParam("type", c1376920lpH.LIZIZ);
        eventMapBuilder.appendParam("error_code", c1376920lpH.LIZJ);
        String str = c1376920lpH.LIZLLL;
        if (str != null && str.length() != 0) {
            eventMapBuilder.appendParam("logid", c1376920lpH.LIZLLL);
        }
        String str2 = c1376920lpH.LJ;
        if (str2 != null && str2.length() != 0 && C00F7.LIZ) {
            eventMapBuilder.appendParam("msg", c1376920lpH.LJ);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_request_error_info", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fRequestMonitor", "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fRequestMonitor", "postMob", "(Lcom/ss/android/ugc/aweme/im/face2face/group/tools/F2fRequestErrorInfo;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.lang.String r4, java.lang.Throwable r5) {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = X.C226800nP.LIZ
            if (r0 != 0) goto La
            return
        La:
            if (r5 != 0) goto Ld
            return
        Ld:
            X.0lpH r3 = new X.0lpH
            r3.<init>(r4)
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            java.lang.String r4 = "server"
            if (r0 == 0) goto L5c
            r3.LIZIZ = r4
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r5 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r5
            int r0 = r5.getErrorCode()
            r3.LIZJ = r0
            java.lang.Object r1 = r5.getRawResponse()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.im.face2face.group.api.ApiBaseLogResponse
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.im.face2face.group.api.ApiBaseLogResponse r1 = (com.ss.android.ugc.aweme.im.face2face.group.api.ApiBaseLogResponse) r1
            java.lang.String r0 = r1.LJJLIIIJLJLI()
            r3.LIZLLL = r0
        L32:
            LJ(r3)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onError "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "msg"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            return
        L4b:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.BaseResponse
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.base.api.BaseResponse r1 = (com.ss.android.ugc.aweme.base.api.BaseResponse) r1
            com.ss.android.ugc.aweme.base.api.BaseResponse$ServerTimeExtra r0 = r1.extra
            if (r0 == 0) goto L5a
            java.lang.String r0 = r0.logid
        L57:
            r3.LIZLLL = r0
            goto L32
        L5a:
            r0 = 0
            goto L57
        L5c:
            boolean r0 = r5 instanceof com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException
            r1 = 1
            if (r0 != 0) goto L84
            boolean r0 = r5 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L6e
            r0 = r5
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r0 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r0
            int r0 = r0.getStatusCode()
            if (r0 == 0) goto L84
        L6e:
            com.bytedance.ies.ugc.appcontext.AppContextManager r0 = com.bytedance.ies.ugc.appcontext.AppContextManager.INSTANCE
            android.content.Context r0 = r0.getApplicationContext()
            boolean r0 = X.C2178201A6l.LIZLLL(r0)
            if (r0 == 0) goto L84
            r0 = 0
        L7b:
            java.lang.String r2 = "client"
            if (r0 == 0) goto L86
            r3.LIZIZ = r2
            r3.LIZJ = r1
            goto L32
        L84:
            r0 = 1
            goto L7b
        L86:
            boolean r0 = r5 instanceof com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException
            if (r0 == 0) goto L9c
            r1 = r5
            com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException r1 = (com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException) r1
            int r0 = r1.getStatusCode()
            if (r0 <= 0) goto L9c
            r3.LIZIZ = r4
            int r0 = r1.getStatusCode()
            r3.LIZJ = r0
            goto L32
        L9c:
            r3.LIZIZ = r2
            r0 = 2
            r3.LIZJ = r0
            java.lang.String r0 = r5.getMessage()
            r3.LJ = r0
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1376910lpG.LIZLLL(java.lang.String, java.lang.Throwable):void");
    }

    public static void LIZJ(String type, ApiBaseLogResponse response, InterfaceC1376830lp8 bizCodeProvider) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(bizCodeProvider, "bizCodeProvider");
        if (!C226800nP.LIZ) {
            return;
        }
        C1376920lpH c1376920lpH = new C1376920lpH(type);
        c1376920lpH.LIZIZ = "biz";
        c1376920lpH.LIZJ = bizCodeProvider.LJJJJZ();
        c1376920lpH.LIZLLL = response.LJJLIIIJLJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBizError ");
        sb.append(c1376920lpH);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        LJ(c1376920lpH);
    }

    public static void LIZ(Boolean bool, boolean z, Integer num, String str, LocationException locationException) {
        String str2;
        String code;
        if (bool != null) {
            bool.booleanValue();
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            boolean zBooleanValue = bool.booleanValue();
            String str3 = ProfileManager.VERSION;
            if (!zBooleanValue) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilder.appendParam("is_cache", str2);
            if (!z) {
                str3 = "0";
            }
            eventMapBuilder.appendParam("is_success", str3);
            Object obj = num;
            if (num == null) {
                obj = "";
            }
            eventMapBuilder.appendParam("biz_code", obj);
            String detailMessage = null;
            if (locationException != null) {
                code = locationException.getCode();
            } else {
                code = null;
            }
            eventMapBuilder.appendParam("location_error_code", code);
            if (locationException != null) {
                detailMessage = locationException.getDetailMessage();
            }
            eventMapBuilder.appendParam("location_error_msg", detailMessage);
            if (str == null) {
                str = "";
            }
            eventMapBuilder.appendParam("biz_reason", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_location_monitor", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fRequestMonitor", "com.ss.android.ugc.aweme.im.face2face.group.tools.F2fRequestMonitor", "monitorLocationAvailable", "(Ljava/lang/Boolean;ZLjava/lang/Integer;Ljava/lang/String;Lcom/ss/android/ugc/aweme/location/LocationException;)V", "0");
        }
    }
}
