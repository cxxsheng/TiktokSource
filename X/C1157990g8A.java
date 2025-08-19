package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.utils.XReadableJSONUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0g8A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public class C1157990g8A extends AbstractC1152060fyb {
    public final String a = "luckycatRequest";
    public final XBridgeMethod.Access b = XBridgeMethod.Access.PROTECT;
    public final C1157010g6a c = new C1157010g6a();

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod, com.bytedance.ies.xbridge.XBridgeMethod
    public final XBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.xbridge.XBridgeMethod
    public String getName() {
        return this.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [X.0g8q, java.lang.Object] */
    @Override // X.AbstractC1151130fx6
    public final void LIZ(final XReadableMap xReadableMap, final C1151110fx4 c1151110fx4, final XBridgePlatformType xBridgePlatformType) throws JSONException {
        InterfaceC1157240g6x interfaceC1157240g6x;
        Iterator<String> itKeys;
        boolean zOptBoolean = XCollectionsKt.optBoolean(xReadableMap, "enable_prefetch", false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getName());
        sb.append(" enable prefetch ");
        sb.append(zOptBoolean);
        C1160410gC4.LIZ("LuckyCatRequestNetworkMethod", StringBuilderCache.release(sb));
        if (zOptBoolean && (interfaceC1157240g6x = (InterfaceC1157240g6x) UgServiceMgr.get(InterfaceC1157240g6x.class)) != null && interfaceC1157240g6x.isEnable()) {
            JSONObject jSONObjectXReadableMapToJSONObject = XReadableJSONUtils.INSTANCE.xReadableMapToJSONObject(xReadableMap);
            try {
                jSONObjectXReadableMapToJSONObject.put("headers", jSONObjectXReadableMapToJSONObject.optJSONObject("header"));
                JSONObject jSONObjectOptJSONObject = jSONObjectXReadableMapToJSONObject.optJSONObject("body");
                if (jSONObjectOptJSONObject == null || (itKeys = jSONObjectOptJSONObject.keys()) == null || !itKeys.hasNext()) {
                    jSONObjectXReadableMapToJSONObject.put("data", (Object) null);
                } else {
                    jSONObjectXReadableMapToJSONObject.put("data", jSONObjectOptJSONObject);
                }
                jSONObjectXReadableMapToJSONObject.remove("body");
                jSONObjectXReadableMapToJSONObject.put("needCommonParams", false);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.luc58", "con1tpre3p", "org/json/JSONException", ProfileManager.VERSION);
                e.getMessage();
                C1160410gC4.LIZIZ("LuckyCatRequestNetworkMethod", "prefetch convertToPrefetchParams JSONException " + e);
            }
            final String str = (String) jSONObjectXReadableMapToJSONObject.opt("url");
            ?? r7 = new InterfaceC1158460g8v() { // from class: X.0g8q
                @Override // X.InterfaceC1158460g8v
                public final void onFailed(Throwable th) {
                    String message;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("prefetch failed, url: ");
                    sb2.append(str);
                    sb2.append(' ');
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb2.append(message);
                    C1160410gC4.LIZJ("LuckyCatRequestNetworkMethod", StringBuilderCache.release(sb2));
                    this.LIZ.LJ(xReadableMap, c1151110fx4, xBridgePlatformType);
                    this.LIZ.c.LIZIZ(this);
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x00a1 A[PHI: r1
                  0x00a1: PHI (r1v7 com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.PREFETCH_STATUS) = 
                  (r1v6 com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.PREFETCH_STATUS)
                  (r1v8 com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.PREFETCH_STATUS)
                 binds: [B:20:0x0097, B:22:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.InterfaceC1158460g8v
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(X.C1158450g8u r8) {
                    /*
                        r7 = this;
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "prefetch success, url: "
                        r1.append(r0)
                        java.lang.String r0 = r2
                        r1.append(r0)
                        java.lang.String r0 = ", response: "
                        r1.append(r0)
                        r2 = 0
                        if (r8 == 0) goto L2e
                        int r0 = r8.LJ
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    L1c:
                        r1.append(r0)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        java.lang.String r0 = "LuckyCatRequestNetworkMethod"
                        X.C1160410gC4.LIZJ(r0, r1)
                        if (r8 != 0) goto L30
                        r7.onFailed(r2)
                        return
                    L2e:
                        r0 = r2
                        goto L1c
                    L30:
                        X.0g8t r5 = new X.0g8t
                        r5.<init>()
                        java.util.Map<java.lang.String, java.lang.String> r0 = r8.LIZIZ
                        r5.LIZIZ = r0
                        int r0 = r8.LIZJ
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        r5.LIZ = r0
                        org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L74
                        java.lang.String r0 = r8.LIZ     // Catch: java.lang.Throwable -> L74
                        r6.<init>(r0)     // Catch: java.lang.Throwable -> L74
                        java.util.LinkedHashMap r4 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L74
                        r4.<init>()     // Catch: java.lang.Throwable -> L74
                        java.util.Iterator r3 = r6.keys()     // Catch: java.lang.Throwable -> L74
                        java.lang.String r0 = "result.keys()"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r3, r0)     // Catch: java.lang.Throwable -> L74
                    L56:
                        boolean r0 = r3.hasNext()     // Catch: java.lang.Throwable -> L74
                        if (r0 == 0) goto L85
                        java.lang.Object r2 = r3.next()     // Catch: java.lang.Throwable -> L74
                        java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L74
                        java.lang.String r0 = "key"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r2, r0)     // Catch: java.lang.Throwable -> L74
                        java.lang.Object r1 = r6.opt(r2)     // Catch: java.lang.Throwable -> L74
                        java.lang.String r0 = "result.opt(key)"
                        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r1, r0)     // Catch: java.lang.Throwable -> L74
                        r4.put(r2, r1)     // Catch: java.lang.Throwable -> L74
                        goto L56
                    L74:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.ug.sd.lu.con.js.xb.LuckyCatRequestNetworkMethod$prefetch$prefetchResult$1"
                        java.lang.String r2 = "onSucceed"
                        java.lang.String r1 = "java/lang/Throwable"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                        r4.<init>()
                    L85:
                        r5.LIZJ = r4
                        int r3 = r8.LJ
                        com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.PREFETCH_STATUS r2 = com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.PREFETCH_STATUS.CACHED
                        int r0 = r2.getCode()
                        if (r3 == r0) goto La2
                        com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.PREFETCH_STATUS r1 = com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.PREFETCH_STATUS.PENDING
                        int r0 = r1.getCode()
                        if (r3 == r0) goto La1
                        com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.PREFETCH_STATUS r1 = com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.PREFETCH_STATUS.FALLBACK
                        int r0 = r1.getCode()
                        if (r3 != r0) goto La2
                    La1:
                        r2 = r1
                    La2:
                        r5.LIZLLL = r2
                        X.0fx4 r2 = r3
                        java.util.Map r1 = X.C1158420g8r.LIZ(r5)
                        if (r1 != 0) goto Lb1
                        java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                        r1.<init>()
                    Lb1:
                        r2.getClass()
                        java.lang.String r0 = ""
                        java.util.Map r0 = X.C1151070fx0.LIZJ(r0, r1)
                        r2.invoke(r0)
                        X.0g8A r0 = r7.LIZ
                        X.0g6a r0 = r0.c
                        r0.LIZIZ(r7)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1158410g8q.LIZ(X.0g8u):void");
                }
            };
            this.c.LIZ(r7);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prefetch url: ");
            sb2.append(str);
            C1160410gC4.LIZJ("LuckyCatRequestNetworkMethod", StringBuilderCache.release(sb2));
            InterfaceC1157240g6x interfaceC1157240g6x2 = (InterfaceC1157240g6x) UgServiceMgr.get(InterfaceC1157240g6x.class);
            if (interfaceC1157240g6x2 != 0) {
                interfaceC1157240g6x2.LJJIJIIJIL(jSONObjectXReadableMapToJSONObject, r7);
                return;
            }
            return;
        }
        LJ(xReadableMap, c1151110fx4, xBridgePlatformType);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007e A[PHI: r1
      0x007e: PHI (r1v11 java.lang.String) = (r1v6 java.lang.String), (r1v10 java.lang.String) binds: [B:18:0x0070, B:23:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0g8s] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.ies.xbridge.XReadableMap r17, final X.C1151110fx4 r18, com.bytedance.ies.xbridge.XBridgePlatformType r19) {
        /*
            r16 = this;
            java.lang.String r1 = "url"
            r5 = 0
            java.lang.String r0 = ""
            r6 = r17
            java.lang.String r4 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r6, r1, r0)
            int r0 = r4.length()
            r10 = r18
            r9 = r16
            if (r0 == 0) goto La7
            java.lang.String r1 = "method"
            java.lang.String r0 = ""
            java.lang.String r3 = com.bytedance.ies.xbridge.XCollectionsKt.optString(r6, r1, r0)
            int r0 = r3.length()
            if (r0 == 0) goto La7
            java.lang.String r0 = "body"
            com.bytedance.ies.xbridge.XReadableMap r2 = com.bytedance.ies.xbridge.XCollectionsKt.optMap(r6, r0, r5)
            java.lang.String r0 = "params"
            com.bytedance.ies.xbridge.XReadableMap r1 = com.bytedance.ies.xbridge.XCollectionsKt.optMap(r6, r0, r5)
            java.lang.String r0 = "header"
            com.bytedance.ies.xbridge.XReadableMap r0 = com.bytedance.ies.xbridge.XCollectionsKt.optMap(r6, r0, r5)
            X.0g8B r8 = new X.0g8B
            r8.<init>(r4, r3)
            r8.LIZ = r2
            r8.LIZIZ = r1
            r8.LIZJ = r0
            java.lang.Class<com.bytedance.ies.bullet.core.model.context.ContextProviderFactory> r0 = com.bytedance.ies.bullet.core.model.context.ContextProviderFactory.class
            java.lang.Object r1 = r9.provideContext(r0)
            com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r1 = (com.bytedance.ies.bullet.core.model.context.ContextProviderFactory) r1
            java.lang.String r7 = ""
            if (r1 == 0) goto L76
            java.lang.Class<com.bytedance.ies.bullet.service.base.BulletPageUrl> r0 = com.bytedance.ies.bullet.service.base.BulletPageUrl.class
            java.lang.Object r0 = r1.provideInstance(r0)
            com.bytedance.ies.bullet.service.base.BulletPageUrl r0 = (com.bytedance.ies.bullet.service.base.BulletPageUrl) r0
            if (r0 == 0) goto L76
            java.lang.String r1 = r0.getUrl()
            if (r1 == 0) goto L76
        L5c:
            X.0gDs r6 = new X.0gDs
            com.bytedance.ies.xbridge.XBridgePlatformType r0 = com.bytedance.ies.xbridge.XBridgePlatformType.LYNX
            r2 = r19
            if (r2 != r0) goto L73
            java.lang.String r5 = "lynx"
        L66:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L9b
            boolean r0 = X.C1155470g46.LJIIIZ(r1)
            if (r0 != 0) goto L7e
            goto L78
        L73:
            java.lang.String r5 = "h5"
            goto L66
        L76:
            r1 = r7
            goto L5c
        L78:
            java.lang.String r1 = X.C1155470g46.LJI(r1)     // Catch: java.lang.Exception -> L80
            if (r1 == 0) goto L9b
        L7e:
            r7 = r1
            goto L9b
        L80:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ug.sd.lu.con.js.xb.luc58"
            java.lang.String r0 = "getUrlFromSchema"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "getUrlFromSchema,error="
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "LuckyCatRequestNetworkMethod"
            X.C1160410gC4.LIZJ(r0, r1)
        L9b:
            X.0g8s r0 = new X.0g8s
            r0.<init>()
            r6.<init>(r8, r5, r7, r0)
            X.RunnableC436420GxB.LIZ(r6)
            return
        La7:
            r11 = -3
            r12 = 0
            r14 = 12
            r13 = r12
            r15 = r12
            com.bytedance.ies.xbridge.bridgeInterfaces.XCoreBridgeMethod.onFailure$default(r9, r10, r11, r12, r13, r14, r15)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1157990g8A.LJ(com.bytedance.ies.xbridge.XReadableMap, X.0fx4, com.bytedance.ies.xbridge.XBridgePlatformType):void");
    }
}
