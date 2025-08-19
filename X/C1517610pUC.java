package X;

import Y.ACallableS14S1100000_23;
import Y.ACallableS57S0300000_23;
import Y.ACallableS7S2000000_31;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import bolts.Task;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.webview.TTLiveWebViewMonitorDefault;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.kit.bridge.BridgeRegistry;
import com.bytedance.ies.security.processor.AbstractApiProcessor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pUC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517610pUC extends AbstractApiProcessor {
    public static final C1517610pUC LIZ = new C1517610pUC();
    public static final C1525350pgg LIZIZ = C1525350pgg.LIZ;
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"FrameLayout", "CoordinatorLayout", "LinearLayout", "RelativeLayout"});

    @Override // X.InterfaceC1525320pgd
    public final InterfaceC1525320pgd getChain() {
        return LIZIZ;
    }

    @Override // com.bytedance.ies.security.processor.AbstractApiProcessor, X.InterfaceC1525290pga
    public final Pair LIZ(final LynxView lynxView, final String str) {
        Object tag;
        final String str2;
        if (lynxView != null) {
            tag = lynxView.getTag(R.id.csi);
        } else {
            tag = null;
        }
        final boolean zAreEqual = Intrinsics.areEqual("bullet", tag);
        if (str == null) {
            str2 = "AndroidNotSet";
        } else {
            str2 = str;
        }
        Task.callInBackground(new Callable() { // from class: X.0ptb
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                String str3;
                if (zAreEqual) {
                    str3 = "bullet_new";
                } else {
                    str3 = "others";
                }
                C1GXQ c1gxq = new C1GXQ("bdx_monitor_container_coverage_lynx_pv");
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("template_url", str2);
                jSONObject.put("container_type", str3);
                c1gxq.LIZLLL = jSONObject;
                c1gxq.LJIIIZ = true;
                c1gxq.LIZ = str2;
                c1gxq.LJIIJ = new TTLiveWebViewMonitorDefault();
                HybridMonitor.getInstance().customReport(c1gxq.LIZ());
                return Unit.INSTANCE;
            }
        });
        C017Q.LIZ.getClass();
        if (!C017Q.LIZ()) {
            return super.LIZ(lynxView, str);
        }
        Task.callInBackground(new Callable() { // from class: X.0cNe
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Object objCreateFailure;
                String canonicalName;
                Context context;
                String str3 = str;
                LynxView lynxView2 = lynxView;
                boolean z = zAreEqual;
                try {
                    Uri uri = Uri.parse(str3);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("action", "load_url");
                    if (lynxView2 != null) {
                        canonicalName = lynxView2.getClass().getCanonicalName();
                    } else {
                        canonicalName = null;
                    }
                    jSONObject.put("container", canonicalName);
                    if (z) {
                        jSONObject.put("type", "bullet");
                    } else {
                        jSONObject.put("type", "others");
                    }
                    C1517610pUC c1517610pUC = C1517610pUC.LIZ;
                    if (lynxView2 != null) {
                        context = lynxView2.getContext();
                    } else {
                        context = null;
                    }
                    c1517610pUC.getClass();
                    C1517610pUC.LIZIZ(context, jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("url", str3);
                    jSONObject2.put("host", uri.getHost());
                    ApmAgent.monitorEvent("hybrid_security_monitor", jSONObject, null, jSONObject2);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.sec.pro13.DouyinProvider$DouyinMonitorProcessor$onLoadTemplateUrl$1", "call-xLWZpok", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                return Result.m1865boximpl(objCreateFailure);
            }
        });
        return super.LIZ(lynxView, str);
    }

    public static ArrayList LIZJ(C1517610pUC c1517610pUC, View view) {
        c1517610pUC.getClass();
        ArrayList arrayList = new ArrayList();
        if (view != null) {
            arrayList.add(view.getClass().getSimpleName());
            Object parent = view.getParent();
            Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
            int i = 0;
            while (parent instanceof View) {
                String simpleName = parent.getClass().getSimpleName();
                if (!LIZJ.contains(simpleName)) {
                    arrayList.add(simpleName);
                }
                if (arrayList.size() >= 3) {
                    break;
                }
                parent = ((View) parent).getParent();
                Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
                i++;
                if (i >= 10) {
                    break;
                }
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.ies.security.processor.AbstractApiProcessor, com.bytedance.ies.security.processor.ILoadURLProcessor
    public final String onLoadUrl(WebView webView, String str) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        if (str != null) {
            C1517610pUC c1517610pUC = LIZ;
            String name = webView.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            c1517610pUC.getClass();
            Task.callInBackground(new ACallableS7S2000000_31(str, name, 1));
        }
        C017Q.LIZ.getClass();
        if (!C017Q.LIZ()) {
            return super.onLoadUrl(webView, str);
        }
        if (str != null && !StringsKt__StringsJVMKt.startsWith$default(str, "http", false, 2, null)) {
            return super.onLoadUrl(webView, str);
        }
        Task.callInBackground(new ACallableS14S1100000_23(webView, str, 0));
        return super.onLoadUrl(webView, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r14, org.json.JSONObject r15) throws org.json.JSONException {
        /*
            r5 = 0
            if (r14 == 0) goto Lc2
            boolean r0 = r14 instanceof android.content.MutableContextWrapper
            if (r0 == 0) goto Ld
            android.content.ContextWrapper r14 = (android.content.ContextWrapper) r14
            android.content.Context r14 = r14.getBaseContext()
        Ld:
            boolean r0 = r14 instanceof android.app.Activity
            if (r0 == 0) goto La6
            if (r14 == 0) goto La6
            r2 = r14
            android.app.Activity r2 = (android.app.Activity) r2
            android.content.Intent r1 = r2.getIntent()
            if (r1 == 0) goto Lbe
            java.lang.String r0 = "key_calling_context"
            java.lang.String r8 = r1.getStringExtra(r0)
            if (r8 == 0) goto Lbf
            java.lang.String r0 = ","
            java.lang.String[] r9 = new java.lang.String[]{r0}
            r10 = 0
            r12 = 6
            r13 = 0
            r11 = r10
            java.util.List r1 = kotlin.text.StringsKt.split$default(r8, r9, r10, r11, r12, r13)
        L32:
            r6 = 1
            r7 = 0
            if (r1 == 0) goto Lbc
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto Lbc
            java.lang.Object r4 = kotlin.collections.CollectionsKt.last(r1)
        L40:
            android.content.Intent r1 = r2.getIntent()
            if (r1 == 0) goto Lba
            java.lang.String r0 = "sec_link_scene"
            java.lang.String r0 = r1.getStringExtra(r0)
            if (r0 == 0) goto Lba
            r1 = 1
        L4f:
            java.lang.String r0 = "nonactive"
            r15.put(r0, r1)
            android.content.Intent r1 = r2.getIntent()
            if (r1 == 0) goto Lb8
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = r1.getStringExtra(r0)
        L60:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            java.lang.String r3 = "scene"
            if (r0 != 0) goto La7
            r15.put(r3, r1)
        L6b:
            java.lang.Class r0 = r14.getClass()
            java.lang.String r3 = r0.getCanonicalName()
            java.lang.String r0 = "lastPage"
            r15.put(r0, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r8)
            r0 = 44
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "stack"
            r15.put(r0, r1)
            java.lang.String r0 = "landing"
            r15.put(r0, r3)
            android.content.Intent r0 = r2.getIntent()
            if (r0 == 0) goto La6
            android.net.Uri r1 = r0.getData()
            if (r1 == 0) goto La6
            java.lang.String r0 = "uri"
            r15.put(r0, r1)
        La6:
            return
        La7:
            if (r8 == 0) goto L6b
            java.lang.String r1 = "DeepLink"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r8, r1, r7, r0, r5)
            if (r0 != r6) goto L6b
            java.lang.String r0 = "deeplink"
            r15.put(r3, r0)
            goto L6b
        Lb8:
            r1 = r5
            goto L60
        Lba:
            r1 = 0
            goto L4f
        Lbc:
            r4 = r8
            goto L40
        Lbe:
            r8 = r5
        Lbf:
            r1 = r5
            goto L32
        Lc2:
            r14 = r5
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1517610pUC.LIZIZ(android.content.Context, org.json.JSONObject):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0092 A[PHI: r3 r5
      0x0092: PHI (r3v1 boolean) = (r3v4 boolean), (r3v5 boolean) binds: [B:16:0x003f, B:36:0x008d] A[DONT_GENERATE, DONT_INLINE]
      0x0092: PHI (r5v1 java.lang.String) = (r5v3 java.lang.String), (r5v5 java.lang.String) binds: [B:16:0x003f, B:36:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00aa  */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.ies.web.jsbridge2.AbstractBridge r8, com.bytedance.ies.web.jsbridge2.Js2JavaCall r9) {
        /*
            r7 = this;
            X.C1249220iVJ.LIZ(r8, r9)     // Catch: java.lang.Throwable -> L9
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L9
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L9
            goto L1c
        L9:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.sec.pro13.dou49"
            java.lang.String r2 = "hcal"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L1c:
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
            java.lang.String r6 = ""
            r4.element = r6
            if (r8 == 0) goto Laa
            android.view.View r1 = r8.getHybridView()
            if (r1 == 0) goto Laa
            boolean r0 = r1 instanceof android.webkit.WebView
            if (r0 == 0) goto L7f
            android.webkit.WebView r1 = (android.webkit.WebView) r1
            java.lang.String r0 = r1.getUrl()
            if (r0 != 0) goto L3a
            r0 = r6
        L3a:
            r4.element = r0
            java.lang.String r5 = "webview"
        L3e:
            r3 = 0
            if (r8 != 0) goto L92
            r2 = r6
        L42:
            if (r9 == 0) goto L49
            java.lang.String r0 = r9.methodName
            if (r0 == 0) goto L49
            r6 = r0
        L49:
            com.bytedance.timon.douyin.IUITrackerService r1 = com.bytedance.timon.douyin.service.UITrackerServiceImpl.LIZ()
            java.lang.String r0 = "getService(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            T r0 = r4.element
            java.lang.String r0 = (java.lang.String) r0
            r1.collectJSBInfo(r0, r5, r6, r2)
            if (r3 == 0) goto L73
            if (r9 == 0) goto L73
            java.lang.String r3 = r9.methodName
            if (r3 == 0) goto L73
            X.0pUC r0 = X.C1517610pUC.LIZ
            T r2 = r4.element
            java.lang.String r2 = (java.lang.String) r2
            r0.getClass()
            Y.ACallableS7S2000000_31 r1 = new Y.ACallableS7S2000000_31
            r0 = 0
            r1.<init>(r2, r3, r0)
            bolts.Task.callInBackground(r1)
        L73:
            X.017Q r0 = X.C017Q.LIZ
            r0.getClass()
            boolean r0 = X.C017Q.LIZ()
            if (r0 != 0) goto Lac
            return
        L7f:
            boolean r0 = r1 instanceof com.lynx.tasm.LynxView
            if (r0 == 0) goto L9b
            com.lynx.tasm.LynxView r1 = (com.lynx.tasm.LynxView) r1
            java.lang.String r0 = r1.getTemplateUrl()
            if (r0 != 0) goto L8d
            java.lang.String r0 = "LiveLynx"
        L8d:
            r4.element = r0
            r3 = 1
            java.lang.String r5 = "lynx"
        L92:
            java.lang.Class r0 = r8.getClass()
            java.lang.String r2 = r0.getName()
            goto L42
        L9b:
            boolean r0 = r1 instanceof X.InterfaceC1517620pUD
            if (r0 == 0) goto Laa
            X.0pUD r1 = (X.InterfaceC1517620pUD) r1
            java.lang.String r0 = r1.getUrl()
            r4.element = r0
            java.lang.String r5 = "latchview"
            goto L3e
        Laa:
            r5 = r6
            goto L3e
        Lac:
            Y.ACallableS61S0300000_31 r1 = new Y.ACallableS61S0300000_31
            r0 = 0
            r1.<init>(r8, r4, r9, r0)
            bolts.Task.callInBackground(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1517610pUC.LJ(com.bytedance.ies.web.jsbridge2.AbstractBridge, com.bytedance.ies.web.jsbridge2.Js2JavaCall):void");
    }

    public final void LIZLLL(BridgeRegistry bridgeRegistry, List<String> list, JSONObject jSONObject) {
        C017Q.LIZ.getClass();
        if (!C017Q.LIZ()) {
            return;
        }
        Task.callInBackground(new ACallableS57S0300000_23(bridgeRegistry, list, jSONObject, 0));
    }
}
