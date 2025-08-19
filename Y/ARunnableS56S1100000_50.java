package Y;

import X.C0I8K;
import X.C0WA5;
import X.C1510430pIc;
import X.C1G1G;
import X.C1GB4;
import X.C1GB5;
import X.C1GBB;
import X.C1GBK;
import X.C2332181GAr;
import X.C2332381GBl;
import X.C2332391GBm;
import android.view.View;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.bridge.channel.WebViewPort;
import com.bytedance.pia.core.plugins.StreamingPlugin;
import com.bytedance.pia.core.tracing.EventName;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ARunnableS56S1100000_50 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS56S1100000_50 aRunnableS56S1100000_50) {
        HunterContainerView view = (HunterContainerView) aRunnableS56S1100000_50.l1;
        String str = aRunnableS56S1100000_50.s0;
        Intrinsics.checkNotNullParameter(view, "$view");
        view.LJIILLIIL(str);
    }

    public static final void run$0(ARunnableS56S1100000_50 aRunnableS56S1100000_50) {
        C2332381GBl c2332381GBl = (C2332381GBl) aRunnableS56S1100000_50.l1;
        String str = aRunnableS56S1100000_50.s0;
        c2332381GBl.getClass();
        C1G1G<Set<PiaMethod<?, ?>>> c1g1g = C1GBB.LJII;
        c2332381GBl.LIZLLL(c1g1g);
        C1GB5 c1gb5 = C1GB4.LIZ;
        C1G1G<Set<PiaMethod<?, ?>>> c1g1g2 = c1gb5.LIZIZ(str).LJFF;
        if (c1g1g2 != c1g1g) {
            c2332381GBl.LIZLLL(c1g1g2);
        }
        List<C1G1G<C0WA5>> list = C1GBB.LJI;
        c2332381GBl.LJ(list);
        List<C1G1G<C0WA5>> list2 = c1gb5.LIZIZ(str).LIZLLL;
        if (list2 != list) {
            c2332381GBl.LJ(list2);
        }
    }

    public static final void run$2(ARunnableS56S1100000_50 aRunnableS56S1100000_50) {
        WebViewPort webViewPort = (WebViewPort) aRunnableS56S1100000_50.l1;
        String str = aRunnableS56S1100000_50.s0;
        WebView webView = webViewPort.LIZLLL.get();
        if (webView != null) {
            StringBuilder sb = new StringBuilder("(function(n){var i=window.pia_bridge,o=i&&i.onmessage;o&&\"function\"==typeof o&&o(n)})");
            C0I8K.LIZ(str, sb);
            String script = sb.toString();
            Intrinsics.checkNotNullParameter(script, "script");
            webView.evaluateJavascript(script, new C1510430pIc(null));
        }
    }

    public static final void run$3(ARunnableS56S1100000_50 aRunnableS56S1100000_50) {
        StreamingPlugin streamingPlugin = (StreamingPlugin) aRunnableS56S1100000_50.l1;
        String str = aRunnableS56S1100000_50.s0;
        View viewLJI = streamingPlugin.LIZIZ.LJI();
        if (viewLJI instanceof WebView) {
            C1GBK.LJFF("[Streaming] appendChunkByBridge by evaluate JavaScript.");
            StringBuilder sb = new StringBuilder("(function(_){function n(_){if(!window.__PAGE_FINISH__){window.__PIA_DEV__&&console.log(_);var n=document.createRange();n.selectNode(document.body);var e=n.createContextualFragment(_);document.body.appendChild(e)}}window.__pia_chunks__||(window.__pia_chunks__=[]),window.__pia_chunks__.push(_),function _(){if(\"undefined\"!=typeof document&&\"complete\"===document.readyState){if(window.__pia_chunks__)for(var e=0;e<window.__pia_chunks__.length;e++)n(window.__pia_chunks__[e]);window.__pia_chunks__=[]}else setTimeout(_,50)}()})");
            C0I8K.LIZ(str, sb);
            sb.append(";");
            WebView webView = (WebView) viewLJI;
            String script = sb.toString();
            Intrinsics.checkNotNullParameter(script, "script");
            if (webView != null) {
                webView.evaluateJavascript(script, new C1510430pIc(null));
            }
        }
    }

    public static final void run$4(ARunnableS56S1100000_50 aRunnableS56S1100000_50) {
        String str = aRunnableS56S1100000_50.s0;
        FutureTask<C2332391GBm> futureTask = (FutureTask) aRunnableS56S1100000_50.l1;
        try {
            ConcurrentHashMap<String, FutureTask<C2332391GBm>> concurrentHashMap = C2332181GAr.LIZ;
            if (concurrentHashMap.get(str) == futureTask) {
                concurrentHashMap.remove(str);
                C2332391GBm c2332391GBm = futureTask.get();
                if (c2332391GBm != null) {
                    c2332391GBm.release();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.ru.pia5", "lambda$warmup$3", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static final void run$5(ARunnableS56S1100000_50 aRunnableS56S1100000_50) {
        Worker worker = (Worker) aRunnableS56S1100000_50.l1;
        String str = aRunnableS56S1100000_50.s0;
        worker.getClass();
        worker.LJIIIIZZ(EventName.WorkerExecuteStart).LIZ();
        worker.LJIIZILJ.LJIJ.LIZIZ("NPS");
        worker.LJIILIIL.evaluateJavaScript(str, worker.LJIIIIZZ.toString());
        worker.LJIILIIL.evaluateJavaScript("if(typeof globalThis.__activate==='function'){globalThis.__activate();}");
        worker.LJIJJLI = Worker.Status.Ready;
    }

    public ARunnableS56S1100000_50(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
