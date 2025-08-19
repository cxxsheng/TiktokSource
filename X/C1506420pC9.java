package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pC9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1506420pC9 extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;
    public final C1552060qNl c;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0qNl] */
    public C1506420pC9(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "request";
        this.b = IBridgeMethod.Access.PROTECT;
        this.c = new InterfaceC1507720pEF() { // from class: X.0qNl
            /* JADX WARN: Removed duplicated region for block: B:22:0x0056  */
            @Override // X.InterfaceC1507720pEF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.C1552090qNo r6, X.C1552080qNn r7) {
                /*
                    r5 = this;
                    com.ss.android.ugc.aweme.hybrid.monitor.ApiRequest r4 = new com.ss.android.ugc.aweme.hybrid.monitor.ApiRequest
                    java.lang.String r3 = r6.LIZIZ
                    java.lang.String r2 = ""
                    if (r3 != 0) goto L9
                    r3 = r2
                L9:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
                    java.lang.String r1 = r6.LIZ
                    if (r1 != 0) goto L11
                    r1 = r2
                L11:
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
                    org.json.JSONObject r0 = r6.LIZJ
                    if (r0 == 0) goto L21
                    java.lang.String r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                    java.lang.String r0 = "toString(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
                L21:
                    r4.<init>(r3, r1, r2)
                    java.lang.Exception r0 = r7.LIZIZ
                    if (r0 == 0) goto L3c
                    com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException r2 = new com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException
                    java.lang.Exception r1 = r7.LIZIZ
                    java.lang.String r0 = "e"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    java.lang.String r0 = "network_error"
                    r2.<init>(r0, r1)
                L36:
                    X.0pC9 r0 = r5.LIZ
                    r0.getClass()
                    return
                L3c:
                    org.json.JSONObject r0 = r7.LIZ
                    if (r0 == 0) goto L36
                    java.lang.String r1 = "message"
                    boolean r0 = r0.has(r1)
                    if (r0 == 0) goto L69
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r1 = r0.optString(r1)
                    java.lang.String r0 = "success"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
                    if (r0 != 0) goto L69
                L56:
                    com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException r2 = new com.ss.android.ugc.aweme.hybrid.monitor.ApiResultException
                    java.lang.Exception r1 = new java.lang.Exception
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
                    r1.<init>(r0)
                    java.lang.String r0 = "api_error"
                    r2.<init>(r0, r1)
                    goto L36
                L69:
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r1 = "code"
                    boolean r0 = r0.has(r1)
                    if (r0 == 0) goto L7c
                    org.json.JSONObject r0 = r7.LIZ
                    int r0 = r0.optInt(r1)
                L79:
                    if (r0 == 0) goto L36
                    goto L56
                L7c:
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r1 = "status_code"
                    boolean r0 = r0.has(r1)
                    if (r0 == 0) goto L8d
                    org.json.JSONObject r0 = r7.LIZ
                    int r0 = r0.optInt(r1)
                    goto L79
                L8d:
                    org.json.JSONObject r0 = r7.LIZ
                    java.lang.String r1 = "statusCode"
                    boolean r0 = r0.has(r1)
                    if (r0 == 0) goto L36
                    org.json.JSONObject r0 = r7.LIZ
                    int r0 = r0.optInt(r1)
                    goto L79
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1552060qNl.LIZ(X.0qNo, X.0qNn):void");
            }
        };
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, final InterfaceC537170KvI iReturn) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        try {
            C1507710pEE.LIZIZ(getWebJsMsg(params), params.optJSONObject("res"), null, new InterfaceC1506450pCC() { // from class: X.0pCA
                @Override // X.InterfaceC1506450pCC
                public final void LIZ(JSONObject jSONObject) throws JSONException {
                    JSONObject jSONObject2 = new JSONObject(jSONObject.optString("_raw"));
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("response", jSONObject2);
                    iReturn.onSuccess(jSONObject3);
                }
            }, this.c).execute();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.br.com.req20", "h", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
