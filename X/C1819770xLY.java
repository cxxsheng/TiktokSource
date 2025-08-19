package X;

import android.net.Uri;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdk_api.model.SecurityToastConfigRequest;
import com.bytedance.android.xr.xrsdk_api.model.SecurityToastConfigResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* renamed from: X.0xLY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1819770xLY {
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0xIh] */
    public static void LIZ(Uri securityScheme) {
        Long longOrNull;
        Long longOrNull2;
        Long longOrNull3;
        Intrinsics.checkNotNullParameter(securityScheme, "securityScheme");
        String queryParameter = securityScheme.getQueryParameter("biz_id");
        if (queryParameter != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter);
        } else {
            longOrNull = null;
        }
        String queryParameter2 = securityScheme.getQueryParameter("conv_type");
        if (queryParameter2 != null) {
            longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter2);
        } else {
            longOrNull2 = null;
        }
        String queryParameter3 = securityScheme.getQueryParameter("conv_id");
        if (queryParameter3 != null) {
            longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter3);
        } else {
            longOrNull3 = null;
        }
        String queryParameter4 = securityScheme.getQueryParameter("opposite_user_id");
        String queryParameter5 = securityScheme.getQueryParameter("dialog_code");
        String queryParameter6 = securityScheme.getQueryParameter("extra_data");
        if (longOrNull != null && longOrNull2 != null && longOrNull3 != null && queryParameter5 != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            SecurityToastConfigRequest securityToastConfigRequest = new SecurityToastConfigRequest(longOrNull, longOrNull2, longOrNull3, queryParameter4, queryParameter5, queryParameter6);
            ?? r5 = new AbstractC1816710xGc<SecurityToastConfigResponse>() { // from class: X.0xIh
                @Override // X.AbstractC1816710xGc
                public final C1816720xGd LIZ() {
                    return new C1816720xGd("security_dialog", null, jCurrentTimeMillis, null, null, null, "voip_security_dialog", null, 186);
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    boolean z = false;
                    super(z, z, 7);
                }

                @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
                public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                    Intrinsics.checkNotNullParameter(errorData, "errorData");
                    XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showSecurityDialog, onError = ");
                    sb.append(errorData);
                    C1822560xQ3.LIZLLL(xrRtcLogger, "SecurityDialogChecker", StringBuilderCache.release(sb), null, 4);
                    super.onError(errorData, list);
                }

                /* JADX WARN: Removed duplicated region for block: B:26:0x00a1  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x00d6 A[PHI: r5
                  0x00d6: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v8 java.lang.String) binds: [B:37:0x00d3, B:22:0x0095] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:42:0x00da A[PHI: r5 r6
                  0x00da: PHI (r5v4 java.lang.String) = (r5v3 java.lang.String), (r5v7 java.lang.String) binds: [B:40:0x00d7, B:25:0x009f] A[DONT_GENERATE, DONT_INLINE]
                  0x00da: PHI (r6v1 java.lang.String) = (r6v0 java.lang.String), (r6v4 java.lang.String) binds: [B:40:0x00d7, B:25:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onSuccess(java.lang.Object r11, java.util.List r12) throws org.json.JSONException {
                    /*
                        r10 = this;
                        com.bytedance.android.xr.xrsdk_api.model.SecurityToastConfigResponse r11 = (com.bytedance.android.xr.xrsdk_api.model.SecurityToastConfigResponse) r11
                        super.onSuccess(r11, r12)
                        long r1 = java.lang.System.currentTimeMillis()
                        long r3 = r3
                        long r5 = r1 - r3
                        r0 = 1000(0x3e8, float:1.401E-42)
                        long r3 = (long) r0
                        long r5 = r5 / r3
                        r3 = 5
                        int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
                        r8 = 0
                        if (r0 < 0) goto L40
                        com.bytedance.android.xr.log.XrRtcLogger r4 = com.bytedance.android.xr.log.XrRtcLogger.LIZ
                        java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "successTime="
                        r3.append(r0)
                        r3.append(r1)
                        java.lang.String r0 = ",startTime="
                        r3.append(r0)
                        long r0 = r3
                        r3.append(r0)
                        java.lang.String r0 = "，return"
                        r3.append(r0)
                        java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r3)
                        r1 = 1
                        java.lang.String r0 = "SecurityDialogChecker"
                        X.C1822560xQ3.LIZLLL(r4, r8, r0, r2, r1)
                        return
                    L40:
                        if (r11 == 0) goto L82
                        com.bytedance.android.xr.xrsdk_api.model.XrSecurityInterventionConfig r0 = r11.getInterventionConfig()
                        if (r0 == 0) goto L82
                        java.util.List r1 = r0.LIZJ()
                        if (r1 == 0) goto L82
                        java.util.ArrayList r9 = new java.util.ArrayList
                        r0 = 10
                        int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
                        r9.<init>(r0)
                        java.util.Iterator r5 = r1.iterator()
                    L5d:
                        boolean r0 = r5.hasNext()
                        if (r0 == 0) goto L83
                        java.lang.Object r0 = r5.next()
                        com.bytedance.android.xr.xrsdk_api.model.XrSecurityConfigParam r0 = (com.bytedance.android.xr.xrsdk_api.model.XrSecurityConfigParam) r0
                        X.0xVa r4 = new X.0xVa
                        java.lang.String r3 = r0.getKey()
                        java.lang.String r2 = r0.LIZJ()
                        java.lang.String r1 = r0.LIZIZ()
                        java.lang.String r0 = r0.LIZ()
                        r4.<init>(r3, r2, r1, r0)
                        r9.add(r4)
                        goto L5d
                    L82:
                        r9 = r8
                    L83:
                        X.0xXz r4 = new X.0xXz
                        if (r11 == 0) goto Ld2
                        com.bytedance.android.xr.xrsdk_api.model.XrSecurityInterventionConfig r0 = r11.getInterventionConfig()
                        if (r0 == 0) goto Ld2
                        java.lang.String r5 = r0.LIZIZ()
                    L91:
                        com.bytedance.android.xr.xrsdk_api.model.XrSecurityInterventionConfig r0 = r11.getInterventionConfig()
                        if (r0 == 0) goto Ld6
                        java.lang.String r6 = r0.LIZLLL()
                    L9b:
                        com.bytedance.android.xr.xrsdk_api.model.XrSecurityInterventionConfig r0 = r11.getInterventionConfig()
                        if (r0 == 0) goto Lda
                        java.lang.String r7 = r0.LJ()
                    La5:
                        com.bytedance.android.xr.xrsdk_api.model.XrSecurityInterventionConfig r0 = r11.getInterventionConfig()
                        if (r0 == 0) goto Lbe
                        java.util.List r1 = r0.LIZ()
                        if (r1 == 0) goto Lbe
                        r0 = 0
                        java.lang.Object r0 = r1.get(r0)
                        com.bytedance.android.xr.xrsdk_api.model.XrSecurityButtonConfig r0 = (com.bytedance.android.xr.xrsdk_api.model.XrSecurityButtonConfig) r0
                        if (r0 == 0) goto Lbe
                        java.lang.String r8 = r0.LIZ()
                    Lbe:
                        r4.<init>(r5, r6, r7, r8, r9)
                        com.bytedance.android.xferrari.context.XQContext r0 = com.bytedance.android.xferrari.context.XQContext.INSTANCE
                        android.os.Handler r3 = r0.getMainHandler()
                        X.0xIi r2 = new X.0xIi
                        r2.<init>()
                        r0 = 1000(0x3e8, double:4.94E-321)
                        r3.postDelayed(r2, r0)
                        return
                    Ld2:
                        r5 = r8
                        if (r11 == 0) goto Ld6
                        goto L91
                    Ld6:
                        r6 = r8
                        if (r11 == 0) goto Lda
                        goto L9b
                    Lda:
                        r7 = r8
                        if (r11 == 0) goto Lbe
                        goto La5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1818000xIh.onSuccess(java.lang.Object, java.util.List):void");
                }
            };
            C1822560xQ3.LIZLLL(XrRtcLogger.LIZ, "XrApiManager", "getSecurityInterventionConfig", null, 4);
            HashMap map = new HashMap();
            map.put("biz_id", String.valueOf(securityToastConfigRequest.getBizId()));
            map.put("conv_type", String.valueOf(securityToastConfigRequest.getConversionType()));
            map.put("conv_short_id", String.valueOf(securityToastConfigRequest.getConversationShortId()));
            map.put("opposite_user_id", String.valueOf(securityToastConfigRequest.getOppositeUserId()));
            map.put("dialog_code", String.valueOf(securityToastConfigRequest.getDialogCode()));
            map.put("extra_data", String.valueOf(securityToastConfigRequest.getExtra()));
            Lazy lazy = XQNetworkUtils.LIZ;
            XQNetworkUtils.LJ(RtcConfig.LJIIJJI, CollectionsKt__CollectionsKt.mutableListOf(new XQNameValuePair("x-jet-request-id", UUID.randomUUID().toString())), map, r5, new TypeToken<SecurityToastConfigResponse>() { // from class: X.0xLX
            }.getType());
        }
    }
}
