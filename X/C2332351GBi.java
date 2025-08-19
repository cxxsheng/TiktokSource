package X;

import Y.ARunnableS181S0200000_50;
import android.net.Uri;
import android.util.Log;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.pia.core.worker.bridge.BridgeModule;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332351GBi {
    public final C2332391GBm LIZ;
    public Worker LIZIZ;

    public C2332351GBi(C2332391GBm context, C2332321GBf manifest) {
        Object objCreateFailure;
        WebView webView;
        WebSettings settings;
        Intrinsics.checkNotNullParameter(manifest, "manifest");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        if (manifest.LIZLLL) {
            Lazy<Settings> lazy = Settings.LJJIII;
            if (C19869612hv.LIZ().LJIILL()) {
                try {
                    C2332341GBh c2332341GBh = new C2332341GBh();
                    c2332341GBh.LJII = "Prefetch";
                    c2332341GBh.LJFF = context.LJJIFFI;
                    c2332341GBh.LIZ = manifest.LIZ.toString();
                    Uri uri = manifest.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("assets/js/");
                    sb.append(manifest.LIZIZ);
                    sb.append(".pia.worker.js");
                    String string = Uri.withAppendedPath(uri, StringBuilderCache.release(sb)).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "withAppendedPath(publicP…ia.worker.js\").toString()");
                    c2332341GBh.LIZIZ = string;
                    View viewLJI = context.LJI();
                    if ((viewLJI instanceof WebView) && (webView = (WebView) viewLJI) != null && (settings = webView.getSettings()) != null) {
                        settings.getUserAgentString();
                    }
                    c2332341GBh.LIZJ = context;
                    c2332341GBh.LJI = false;
                    objCreateFailure = c2332341GBh.LIZ();
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pi.pag.PrefetchManager", "initializeWorker", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                final C1GC2 c1gc2 = (C1GC2) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
                if (c1gc2 != null) {
                    ThreadUtil.LIZ().post(new Runnable() { // from class: X.1GBt
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object objCreateFailure2;
                            C2332351GBi c2332351GBi = this.a;
                            try {
                                objCreateFailure2 = new Worker(c1gc2);
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.pi.pag.PrefetchManager$initializeWorker$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            final C2332351GBi c2332351GBi2 = this.a;
                            if (Result.m1873isSuccessimpl(objCreateFailure2)) {
                                Worker worker = (Worker) objCreateFailure2;
                                worker.LIZJ("!function(){var e=globalThis.NativeModules,t=e.get(\"BaseModule\");globalThis.location={href:t.getHref()},globalThis.navigator={userAgent:t.getUserAgent()},globalThis.NativeModules={get:function(l){var a=e.get(l);return\"BaseModule\"==l?Object.assign(a,{storeNSRHtml:function(e){t.terminateWithResult({html:e})}}):a}}}();");
                                worker.LJIILJJIL.registerModule("bridge", BridgeModule.class, worker.LJIILLIIL);
                                worker.LJI();
                                worker.LJFF(new InterfaceC1508420pFN() { // from class: X.1GCF
                                    @Override // X.InterfaceC1508420pFN
                                    public final void accept(Object obj) {
                                        String str = (String) obj;
                                        c2332351GBi2.LIZ.LJIIIZ.LIZIZ("prefetch", 1001, str);
                                        C1GCT c1gct = c2332351GBi2.LIZ.LJJI;
                                        JsonObject jsonObject = new JsonObject();
                                        jsonObject.addProperty("error", str);
                                        c1gct.LIZ(jsonObject, "pia.onWorkerError");
                                    }
                                });
                                worker.LIZJ.LIZJ(new C2332771GCy(new InterfaceC1508420pFN() { // from class: X.1GCS
                                    @Override // X.InterfaceC1508420pFN
                                    public final void accept(Object obj) {
                                        C1GCT c1gct = c2332351GBi2.LIZ.LJJI;
                                        JsonObject jsonObject = new JsonObject();
                                        jsonObject.addProperty("data", (String) obj);
                                        c1gct.LIZ(jsonObject, "pia.onWorkerMessage");
                                    }
                                }, worker));
                                C1GCJ c1gcj = c2332351GBi2.LIZ.LJIIZILJ;
                                C1GCE c1gce = new C1GCE() { // from class: X.1GCK
                                    @Override // X.C1GCE
                                    public final void LIZ() {
                                        JsonObject jsonObject = new JsonObject();
                                        jsonObject.add("timing", this.LIZ);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("on page ready: ");
                                        sb2.append(jsonObject);
                                        C1GBK.LJII(StringBuilderCache.release(sb2));
                                        c2332351GBi2.LIZ.LJJI.LIZ(jsonObject, "pia.onPageReady");
                                    }
                                };
                                c1gcj.getClass();
                                ThreadUtil.LIZLLL(new ARunnableS181S0200000_50(c1gcj, c1gce, 16));
                            }
                            C2332351GBi c2332351GBi3 = this.a;
                            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                            if (thM1869exceptionOrNullimpl != null) {
                                c2332351GBi3.LIZ.LJIIIZ.LIZIZ("prefetch", 1003, Log.getStackTraceString(thM1869exceptionOrNullimpl));
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                objCreateFailure2 = null;
                            }
                            c2332351GBi.LIZIZ = (Worker) objCreateFailure2;
                        }
                    });
                }
            }
        }
    }
}
