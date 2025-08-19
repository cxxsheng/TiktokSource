package Y;

import X.C0I8K;
import X.C1140840fgV;
import X.C1510430pIc;
import X.C1FE1;
import X.C1G0W;
import X.C1G1M;
import X.C1GBK;
import X.C1GBN;
import X.C1GBO;
import X.C1GC9;
import X.C1GCJ;
import X.C1GCR;
import X.C1GCT;
import X.C1GCU;
import X.C1GDC;
import X.C1GDN;
import X.C1GDP;
import X.C21313918Mk;
import X.C2219421Bmz;
import X.C2312531FXc;
import X.C2312551FXe;
import X.C2319531Fk4;
import X.C2319721FkN;
import X.C2319901Fkf;
import X.C2320111Fl0;
import X.C2333691GGm;
import X.C2333701GGn;
import X.C817760Vvn;
import X.InterfaceC1508420pFN;
import X.InterfaceC2332831GDe;
import Y.ARunnableS181S0200000_50;
import Y.ARunnableS56S1100000_50;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ad.sdk.api.image.IAdImageDownloadListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.ies.hunter.bullet.HunterBulletDelegate;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.photodraweeview.ZoomableControllerImp;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.bridge.channel.WebViewPort;
import com.bytedance.pia.core.bridge.protocol.ProtocolMessage;
import com.bytedance.pia.core.plugins.ManifestPlugin;
import com.bytedance.pia.core.plugins.StreamingPlugin;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.datasource.DataSource;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.structures.SAMICoreProperty;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.plugin.mira.MiraPluginServiceImpl;
import com.ss.android.ugc.aweme.ui.ToastOpt;
import com.ss.avframework.utils.AVLog;
import com.ss.bytertc.engine.utils.IAudioFrame;
import java.lang.reflect.Array;
import java.nio.ShortBuffer;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class ARunnableS181S0200000_50 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void run$5(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        ((MiraPluginServiceImpl) aRunnableS181S0200000_50.l0).lambda$install$4((C2219421Bmz) aRunnableS181S0200000_50.l1);
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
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
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$14(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        C2333701GGn c2333701GGn = (C2333701GGn) aRunnableS181S0200000_50.l0;
        c2333701GGn.LIZ.invalidateAll((List) aRunnableS181S0200000_50.l1);
    }

    public static final void run$15(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        C2333691GGm c2333691GGm = (C2333691GGm) aRunnableS181S0200000_50.l0;
        c2333691GGm.LIZ.invalidateAll((List) aRunnableS181S0200000_50.l1);
    }

    public static final void run$18(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        ((C1FE1) aRunnableS181S0200000_50.l0).LIZ((UIAnnotationErrorCode) aRunnableS181S0200000_50.l1);
    }

    public static final void run$0(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        C1G1M c1g1m = (C1G1M) aRunnableS181S0200000_50.l0;
        Context context = (Context) aRunnableS181S0200000_50.l1;
        c1g1m.getClass();
        ToastOpt.LIZJ(R.string.__res_0x7f110531, new AObjectS755S0100000_50(context, 0), context);
        C1140840fgV.LIZIZ(C817760Vvn.LJFF(R.string.__res_0x7f110531));
    }

    public static final void run$1(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        IAdImageDownloadListener iAdImageDownloadListener = (IAdImageDownloadListener) aRunnableS181S0200000_50.l0;
        DataSource dataSource = (DataSource) aRunnableS181S0200000_50.l1;
        if (iAdImageDownloadListener != null) {
            if (dataSource != null) {
                Throwable failureCause = dataSource.getFailureCause();
                if (failureCause != null) {
                    failureCause.getMessage();
                }
                dataSource.getFailureCause();
            }
            iAdImageDownloadListener.onFailed();
        }
    }

    public static final void run$10(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        HunterBulletDelegate this$0 = (HunterBulletDelegate) aRunnableS181S0200000_50.l0;
        Uri it = (Uri) aRunnableS181S0200000_50.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "$it");
        Bundle bundleLJI = this$0.LJI;
        if (bundleLJI == null) {
            bundleLJI = this$0.LJI();
        }
        this$0.LJIIIIZZ(it, bundleLJI);
    }

    public static final void run$12(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        C1GCR c1gcr = (C1GCR) aRunnableS181S0200000_50.l0;
        WebView webView = (WebView) aRunnableS181S0200000_50.l1;
        c1gcr.getClass();
        webView.addJavascriptInterface(c1gcr, "pia_props");
    }

    public static final void run$19(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        ZoomableControllerImp zoomableControllerImp = (ZoomableControllerImp) aRunnableS181S0200000_50.l0;
        Runnable runnable = (Runnable) aRunnableS181S0200000_50.l1;
        zoomableControllerImp.y = false;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static final void run$6(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        C1GC9 c1gc9 = (C1GC9) aRunnableS181S0200000_50.l0;
        PiaMethod piaMethod = (PiaMethod) aRunnableS181S0200000_50.l1;
        c1gc9.getClass();
        if (!TextUtils.isEmpty(piaMethod.LIZ)) {
            ((HashMap) c1gc9.LIZ).put(piaMethod.LIZ, piaMethod);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1GD4] */
    public static final void run$7(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        final C1GCT c1gct = (C1GCT) aRunnableS181S0200000_50.l0;
        final InterfaceC2332831GDe interfaceC2332831GDe = (InterfaceC2332831GDe) aRunnableS181S0200000_50.l1;
        c1gct.LJFF = interfaceC2332831GDe;
        C1GCU<JsonObject> c1gcu = c1gct.LJ;
        Objects.requireNonNull(interfaceC2332831GDe);
        c1gcu.LIZJ(new InterfaceC1508420pFN() { // from class: X.1GDf
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                interfaceC2332831GDe.LIZIZ((JsonObject) obj);
            }
        });
        interfaceC2332831GDe.LIZ(new InterfaceC1508420pFN() { // from class: X.1GD4
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                C1GCT c1gct2 = c1gct;
                c1gct2.getClass();
                ThreadUtil.LIZJ(new ARunnableS181S0200000_50(c1gct2, (JsonObject) obj, 8));
            }
        });
    }

    public static final void run$16(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        C1GCJ c1gcj = (C1GCJ) aRunnableS181S0200000_50.l0;
        C1GDP c1gdp = (C1GDP) aRunnableS181S0200000_50.l1;
        Iterator it = ((CopyOnWriteArrayList) c1gcj.LIZ).iterator();
        while (it.hasNext()) {
            c1gdp.accept(it.next());
            if (c1gdp.isFinished()) {
                break;
            }
        }
        if (!c1gdp.isFinished()) {
            ((HashSet) c1gcj.LIZIZ).add(c1gdp);
        }
    }

    public static final void run$17(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        Worker worker = (Worker) aRunnableS181S0200000_50.l0;
        Throwable th = (Throwable) aRunnableS181S0200000_50.l1;
        if (th == null) {
            worker.LIZIZ.LIZ("Load resource failed.");
        } else {
            C1GCU<String> c1gcu = worker.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Load resource failed, error: ");
            sb.append(th.getMessage());
            c1gcu.LIZ(StringBuilderCache.release(sb));
        }
        worker.LJIILIIL.terminate();
    }

    public static final void run$3(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        C2312551FXe c2312551FXe = (C2312551FXe) aRunnableS181S0200000_50.l0;
        Animatable animatable = (Animatable) aRunnableS181S0200000_50.l1;
        c2312551FXe.getClass();
        if (animatable.isRunning()) {
            animatable.stop();
            C2312531FXc c2312531FXc = c2312551FXe.LIZIZ;
            if (c2312531FXc.h) {
                TimonTransmit.android_view_View_post(c2312531FXc.e, c2312531FXc.k);
            }
        }
    }

    public static final void run$13(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        final StreamingPlugin streamingPlugin = (StreamingPlugin) aRunnableS181S0200000_50.l0;
        View view = (View) aRunnableS181S0200000_50.l1;
        streamingPlugin.getClass();
        WebView webView = (WebView) view;
        C1GBK.LJFF("[Streaming] Evaluate render polyfill.");
        InterfaceC1508420pFN interfaceC1508420pFN = new InterfaceC1508420pFN() { // from class: X.1GDA
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj) {
                final StreamingPlugin streamingPlugin2 = streamingPlugin;
                streamingPlugin2.LJIIIIZZ.LIZJ(new InterfaceC1508420pFN() { // from class: X.1GCm
                    @Override // X.InterfaceC1508420pFN
                    public final void accept(Object obj2) {
                        StreamingPlugin streamingPlugin3 = streamingPlugin2;
                        String str = (String) obj2;
                        WebMessagePort webMessagePort = streamingPlugin3.LJII.get();
                        if (webMessagePort != null) {
                            C1GBK.LJFF("[Streaming] appendChunkByBridge by port.");
                            webMessagePort.postMessage(new WebMessage(str));
                        } else {
                            ThreadUtil.LIZIZ(new ARunnableS56S1100000_50(streamingPlugin3, str, 3));
                        }
                    }
                });
            }
        };
        if (webView != null) {
            webView.evaluateJavascript("(function(a){var t=function(e){if(e&&e.data&&\"streaming\"===e.data&&e.ports&&e.ports[0]){window.removeEventListener(\"message\",t);var n=e.ports[0];n.onmessage=function(t){t.data&&\"string\"==typeof t.data&&a(t.data)},n.postMessage(\"streaming_ack\")}};window.addEventListener(\"message\",t)})(function(_){function n(_){if(!window.__PAGE_FINISH__){window.__PIA_DEV__&&console.log(_);var n=document.createRange();n.selectNode(document.body);var e=n.createContextualFragment(_);document.body.appendChild(e)}}window.__pia_chunks__||(window.__pia_chunks__=[]),window.__pia_chunks__.push(_),function _(){if(\"undefined\"!=typeof document&&\"complete\"===document.readyState){if(window.__pia_chunks__)for(var e=0;e<window.__pia_chunks__.length;e++)n(window.__pia_chunks__[e]);window.__pia_chunks__=[]}else setTimeout(_,50)}()});", new C1510430pIc(interfaceC1508420pFN));
        }
        Uri uri = streamingPlugin.LIZIZ.LJI;
        if (C0I8K.LIZIZ(webView) >= 66) {
            final WebMessagePort[] webMessagePortArrCreateWebMessageChannel = webView.createWebMessageChannel();
            webMessagePortArrCreateWebMessageChannel[0].setWebMessageCallback(new WebMessagePort.WebMessageCallback() { // from class: X.1GCv
                @Override // android.webkit.WebMessagePort.WebMessageCallback
                public final void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
                    if (webMessage != null && "streaming_ack".equals(webMessage.getData())) {
                        streamingPlugin.LJII.set(webMessagePortArrCreateWebMessageChannel[0]);
                    }
                }
            }, ThreadUtil.LIZ());
            webView.postWebMessage(new WebMessage("streaming", new WebMessagePort[]{webMessagePortArrCreateWebMessageChannel[1]}), uri);
        }
    }

    public static final void run$2(ARunnableS181S0200000_50 aRunnableS181S0200000_50) throws JSONException {
        List<String> list = (List) aRunnableS181S0200000_50.l0;
        List list2 = (List) aRunnableS181S0200000_50.l1;
        for (String str : list) {
            if (!list2.contains(str)) {
                C2319531Fk4.LIZ().getClass();
                C2319531Fk4.LJ(16, str);
                C2319721FkN.LJIIJ(str, "PluginCheckTrack");
                if (C2319901Fkf.LIZLLL) {
                    C2319901Fkf.LIZ.getClass();
                    C2320111Fl0.LJ().LIZIZ(0, str);
                }
            }
        }
    }

    public static final void run$8(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        Object objCreateFailure;
        InterfaceC1508420pFN<C1GDC> interfaceC1508420pFN;
        final C1GCT c1gct = (C1GCT) aRunnableS181S0200000_50.l0;
        JsonObject jsonObject = (JsonObject) aRunnableS181S0200000_50.l1;
        c1gct.getClass();
        try {
            objCreateFailure = (ProtocolMessage) GsonUtils.LIZIZ().fromJson((JsonElement) jsonObject, ProtocolMessage.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.pro12.ProtocolMessage$Companion", "fromRaw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        ProtocolMessage protocolMessage = (ProtocolMessage) objCreateFailure;
        if (protocolMessage != null) {
            final C1GDN c1gdnLIZIZ = protocolMessage.LIZIZ();
            if (c1gdnLIZIZ != null) {
                final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                c1gct.LIZIZ(new InterfaceC1508420pFN<JsonObject>() { // from class: X.1GCl
                    @Override // X.InterfaceC1508420pFN
                    public final void accept(JsonObject jsonObject2) {
                        JsonObject jsonObjectLIZJ = ProtocolMessage.LIZJ(new C1GDC(c1gdnLIZIZ.LIZ, 1, jsonObject2, null));
                        if (jsonObjectLIZJ != null && atomicBoolean.compareAndSet(false, true)) {
                            c1gct.LJ.LIZ(jsonObjectLIZJ);
                        }
                    }
                }, new InterfaceC1508420pFN() { // from class: X.1GCV
                    @Override // X.InterfaceC1508420pFN
                    public final void accept(Object obj) {
                        JsonObject jsonObject2;
                        C1GCT c1gct2 = c1gct;
                        C1GDN c1gdn = c1gdnLIZIZ;
                        AtomicBoolean atomicBoolean2 = atomicBoolean;
                        PiaMethod.Error error = (PiaMethod.Error) obj;
                        c1gct2.getClass();
                        if (error.getMessage() != null && error.getMessage().startsWith("{")) {
                            try {
                                jsonObject2 = (JsonObject) GsonUtils.LIZIZ.parse(error.getMessage());
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.pi.co.br.pia", "lambda$handleRemoteMessage$7", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        } else {
                            jsonObject2 = null;
                        }
                        JsonObject jsonObjectLIZJ = ProtocolMessage.LIZJ(new C1GDC(c1gdn.LIZ, error.getCode(), jsonObject2, error.getMessage()));
                        if (jsonObjectLIZJ != null && atomicBoolean2.compareAndSet(false, true)) {
                            c1gct2.LJ.LIZ(jsonObjectLIZJ);
                        }
                    }
                }, c1gdnLIZIZ.LIZJ, c1gdnLIZIZ.LIZIZ);
            } else {
                C1GDC c1gdcLIZ = protocolMessage.LIZ();
                if (c1gdcLIZ == null || (interfaceC1508420pFN = c1gct.LJII.get(c1gdcLIZ.LIZ)) == null) {
                    return;
                }
                c1gct.LJII.remove(c1gdcLIZ.LIZ);
                interfaceC1508420pFN.accept(c1gdcLIZ);
            }
        }
    }

    public static final void run$9(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        final WebViewPort webViewPort = (WebViewPort) aRunnableS181S0200000_50.l0;
        Uri uri = (Uri) aRunnableS181S0200000_50.l1;
        WebView webView = webViewPort.LIZLLL.get();
        if (webView != null && C0I8K.LIZIZ(webView) >= 66) {
            final WebMessagePort[] webMessagePortArrCreateWebMessageChannel = webView.createWebMessageChannel();
            webMessagePortArrCreateWebMessageChannel[0].setWebMessageCallback(new WebMessagePort.WebMessageCallback() { // from class: X.1GCk
                @Override // android.webkit.WebMessagePort.WebMessageCallback
                public final void onMessage(WebMessagePort webMessagePort, WebMessage webMessage) {
                    String data = webMessage.getData();
                    if (TextUtils.isEmpty(data)) {
                        return;
                    }
                    if ("__port_init__".equals(data)) {
                        WebViewPort webViewPort2 = webViewPort;
                        webViewPort2.LIZ.LIZJ(new C1GD5(webViewPort2, Boolean.FALSE));
                    } else if ("__port_init_next__".equals(data)) {
                        WebViewPort webViewPort3 = webViewPort;
                        webViewPort3.LIZ.LIZJ(new C1GD5(webViewPort3, Boolean.TRUE));
                    } else if ("__channel_ack__".equals(data)) {
                        webViewPort.LIZJ = webMessagePortArrCreateWebMessageChannel[0];
                    } else {
                        webViewPort.LIZIZ.LIZ(data);
                    }
                }
            }, ThreadUtil.LIZ());
            webView.evaluateJavascript("(function(e){var i=function(a){if(\"__channel_init__\"===a.data&&a.ports&&a.ports[0]){var s=a.ports[0];s.postMessage(\"__channel_ack__\"),s.onmessage=function(i){i&&i.data&&\"string\"==typeof i.data&&e(i.data)};var n=function(e){s.postMessage(e)};window.pia_bridge&&window.pia_bridge.onmessage?window.pia_bridge.postMessage=n:window.pia_bridge={postMessage:n},window.removeEventListener(\"message\",i)}};window.addEventListener(\"message\",i)})(function(n){var i=window.pia_bridge,o=i&&i.onmessage;o&&\"function\"==typeof o&&o(n)})", new C1510430pIc(null));
            webView.postWebMessage(new WebMessage("__channel_init__", new WebMessagePort[]{webMessagePortArrCreateWebMessageChannel[1]}), uri);
        }
    }

    public static final void run$11(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        C21313918Mk c21313918Mk;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        ManifestPlugin manifestPlugin = (ManifestPlugin) aRunnableS181S0200000_50.l0;
        Object obj = aRunnableS181S0200000_50.l1;
        manifestPlugin.getClass();
        try {
            jsonElement = ((JsonObject) obj).get("cache");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.pi.co.plu2.ManifestPlugin", "lameve2", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jsonElement != null && jsonElement.isJsonObject() && (jsonElement2 = jsonElement.getAsJsonObject().get("manifest")) != null && jsonElement2.isJsonPrimitive()) {
            if (jsonElement2.getAsBoolean()) {
            }
            C1GBN c1gbn = manifestPlugin.LIZIZ.LJIILL;
            if (c1gbn.LIZIZ.has("manifestV2")) {
                synchronized (c1gbn.LIZIZ) {
                    try {
                        c1gbn.LIZIZ.remove("manifestV2");
                        c21313918Mk = C1GBO.LIZ;
                        String str = c1gbn.LIZ;
                        String string = c1gbn.LIZIZ.toString();
                        c21313918Mk.LIZIZ.storeLong(str, System.currentTimeMillis());
                        c21313918Mk.LIZ.storeString(str, string);
                    } finally {
                        return;
                    }
                    if (c21313918Mk.LIZIZ.count() >= c21313918Mk.LIZJ) {
                        ThreadUtil.LIZJ(new ARunnableS380S0100000_44(c21313918Mk, 102));
                    }
                }
                return;
            }
            return;
        }
        manifestPlugin.LIZIZ.LJIILL.LIZIZ("manifestV2", obj);
    }

    public static final void run$4(ARunnableS181S0200000_50 aRunnableS181S0200000_50) {
        Object[] objArr;
        C1G0W c1g0w = (C1G0W) aRunnableS181S0200000_50.l0;
        IAudioFrame iAudioFrame = (IAudioFrame) aRunnableS181S0200000_50.l1;
        if (c1g0w.LJIIJ != null) {
            int i = c1g0w.LJJ;
            if (i > 0 && c1g0w.LJJI >= i) {
                return;
            }
            long j = c1g0w.LJIILIIL;
            long j2 = j - (c1g0w.LJJIFFI * 100);
            c1g0w.LJIILIIL = j + 1;
            if (j2 < 0) {
                return;
            }
            long j3 = j2 % ((c1g0w.LJIL + r2) * 100);
            if (j3 >= c1g0w.LJIJJLI * 100) {
                return;
            }
            ShortBuffer shortBufferAsShortBuffer = iAudioFrame.getDataBuffer().asShortBuffer();
            float[][] fArr = c1g0w.LJIIJ.data;
            int i2 = 0;
            if (fArr == null || (!c1g0w.LJIJJ && fArr[0].length != shortBufferAsShortBuffer.limit())) {
                c1g0w.LJIIJ.data = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 1, iAudioFrame.sample_rate().value() * iAudioFrame.channel().value());
            }
            c1g0w.LJIIJ.numberSamples = iAudioFrame.sample_rate().value() / 100;
            int i3 = 0;
            while (i3 < shortBufferAsShortBuffer.limit()) {
                float[] fArr2 = c1g0w.LJIIJ.data[i2];
                if (i3 >= fArr2.length) {
                    break;
                }
                fArr2[i3] = shortBufferAsShortBuffer.get(i3) / ((float) Math.pow(2.0d, 15.0d));
                i3++;
                i2 = 0;
            }
            c1g0w.LJIIJ.isInterleave = 1;
            int iSAMICoreProcess = c1g0w.LJIIIIZZ.SAMICoreProcess(c1g0w.LJIIIZ, null);
            if (iSAMICoreProcess != 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AudioMetrics process audio data failed, ret ");
                sb.append(iSAMICoreProcess);
                AVLog.e("SAMICoreCEAudioMetrics", StringBuilderCache.release(sb));
                return;
            }
            if ((j3 + 1) % (c1g0w.LJIILJJIL * 100) == 0) {
                c1g0w.LJJI++;
                return;
            }
            SAMICoreProperty sAMICoreProperty = c1g0w.LJJII;
            SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICorePropertyID_Common_SetInputEnd;
            sAMICoreProperty.id = sAMICorePropertyId;
            SAMICoreDataType sAMICoreDataType = SAMICoreDataType.SAMICoreDataType_Null;
            sAMICoreProperty.type = sAMICoreDataType;
            sAMICoreProperty.dataObjectArray = null;
            sAMICoreProperty.dataArrayLen = i2;
            int iSAMICoreSetProperty = c1g0w.LJIIIIZZ.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty);
            if (iSAMICoreSetProperty != 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("SAMICoreSetProperty input end failed, ret ");
                sb2.append(iSAMICoreSetProperty);
                AVLog.e("SAMICoreCEAudioMetrics", StringBuilderCache.release(sb2));
                return;
            }
            SAMICoreProperty sAMICoreProperty2 = new SAMICoreProperty();
            if (c1g0w.LJIIIIZZ.SAMICoreGetPropertyById(SAMICorePropertyId.SAMICorePropertyID_Common_GetResult, sAMICoreProperty2) == 0 && (objArr = sAMICoreProperty2.dataObjectArray) != null) {
                c1g0w.LJIIJJI = (String) objArr[i2];
                c1g0w.LJIIL.setLength(i2);
                if (c1g0w.LJIILL) {
                    c1g0w.LIZ("\"score\"");
                }
                if (c1g0w.LJIILLIIL) {
                    c1g0w.LIZ("\"cutoff_frequency\":{");
                }
                if (c1g0w.LJIIZILJ) {
                    c1g0w.LIZ("\"loudness\"");
                }
                if (c1g0w.LJIJ) {
                    c1g0w.LIZ("\"rms_stats\"");
                }
                if (c1g0w.LJIIL.length() > 0) {
                    c1g0w.LJIIL.deleteCharAt(c1g0w.LJIIL.length() - 1);
                    StringBuilder sb3 = c1g0w.LJIIL;
                    sb3.insert(i2, "{");
                    sb3.append("}");
                }
            }
            SAMICoreProperty sAMICoreProperty3 = c1g0w.LJJII;
            SAMICorePropertyId sAMICorePropertyId2 = SAMICorePropertyId.SAMICorePropertyID_Common_Reset;
            sAMICoreProperty3.id = sAMICorePropertyId2;
            sAMICoreProperty3.type = sAMICoreDataType;
            sAMICoreProperty3.dataObjectArray = null;
            sAMICoreProperty3.dataArrayLen = i2;
            int iSAMICoreSetProperty2 = c1g0w.LJIIIIZZ.SAMICoreSetProperty(sAMICorePropertyId2, sAMICoreProperty3);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("SAMICoreSetProperty audio frame process res ");
            sb4.append(iSAMICoreSetProperty2);
            AVLog.d("SAMICoreCEAudioMetrics", StringBuilderCache.release(sb4));
            int iLIZIZ = c1g0w.LIZIZ();
            if (iLIZIZ == 0) {
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("setSamiProperty failed, ret ");
            sb5.append(iLIZIZ);
            AVLog.e("SAMICoreCEAudioMetrics", StringBuilderCache.release(sb5));
        }
    }

    public ARunnableS181S0200000_50(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
