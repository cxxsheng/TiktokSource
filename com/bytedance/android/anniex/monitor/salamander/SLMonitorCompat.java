package com.bytedance.android.anniex.monitor.salamander;

import X.C1527810pke;
import X.C1546990qFa;
import X.C1547190qFu;
import X.C2305671F6s;
import X.C2305711F6w;
import X.C950360ajH;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.monitorV2.executor.HybridMonitorExecutor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.ExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.AccessLayerStringField;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.salamander.anniex.SLContainerTiming;
import com.bytedance.salamander.anniex.SLEndToEndErrorCode;
import com.bytedance.salamander.anniex.SLEndToEndStage;
import com.bytedance.salamander.anniex.SLEndToEndStatus;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class SLMonitorCompat {
    public static final SLMonitorCompat LIZ = new SLMonitorCompat();
    public static boolean LIZIZ;

    public enum ContainerType {
        Lynx("lynx"),
        Web("webview"),
        Unknown("unknown");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ContainerType(String str) {
            this.value = str;
        }
    }

    public enum ViewType {
        Card("card"),
        Popup("popup"),
        Page("page");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ViewType(String str) {
            this.value = str;
        }
    }

    public static void LJIIIIZZ(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C2305671F6s c2305671F6s = C1547190qFu.LIZ;
        c2305671F6s.getClass();
        C2305711F6w c2305711F6w = C2305671F6s.LJFF;
        c2305711F6w.LIZ();
        C950360ajH.LIZ(sessionId, c2305671F6s.LIZIZ);
        c2305711F6w.LIZIZ();
    }

    public static String LJI(Uri uri) {
        String scheme = uri.getScheme();
        if (scheme != null) {
            int iHashCode = scheme.hashCode();
            if (iHashCode != -1772600516) {
                if (iHashCode != 3213448) {
                    if (iHashCode == 99617003 && scheme.equals("https")) {
                        return ContainerType.Web.getValue();
                    }
                } else if (scheme.equals("http")) {
                    return ContainerType.Web.getValue();
                }
            } else if (scheme.equals("lynxview")) {
                return ContainerType.Lynx.getValue();
            }
        }
        String host = uri.getHost();
        if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "lynx", false, 2, (Object) null)) {
            return ContainerType.Lynx.getValue();
        }
        String host2 = uri.getHost();
        if (host2 != null && StringsKt__StringsKt.contains$default((CharSequence) host2, (CharSequence) "web", false, 2, (Object) null)) {
            return ContainerType.Web.getValue();
        }
        return ContainerType.Lynx.getValue();
    }

    public static String LJII(View view) {
        Object objCreateFailure;
        Activity activity;
        Object obj = null;
        try {
            for (Context context = view.getContext(); context != null; context = ((ContextWrapper) context).getBaseContext()) {
                if (context instanceof Activity) {
                    activity = (Activity) context;
                    break;
                }
                if (!(context instanceof ContextWrapper)) {
                    break;
                }
            }
            activity = null;
            if (activity == null) {
                objCreateFailure = null;
            } else {
                objCreateFailure = activity.getClass().getName();
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.mon.sal1.SLMonitorCompat", "getNativePage", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static void LIZ(String sessionId, Function1 block) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(block, "block");
        if (!LIZIZ) {
            return;
        }
        block.invoke(C1547190qFu.LIZ.LIZ(sessionId));
    }

    public static void LIZJ(LynxView lynxView, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        if (!LIZIZ) {
            return;
        }
        SLAnnieXMonitor sLAnnieXMonitorLIZ = C1547190qFu.LIZ.LIZ(sessionId);
        sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.ContainerType, ContainerType.Lynx.getValue());
        if (Intrinsics.areEqual(C1546990qFa.LIZ, "unknown")) {
            String lynxVersion = LynxEnv.inst().getLynxVersion();
            Intrinsics.checkNotNullExpressionValue(lynxVersion, "inst().lynxVersion");
            C1546990qFa.LIZ = lynxVersion;
        }
        sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.LynxVersion, C1546990qFa.LIZ);
        AccessLayerStringField accessLayerStringField = AccessLayerStringField.NativePage;
        LIZ.getClass();
        sLAnnieXMonitorLIZ.LIZIZ(accessLayerStringField, LJII(lynxView));
    }

    public static void LJFF(final WebView webView, String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (!LIZIZ) {
            return;
        }
        final SLAnnieXMonitor sLAnnieXMonitorLIZ = C1547190qFu.LIZ.LIZ(sessionId);
        sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.ContainerType, ContainerType.Web.getValue());
        if (!Intrinsics.areEqual(C1546990qFa.LIZJ, "unknown") && !StringsKt__StringsKt.isBlank(C1546990qFa.LIZJ)) {
            sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.WebEngineVersion, C1546990qFa.LIZJ);
        } else {
            HybridMonitorExecutor.INSTANCE.runOnMain(new Runnable() { // from class: X.0qFS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
                    WebView webView2 = webView;
                    sLMonitorCompat.getClass();
                    String str = "";
                    try {
                        String userAgentString = webView2.getSettings().getUserAgentString();
                        if (userAgentString == null) {
                            userAgentString = "";
                        }
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) userAgentString, "Chrome/", 0, false, 6, (Object) null);
                        if (iIndexOf$default != -1) {
                            iIndexOf$default += 7;
                        }
                        String strSubstring = userAgentString.substring(iIndexOf$default);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strSubstring, new String[]{" "}, false, 0, 6, (Object) null);
                        if (!listSplit$default.isEmpty()) {
                            str = (String) listSplit$default.get(0);
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann1.mon.sal1.SLMonitorCompat", "gwevve", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    Intrinsics.checkNotNullParameter(str, "<set-?>");
                    C1546990qFa.LIZJ = str;
                    sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.WebEngineVersion, str);
                }
            });
        }
        if (Intrinsics.areEqual(C1546990qFa.LIZIZ, "unknown")) {
            HybridMonitorExecutor.INSTANCE.runOnMain(new Runnable() { // from class: X.0qFU
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:10:0x0036  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
                    /*
                        r5 = this;
                        kotlin.Lazy r0 = com.bytedance.android.monitorV2.webview.ttweb.TTUtils.LIZ
                        android.webkit.WebView r4 = r1
                        r3 = 0
                        kotlin.Lazy r0 = com.bytedance.android.monitorV2.webview.ttweb.TTUtils.LIZJ     // Catch: java.lang.Exception -> L27
                        java.lang.Object r2 = r0.getValue()     // Catch: java.lang.Exception -> L27
                        java.lang.reflect.Method r2 = (java.lang.reflect.Method) r2     // Catch: java.lang.Exception -> L27
                        if (r2 == 0) goto L36
                        r0 = 1
                        java.lang.Object[] r1 = new java.lang.Object[r0]     // Catch: java.lang.Exception -> L27
                        r1[r3] = r4     // Catch: java.lang.Exception -> L27
                        r0 = 0
                        java.lang.Object r1 = r2.invoke(r0, r1)     // Catch: java.lang.Exception -> L27
                        java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)     // Catch: java.lang.Exception -> L27
                        java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L27
                        boolean r0 = r1.booleanValue()     // Catch: java.lang.Exception -> L27
                        if (r0 == 0) goto L36
                        goto L39
                    L27:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.a.mon1.we.ttw7.ttu2"
                        java.lang.String r2 = "isttwev"
                        java.lang.String r1 = "java/lang/Exception"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                        com.bytedance.android.monitorV2.util.ExceptionUtil.handleException(r4)
                    L36:
                        java.lang.String r2 = "system"
                        goto L3b
                    L39:
                        java.lang.String r2 = "ttwebview"
                    L3b:
                        X.C1546990qFa.LIZIZ = r2
                        com.bytedance.salamander.anniex.SLAnnieXMonitor r1 = r2
                        com.bytedance.salamander.anniex.AccessLayerStringField r0 = com.bytedance.salamander.anniex.AccessLayerStringField.WebViewType
                        r1.LIZIZ(r0, r2)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1546930qFU.run():void");
                }
            });
        } else {
            sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.WebViewType, C1546990qFa.LIZIZ);
        }
        AccessLayerStringField accessLayerStringField = AccessLayerStringField.NativePage;
        LIZ.getClass();
        sLAnnieXMonitorLIZ.LIZIZ(accessLayerStringField, LJII(webView));
    }

    public static void LJIIIZ(Uri schema, String sessionId, String viewType) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        if (!LIZIZ) {
            return;
        }
        LJIIJ(schema, sessionId, LJI(schema), viewType);
    }

    public static void LIZLLL(String sessionId, SLContainerTiming key, long j) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(key, "key");
        if (LIZIZ && C1547190qFu.LIZ.LIZJ.LIZ) {
            C1547190qFu.LIZ.LIZ(sessionId).LJII(key, j);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077 A[PHI: r1
      0x0077: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v2 java.lang.String), (r1v4 java.lang.String) binds: [B:30:0x0074, B:27:0x006b, B:19:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(long r4, java.lang.String r6, java.lang.String r7) throws java.lang.InterruptedException {
        /*
            java.lang.String r0 = "sessionId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "resFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat.LIZIZ
            if (r0 != 0) goto Lf
            return
        Lf:
            X.1F6s r0 = X.C1547190qFu.LIZ
            com.bytedance.salamander.anniex.SLAnnieXMonitor r3 = r0.LIZ(r6)
            com.bytedance.salamander.anniex.AccessLayerStringField r1 = com.bytedance.salamander.anniex.AccessLayerStringField.GeckoId
            java.lang.String r0 = java.lang.String.valueOf(r4)
            r3.LIZIZ(r1, r0)
            int r0 = r7.hashCode()
            java.lang.String r2 = "unknown"
            switch(r0) {
                case -1994413639: goto L2d;
                case -1848962670: goto L36;
                case -1785310379: goto L41;
                case -1548612125: goto L4c;
                case -318613945: goto L55;
                case -284840886: goto L61;
                case 98349: goto L65;
                case 98230121: goto L6e;
                case 230943795: goto L79;
                default: goto L27;
            }
        L27:
            com.bytedance.salamander.anniex.AccessLayerStringField r0 = com.bytedance.salamander.anniex.AccessLayerStringField.TemplateResType
            r3.LIZIZ(r0, r2)
            return
        L2d:
            java.lang.String r0 = "internalTemplateBundle"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L5e
            goto L27
        L36:
            java.lang.String r0 = "geckoUpdate"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L27
            java.lang.String r2 = "gecko_update"
            goto L27
        L41:
            java.lang.String r0 = "cdnCache"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L27
            java.lang.String r2 = "cdn_cache"
            goto L27
        L4c:
            java.lang.String r1 = "offline"
            boolean r0 = r7.equals(r1)
            if (r0 != 0) goto L77
            goto L27
        L55:
            java.lang.String r0 = "externalTemplateBundle"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L5e
            goto L27
        L5e:
            java.lang.String r2 = "template_bundle"
            goto L27
        L61:
            r7.equals(r2)
            goto L27
        L65:
            java.lang.String r1 = "cdn"
            boolean r0 = r7.equals(r1)
            if (r0 != 0) goto L77
            goto L27
        L6e:
            java.lang.String r1 = "gecko"
            boolean r0 = r7.equals(r1)
            if (r0 != 0) goto L77
            goto L27
        L77:
            r2 = r1
            goto L27
        L79:
            java.lang.String r0 = "buildIn"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L27
            java.lang.String r2 = "builtin"
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat.LJ(long, java.lang.String, java.lang.String):void");
    }

    public static void LJIIJ(Uri schema, String sessionId, String containerType, String str) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        if (!LIZIZ) {
            return;
        }
        SLAnnieXMonitor sLAnnieXMonitorLIZ = C1547190qFu.LIZ.LIZ(sessionId);
        AccessLayerStringField accessLayerStringField = AccessLayerStringField.Schema;
        String string = schema.toString();
        Intrinsics.checkNotNullExpressionValue(string, "schema.toString()");
        sLAnnieXMonitorLIZ.LIZIZ(accessLayerStringField, string);
        sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.SdkVersion, "9.2.0");
        sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.ContainerType, containerType);
        if (str != null) {
            sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.ViewType, str);
        }
        LIZ.getClass();
        try {
            String queryParameter = schema.getQueryParameter("annie_x_url");
            if (queryParameter == null) {
                queryParameter = ExtKt.getCDN(schema, "default_bid");
            }
            objCreateFailure = String.valueOf(queryParameter);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.mon.sal1.SLMonitorCompat", "gur", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str2 = (String) objCreateFailure;
        if (str2 == null) {
            str2 = "";
        }
        sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.Url, str2);
        if (Intrinsics.areEqual(containerType, ContainerType.Lynx.getValue())) {
            sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.LynxVersion, C1546990qFa.LIZ);
        } else {
            sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.WebViewType, C1546990qFa.LIZIZ);
            sLAnnieXMonitorLIZ.LIZIZ(AccessLayerStringField.WebEngineVersion, C1546990qFa.LIZJ);
        }
        sLAnnieXMonitorLIZ.LJIIZILJ(new C1527810pke());
    }

    public static void LIZIZ(String sessionId, SLEndToEndStage stage, SLEndToEndStatus status, SLEndToEndErrorCode sLEndToEndErrorCode, String str) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(status, "status");
        if (LIZIZ && C1547190qFu.LIZ.LIZJ.LIZ) {
            if (sLEndToEndErrorCode != null && str != null) {
                C1547190qFu.LIZ.LIZ(sessionId).LIZLLL(stage, status, sLEndToEndErrorCode, str);
            } else {
                C1547190qFu.LIZ.LIZ(sessionId).LIZJ(stage, status);
            }
        }
    }

    public static void LJIIJJI(SLMonitorCompat sLMonitorCompat, String sessionId, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        sLMonitorCompat.getClass();
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        if (LIZIZ) {
            C1547190qFu.LIZ.LIZ(sessionId).LJIJ(new C1527810pke(), str2, str);
        }
    }
}
