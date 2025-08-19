package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qJ4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1549150qJ4 extends C0W87 implements InterfaceC1545600qDL {
    public long b = -1;
    public final C1549180qJ7 c = new C1549180qJ7();
    public IBulletContainer d;
    public IWebKitViewService e;
    public boolean f;
    public C1550670qLW g;
    public ContextProviderFactory h;

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
    }

    public final C1548480qHz LJFF() {
        IBulletContainer iBulletContainer = this.d;
        if (iBulletContainer != null) {
            return (C1548480qHz) iBulletContainer.extraSchemaModelOfType(C1548480qHz.class);
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient
    public final void LIZIZ(IWebKitViewService iWebKitViewService) {
        InterfaceC895170YxM contextProviderFactory;
        ContextProviderFactory contextProviderFactory2;
        IBulletContainer iBulletContainer;
        IContextProvider provider;
        C1545590qDK c1545590qDK;
        this.a = iWebKitViewService;
        C1550670qLW c1550670qLW = null;
        if (iWebKitViewService != null) {
            contextProviderFactory = iWebKitViewService.getContextProviderFactory();
        } else {
            contextProviderFactory = null;
        }
        if (contextProviderFactory instanceof ContextProviderFactory) {
            contextProviderFactory2 = (ContextProviderFactory) contextProviderFactory;
        } else {
            contextProviderFactory2 = null;
        }
        this.h = contextProviderFactory2;
        if (contextProviderFactory2 != null) {
            iBulletContainer = (IBulletContainer) contextProviderFactory2.provideInstance(IBulletContainer.class);
        } else {
            iBulletContainer = null;
        }
        this.d = iBulletContainer;
        this.e = iWebKitViewService;
        ContextProviderFactory contextProviderFactory3 = this.h;
        if (contextProviderFactory3 != null && (provider = contextProviderFactory3.getProvider(C1545590qDK.class)) != null && (c1545590qDK = (C1545590qDK) provider.provideInstance()) != null && !((ArrayList) c1545590qDK.LIZ).contains(this)) {
            ((ArrayList) c1545590qDK.LIZ).add(this);
        }
        ContextProviderFactory contextProviderFactory4 = this.h;
        if (contextProviderFactory4 != null) {
            c1550670qLW = (C1550670qLW) contextProviderFactory4.provideInstance(C1550670qLW.class);
        }
        this.g = c1550670qLW;
    }

    @Override // X.InterfaceC1545600qDL
    public void onEvent(String eventName) throws JSONException {
        Context context;
        JSONObject jSONObjectOptJSONObject;
        Context context2;
        BulletContext bulletContext;
        IKitViewService kitView;
        BulletContext bulletContext2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (Intrinsics.areEqual("on_hide", eventName)) {
            C1548480qHz c1548480qHzLJFF = LJFF();
            if (c1548480qHzLJFF != null) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("log_extra", c1548480qHzLJFF.LJIILIIL());
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.b;
                this.b = 0L;
                if (c1548480qHzLJFF.LIZLLL() > 0) {
                    View viewRealView = null;
                    if (jElapsedRealtime > 0 && !this.f) {
                        this.c.LJ(jElapsedRealtime, c1548480qHzLJFF.LIZLLL(), jSONObject, LIZLLL(0, null, false, null));
                        this.f = true;
                    }
                    IBulletContainer iBulletContainer = this.d;
                    if (iBulletContainer != null && (bulletContext2 = iBulletContainer.getBulletContext()) != null) {
                        context = bulletContext2.getContext();
                    } else {
                        context = null;
                    }
                    if (context instanceof Activity) {
                        this.c.LIZJ(context, null, c1548480qHzLJFF.LIZLLL(), jSONObject, LIZLLL(0, null, false, null));
                        try {
                            IBulletContainer iBulletContainer2 = this.d;
                            if (iBulletContainer2 != null && (kitView = iBulletContainer2.getKitView()) != null) {
                                viewRealView = kitView.realView();
                            }
                            if ((viewRealView instanceof WebView) && (jSONObjectOptJSONObject = new JSONObject(new TTWebViewExtension((WebView) viewRealView).getPerformanceMetrics("{\"webview_error\":{}}")).optJSONObject("webview_error")) != null && jSONObjectOptJSONObject.has("js_error")) {
                                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject, "js_error");
                                HashMap map = new HashMap();
                                C1548480qHz c1548480qHzLJFF2 = LJFF();
                                if (c1548480qHzLJFF2 != null) {
                                    JSONObject jSONObject2 = new JSONObject();
                                    jSONObject2.put("log_extra", c1548480qHzLJFF2.LJIILIIL());
                                    int length = jSONArray.length();
                                    for (int i = 0; i < length; i++) {
                                        JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                                        String string = JSONObjectProtectorUtils.getString(jSONObject3, "filename");
                                        String string2 = JSONObjectProtectorUtils.getString(jSONObject3, "message");
                                        if (!Intrinsics.areEqual(map.get(string), string2)) {
                                            map.put(string, string2);
                                            JSONObject jSONObject4 = new JSONObject();
                                            jSONObject4.put("filename", string);
                                            jSONObject4.put("message", string2);
                                            if (c1548480qHzLJFF2.LIZLLL() > 0) {
                                                C1549180qJ7 c1549180qJ7 = this.c;
                                                IBulletContainer iBulletContainer3 = this.d;
                                                if (iBulletContainer3 != null && (bulletContext = iBulletContainer3.getBulletContext()) != null) {
                                                    context2 = bulletContext.getContext();
                                                } else {
                                                    context2 = null;
                                                }
                                                c1549180qJ7.LIZLLL(context2, null, c1548480qHzLJFF2.LIZLLL(), jSONObject2, LIZLLL(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4), false, null), "js_error");
                                            }
                                        }
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rif.adr2", "trsta5jsexeer", "org/json/JSONException", ProfileManager.VERSION);
                            return;
                        }
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual("on_show", eventName)) {
            this.b = SystemClock.elapsedRealtime();
            this.f = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0082 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x010d  */
    @Override // android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageFinished(android.webkit.WebView r12, java.lang.String r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1549150qJ4.onPageFinished(android.webkit.WebView, java.lang.String):void");
    }

    public final void LJII(String str, Object obj, JSONObject jSONObject) throws JSONException {
        if (!TextUtils.isEmpty(str) && obj != null) {
            try {
                jSONObject.put(str, obj);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rif.adr2", "safpujkv", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final void onReceivedHttpError(WebView webView, IWebResourceRequest iWebResourceRequest, WebResourceResponse webResourceResponse) throws JSONException {
        String string;
        int statusCode;
        Uri url;
        C1548480qHz c1548480qHzLJFF = LJFF();
        if (c1548480qHzLJFF != null) {
            C1549180qJ7 c1549180qJ7 = this.c;
            String reasonPhrase = null;
            if (iWebResourceRequest != null && (url = iWebResourceRequest.getUrl()) != null) {
                string = url.toString();
            } else {
                string = null;
            }
            long jLIZLLL = c1548480qHzLJFF.LIZLLL();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_extra", c1548480qHzLJFF.LJIILIIL());
            boolean z = false;
            if (webResourceResponse != null) {
                statusCode = webResourceResponse.getStatusCode();
                reasonPhrase = webResourceResponse.getReasonPhrase();
            } else {
                statusCode = 0;
            }
            if (iWebResourceRequest != null && iWebResourceRequest.isForMainFrame()) {
                z = true;
            }
            c1549180qJ7.LIZIZ(string, jLIZLLL, jSONObject, LIZLLL(statusCode, reasonPhrase, z, null));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008d  */
    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onReceivedError(android.webkit.WebView r13, com.bytedance.ies.bullet.service.base.web.IWebResourceRequest r14, com.bytedance.ies.bullet.service.base.web.IWebResourceError r15) throws org.json.JSONException {
        /*
            r12 = this;
            r4 = 1
            r3 = 0
            if (r14 == 0) goto Ldd
            boolean r0 = r14.isForMainFrame()
            if (r0 != 0) goto Ldd
            r0 = 1
        Lb:
            r2 = 0
            if (r0 == 0) goto L23
            android.net.Uri r0 = r14.getUrl()
            if (r0 == 0) goto L94
            java.lang.String r5 = r0.getPath()
            if (r5 == 0) goto L94
            java.lang.String r1 = "favicon.ico"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r5, r1, r3, r0, r2)
            if (r0 != r4) goto L94
        L23:
            X.0qHz r1 = r12.LJFF()
            if (r1 == 0) goto L68
            X.0qJ7 r6 = r12.c
            if (r14 == 0) goto L92
            android.net.Uri r0 = r14.getUrl()
            if (r0 == 0) goto L92
            java.lang.String r7 = r0.toString()
        L37:
            long r8 = r1.LIZLLL()
            org.json.JSONObject r10 = new org.json.JSONObject
            r10.<init>()
            java.lang.String r1 = r1.LJIILIIL()
            java.lang.String r0 = "log_extra"
            r10.put(r0, r1)
            if (r15 == 0) goto L8f
            int r5 = r15.getErrorCode()
            java.lang.CharSequence r0 = r15.getDescription()
            if (r0 == 0) goto L90
            java.lang.String r1 = r0.toString()
        L59:
            if (r14 == 0) goto L8d
            boolean r0 = r14.isForMainFrame()
            if (r0 != r4) goto L8d
        L61:
            org.json.JSONObject r11 = r12.LIZLLL(r5, r1, r4, r2)
            r6.LIZIZ(r7, r8, r10, r11)
        L68:
            if (r15 == 0) goto L8a
            int r0 = r15.getErrorCode()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            java.lang.CharSequence r0 = r15.getDescription()
            if (r0 == 0) goto L8b
            java.lang.String r1 = r0.toString()
        L7c:
            if (r14 == 0) goto L82
            android.net.Uri r2 = r14.getUrl()
        L82:
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r12.LJI(r4, r1, r0, r3)
            return
        L8a:
            r4 = r2
        L8b:
            r1 = r2
            goto L7c
        L8d:
            r4 = 0
            goto L61
        L8f:
            r5 = 0
        L90:
            r1 = r2
            goto L59
        L92:
            r7 = r2
            goto L37
        L94:
            if (r15 == 0) goto L23
            int r7 = r15.getErrorCode()
            android.net.Uri r0 = r14.getUrl()
            if (r0 == 0) goto Ldb
            java.lang.String r6 = r0.getHost()
        La4:
            android.net.Uri r0 = r14.getUrl()
            if (r0 == 0) goto Ld9
            java.lang.String r1 = r0.getPath()
        Lae:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            java.lang.String r0 = "host"
            r12.LJII(r0, r6, r5)
            java.lang.String r0 = "path"
            r12.LJII(r0, r1, r5)
            java.lang.String r0 = "statusCode"
            r12.LJII(r0, r2, r5)
            java.lang.String r1 = "errorCode"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r12.LJII(r1, r0, r5)
            java.lang.String r1 = "container_type"
            java.lang.String r0 = "rifle"
            r12.LJII(r1, r0, r5)
            java.lang.String r0 = "aweme_webview_assets_error"
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorStatusRate(r0, r3, r5)
            goto L23
        Ld9:
            r1 = r2
            goto Lae
        Ldb:
            r6 = r2
            goto La4
        Ldd:
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1549150qJ4.onReceivedError(android.webkit.WebView, com.bytedance.ies.bullet.service.base.web.IWebResourceRequest, com.bytedance.ies.bullet.service.base.web.IWebResourceError):void");
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) throws JSONException {
        ISchemaModel kitModel;
        boolean z;
        ISchemaModel kitModel2;
        C1543400q9n c1543400q9n;
        C1548480qHz c1548480qHzLJFF;
        Context context;
        BulletContext bulletContext;
        SchemaModelUnion schemaModelUnion;
        C1543400q9n c1543400q9n2;
        SchemaModelUnion schemaModelUnion2;
        C1549180qJ7 c1549180qJ7 = this.c;
        c1549180qJ7.LJIIIIZZ = false;
        c1549180qJ7.LJ = false;
        c1549180qJ7.LJFF = false;
        c1549180qJ7.LJII = null;
        c1549180qJ7.LIZJ = 0L;
        c1549180qJ7.LIZ = 0L;
        c1549180qJ7.LJIIIZ = null;
        if (this.b == -1) {
            this.b = SystemClock.elapsedRealtime();
        }
        IBulletContainer iBulletContainer = this.d;
        if (iBulletContainer != null && (schemaModelUnion2 = iBulletContainer.getSchemaModelUnion()) != null) {
            kitModel = schemaModelUnion2.getKitModel();
        } else {
            kitModel = null;
        }
        if ((kitModel instanceof C1545410qD2) && (c1543400q9n2 = (C1543400q9n) kitModel) != null && c1543400q9n2.LIZIZ() == 7) {
            z = true;
        } else {
            z = false;
        }
        C1549180qJ7 c1549180qJ72 = this.c;
        IBulletContainer iBulletContainer2 = this.d;
        if (iBulletContainer2 != null && (schemaModelUnion = iBulletContainer2.getSchemaModelUnion()) != null) {
            kitModel2 = schemaModelUnion.getKitModel();
        } else {
            kitModel2 = null;
        }
        if (kitModel2 instanceof C1545410qD2) {
            c1543400q9n = (C1543400q9n) kitModel2;
        } else {
            c1543400q9n = null;
        }
        c1549180qJ72.getClass();
        if (webView != null && !TextUtils.isEmpty(str) && c1543400q9n != null) {
            if (c1549180qJ72.LJI == null) {
                c1549180qJ72.LJI = str;
            }
            if (c1549180qJ72.LIZ == 0) {
                c1549180qJ72.LIZ = System.currentTimeMillis();
            }
            if (z) {
                c1549180qJ72.LIZIZ = 5;
            } else {
                c1549180qJ72.LIZIZ = -1;
            }
            C1549210qJA c1549210qJA = PreloadAdWebHelper.LJFF;
            c1549180qJ72.LJIIIZ = c1549210qJA;
            if (c1549210qJA == null && c1543400q9n.LIZIZ() == 12) {
                StringParam stringParam = c1543400q9n.LJJI;
                if (stringParam == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preloadChannel");
                }
                String value = stringParam.getValue();
                if (!TextUtils.isEmpty(value)) {
                    C1549210qJA c1549210qJA2 = new C1549210qJA();
                    c1549180qJ72.LJIIIZ = c1549210qJA2;
                    c1549210qJA2.LJ(value);
                    c1549180qJ72.LJIIIZ.LJI();
                    PreloadAdWebHelper.LJFF = c1549180qJ72.LJIIIZ;
                }
            }
            C1549210qJA c1549210qJA3 = c1549180qJ72.LJIIIZ;
            if (c1549210qJA3 != null) {
                c1549210qJA3.LIZ().add(str);
            }
        }
        if (!Intrinsics.areEqual("about:blank", str) && (c1548480qHzLJFF = LJFF()) != null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("log_extra", c1548480qHzLJFF.LJIILIIL());
            if (c1548480qHzLJFF.LIZLLL() > 0) {
                C1549180qJ7 c1549180qJ73 = this.c;
                IBulletContainer iBulletContainer3 = this.d;
                if (iBulletContainer3 != null && (bulletContext = iBulletContainer3.getBulletContext()) != null) {
                    context = bulletContext.getContext();
                } else {
                    context = null;
                }
                c1549180qJ73.LIZLLL(context, str, c1548480qHzLJFF.LIZLLL(), jSONObject, LIZLLL(0, null, false, null), "load_start");
            }
        }
    }

    public final JSONObject LIZLLL(int i, String str, boolean z, C1550670qLW c1550670qLW) throws JSONException {
        int iLIZ;
        IContextProvider provider;
        InterfaceC1549620qJp interfaceC1549620qJp;
        JSONObject jSONObject = new JSONObject();
        try {
            boolean z2 = true;
            jSONObject.put("is_web_url", 1);
            jSONObject.put("is_from_main_frame", z);
            ContextProviderFactory contextProviderFactory = this.h;
            if (contextProviderFactory != null && (provider = contextProviderFactory.getProvider(InterfaceC1549620qJp.class)) != null && (interfaceC1549620qJp = (InterfaceC1549620qJp) provider.provideInstance()) != null) {
                iLIZ = interfaceC1549620qJp.LIZ();
            } else {
                iLIZ = 0;
            }
            jSONObject.put("is_common_entrance", iLIZ);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("fail_reason", str);
                jSONObject.put("error_code", i);
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, str);
            }
            if (c1550670qLW != null) {
                String str2 = c1550670qLW.LIZ;
                if (str2 != null && str2.length() != 0) {
                    z2 = false;
                }
                if (!z2) {
                    jSONObject.put("click_from", str2);
                }
                jSONObject.put("context_type", c1550670qLW.LIZIZ);
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rif.adr2", "gadex", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJI(Integer num, String str, String str2, boolean z) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        LJII("errorCode", num, jSONObject);
        if (!TextUtils.isEmpty(str)) {
            LJII("errorDesc", str, jSONObject);
        }
        if (!TextUtils.isEmpty(str2)) {
            Uri uri = Uri.parse(str2);
            LJII("url", str2, jSONObject);
            LJII("host", uri.getHost(), jSONObject);
            LJII(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, uri.getPath(), jSONObject);
        }
        LJII("container_type", "rifle", jSONObject);
        C1548480qHz c1548480qHzLJFF = LJFF();
        if (c1548480qHzLJFF != null) {
            LJII("log_extra", c1548480qHzLJFF.LJIIL().getValue(), jSONObject);
            LJII("creativeId", c1548480qHzLJFF.LJ().getValue(), jSONObject);
            LJII("container_type", "rifle", jSONObject);
            if (z) {
                if (this.b > 0) {
                    LJII("duration", Long.valueOf(SystemClock.elapsedRealtime() - this.b), jSONObject);
                }
            } else {
                TerminalMonitor.monitorStatusRate("aweme_ad_landingpage_open_error", 1, jSONObject);
            }
            TerminalMonitor.monitorStatusRate("aweme_ad_landingpage_open_error_rate", !z ? 1 : 0, jSONObject);
        }
        TerminalMonitor.monitorStatusRate("aweme_webview_open_error_rate", !z ? 1 : 0, jSONObject);
    }
}
