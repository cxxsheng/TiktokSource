package X;

import android.view.View;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Cjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326220Cjp implements IECLiveHybridCallback {
    public static final /* synthetic */ int d = 0;
    public final C326210Cjo a;
    public final long b;
    public IECLiveHybridComponent c;

    public final void LIZJ() {
        IECLiveHybridComponent iECLiveHybridComponent = this.c;
        if (iECLiveHybridComponent != null) {
            iECLiveHybridComponent.release();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPLynxCard release schema: ");
        sb.append(this.a.LIZ);
        C492501pA.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005c A[Catch: Exception -> 0x0080, TryCatch #0 {Exception -> 0x0080, blocks: (B:5:0x0028, B:8:0x0036, B:10:0x003c, B:12:0x004f, B:13:0x0052, B:15:0x005c, B:17:0x006f, B:18:0x0072), top: B:34:0x0028 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws org.json.JSONException {
        /*
            r17 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "PDPLynxCard start to load from schema: "
            r1.append(r0)
            r2 = r17
            X.0Cjo r0 = r2.a
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C492501pA.LIZ(r0)
            java.lang.String r6 = "1"
            X.0Cjo r0 = r2.a
            java.lang.String r5 = r0.LIZ
            boolean r1 = X.C337620D5h.LIZJ(r5)
            r0 = 0
            if (r1 == 0) goto Lda
            if (r5 == 0) goto Lda
            android.net.Uri r3 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L80
            java.lang.String r1 = "url"
            java.lang.String r3 = r3.getQueryParameter(r1)     // Catch: java.lang.Exception -> L80
            java.lang.String r4 = "disable_host_jsb_method"
            if (r3 == 0) goto L5c
            boolean r1 = X.C337620D5h.LIZJ(r3)     // Catch: java.lang.Exception -> L80
            if (r1 == 0) goto L5c
            android.net.Uri r1 = android.net.Uri.parse(r3)     // Catch: java.lang.Exception -> L80
            android.net.Uri$Builder r3 = r1.buildUpon()     // Catch: java.lang.Exception -> L80
            X.02YQ r1 = X.C02YQ.LIZ     // Catch: java.lang.Exception -> L80
            r1.getClass()     // Catch: java.lang.Exception -> L80
            boolean r1 = X.C02YQ.LIZ()     // Catch: java.lang.Exception -> L80
            if (r1 == 0) goto L52
            r3.appendQueryParameter(r4, r6)     // Catch: java.lang.Exception -> L80
        L52:
            android.net.Uri r1 = r3.build()     // Catch: java.lang.Exception -> L80
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Exception -> L80
            if (r7 != 0) goto L8f
        L5c:
            android.net.Uri r1 = android.net.Uri.parse(r5)     // Catch: java.lang.Exception -> L80
            android.net.Uri$Builder r3 = r1.buildUpon()     // Catch: java.lang.Exception -> L80
            X.02YQ r1 = X.C02YQ.LIZ     // Catch: java.lang.Exception -> L80
            r1.getClass()     // Catch: java.lang.Exception -> L80
            boolean r1 = X.C02YQ.LIZ()     // Catch: java.lang.Exception -> L80
            if (r1 == 0) goto L72
            r3.appendQueryParameter(r4, r6)     // Catch: java.lang.Exception -> L80
        L72:
            android.net.Uri r1 = r3.build()     // Catch: java.lang.Exception -> L80
            java.lang.String r7 = r1.toString()     // Catch: java.lang.Exception -> L80
            java.lang.String r1 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r1)     // Catch: java.lang.Exception -> L80
            goto L8f
        L80:
            r5 = move-exception
            java.lang.String r4 = "c.b.a.sh.anc1.lyn19.pdp17"
            java.lang.String r3 = "lolyv"
            java.lang.String r1 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r4, r3, r1, r6)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r5)
            java.lang.String r7 = ""
        L8f:
            X.0Cjo r1 = r2.a
            org.json.JSONObject r4 = r1.LIZLLL
            if (r4 == 0) goto Ldf
            com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager r1 = com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager.LIZ
            r1.getClass()
            java.lang.String r3 = com.bytedance.android.shopping.anchorv4.data.AnchorV4DataManager.LJ
            java.lang.String r1 = "identifier"
            r4.put(r1, r3)
        La1:
            X.0Cjo r1 = r2.a
            r1.getClass()
            X.0Cjo r1 = r2.a
            android.content.Context r6 = r1.LIZIZ
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            java.lang.String r1 = "module_param"
            r3.put(r1, r4)
            java.lang.String r1 = "mob_data"
            r3.put(r1, r0)
            java.util.Map r8 = X.C396401Zf.LIZIZ(r3)
            X.0Cjo r0 = r2.a
            android.view.ViewGroup r9 = r0.LIZJ
            r15 = 0
            r14 = 0
            r10 = r2
            com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil$HybridType r11 = com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil.HybridType.LYNX
            boolean r0 = r6 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Ldd
            r0 = r6
            androidx.core.app.ComponentActivity r0 = (androidx.core.app.ComponentActivity) r0
            if (r0 == 0) goto Ldd
            androidx.lifecycle.Lifecycle r12 = r0.getLifecycle()
        Ld3:
            r13 = 1
            r16 = r15
            com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent r0 = com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil.createLiveHybridComponent(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Lda:
            r2.c = r0
            return
        Ldd:
            r12 = r15
            goto Ld3
        Ldf:
            r4 = r0
            goto La1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C326220Cjp.LIZIZ():void");
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onFirstScreen(View view) {
        IECLiveHybridCallback.DefaultImpls.onFirstScreen(this, view);
    }

    public C326220Cjp(C326210Cjo param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        this.b = System.currentTimeMillis();
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onRuntimeReady(View lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        IECLiveHybridCallback.DefaultImpls.onRuntimeReady(this, lynxView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPLynxCard onRuntimeReady on ");
        sb.append(this.a.LIZ);
        C492501pA.LIZ(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onLoadSuccess(View lynxView) {
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        IECLiveHybridCallback.DefaultImpls.onLoadSuccess(this, lynxView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPLynxCard load success on schema: ");
        sb.append(this.a.LIZ);
        C492501pA.LIZ(StringBuilderCache.release(sb));
        LIZ("");
        InterfaceC326240Cjr interfaceC326240Cjr = this.a.LJFF;
        if (interfaceC326240Cjr != null) {
            interfaceC326240Cjr.LIZ(this.c, this);
        }
    }

    public final void LIZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPLynxCard card load total time: ");
        sb.append(jCurrentTimeMillis - this.b);
        C492501pA.LIZ(StringBuilderCache.release(sb));
        if (str != null && C337620D5h.LIZJ(str)) {
            ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
            JSONObject jSONObject = ECHybridGsonUtilKt.toJSONObject(this.a);
            AnchorV4DataManager.LIZ.getClass();
            ECProcessMonitor.LJIIJ(eCProcessMonitor, "ec_product_detail", "preload_pdp_lynx_card", str, null, jSONObject, null, AnchorV4DataManager.LJ, 84);
        }
        ECProcessMonitor eCProcessMonitor2 = ECProcessMonitor.LIZ;
        long j = jCurrentTimeMillis - this.b;
        JSONObject jSONObject2 = ECHybridGsonUtilKt.toJSONObject(this.a);
        eCProcessMonitor2.getClass();
        ECProcessMonitor.LJIIIIZZ("ec_product_detail", "preload_pdp_lynx_card", j, null, jSONObject2);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onLoadFailed(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onLoadFailed(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onPageFinished(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onPageFinished(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onPageStart(View view, String str) {
        IECLiveHybridCallback.DefaultImpls.onPageStart(this, view, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onTemplateLoaded(View view, boolean z) {
        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final boolean onFallback(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        LIZLLL(i, errorMessage);
        return IECLiveHybridCallback.DefaultImpls.onFallback(this, i, errorMessage);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onInnerFallback(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        IECLiveHybridCallback.DefaultImpls.onInnerFallback(this, i, errorMessage);
        LIZLLL(i, errorMessage);
    }

    public final void LIZLLL(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPLynxCard load failed on schema: ");
        sb.append(this.a.LIZ);
        C492501pA.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lynx card load fail, errorCode=");
        sb2.append(i);
        sb2.append(", errorMessage=");
        sb2.append(str);
        LIZ(StringBuilderCache.release(sb2));
        InterfaceC326240Cjr interfaceC326240Cjr = this.a.LJFF;
        if (interfaceC326240Cjr != null) {
            interfaceC326240Cjr.onLoadFailed();
        }
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onReceivedError(View view, String str, String str2) {
        IECLiveHybridCallback.DefaultImpls.onReceivedError(this, view, str, str2);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final void onTemplateLoaded(View view, boolean z, String str) {
        IECLiveHybridCallback.DefaultImpls.onTemplateLoaded(this, view, z, str);
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridCallback
    public final boolean enableInvoke(String str, JSONObject jSONObject, String str2) {
        return IECLiveHybridCallback.DefaultImpls.enableInvoke(this, str, jSONObject, str2);
    }
}
