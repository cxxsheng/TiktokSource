package X;

import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.HandlerThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.debug.remote.RemoteMessageQueue;
import com.tt.miniapp.net.NetBus;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0JCN, reason: invalid class name */
/* loaded from: classes4.dex */
public abstract class C0JCN implements InterfaceC472760IZb {
    public final BdpAppContext LIZ;
    public final String LIZIZ;
    public volatile boolean LIZJ;
    public int LIZLLL;
    public final RemoteMessageQueue LJ;

    public abstract String LJ();

    public abstract void LJI();

    @Override // X.InterfaceC472760IZb
    public final boolean LIZJ() {
        return ((RemoteDebugManager) this.LIZ.getService(RemoteDebugManager.class)).getMIsRemoteDebug();
    }

    public OkHttpClient LIZLLL() {
        OkHttpClient debugClient = NetBus.getDebugClient();
        Intrinsics.checkNotNullExpressionValue(debugClient, "getDebugClient()");
        return debugClient;
    }

    public final void LJFF() {
        if (!this.LIZJ) {
            this.LIZJ = true;
            LJI();
        }
    }

    @Override // X.InterfaceC472760IZb
    public void LIZ() {
        if (!LIZJ()) {
            LJFF();
        } else {
            BdpPool.execute(new Runnable() { // from class: X.0JCO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final C0JCN c0jcn = this.a;
                    OkHttpClient okHttpClientLIZLLL = c0jcn.LIZLLL();
                    String strLJ = c0jcn.LJ();
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d(c0jcn.LIZIZ, strLJ);
                    }
                    if (TextUtils.isEmpty(strLJ)) {
                        BdpLogger.e(c0jcn.LIZIZ, "inspectUrl isEmpty");
                        ((RemoteDebugManager) c0jcn.LIZ.getService(RemoteDebugManager.class)).renderInspectReadyFailed("Failed to connect to webview debugger", ((TTWebViewService) c0jcn.LIZ.getService(TTWebViewService.class)).hasExecuteHotReload());
                        c0jcn.LJFF();
                    } else {
                        Request.Builder builder = new Request.Builder();
                        builder.url(strLJ);
                        okHttpClientLIZLLL.newWebSocket(builder.build(), new WebSocketListener() { // from class: X.0JCR
                            @Override // okhttp3.WebSocketListener
                            public final void onMessage(WebSocket webSocket, String text) throws JSONException {
                                JSONObject jSONObject;
                                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                                Intrinsics.checkNotNullParameter(text, "text");
                                super.onMessage(webSocket, text);
                                if (DebugUtil.DEBUGLOG) {
                                    String str = c0jcn.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("onMessage: ");
                                    sb.append(text);
                                    BdpLogger.d(str, StringBuilderCache.release(sb));
                                }
                                try {
                                    jSONObject = new JSONObject(text);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ren.ren1.BaseRenderViewDebugger$connectLocalInspect$1", "ome", "java/lang/Exception", ProfileManager.VERSION);
                                    jSONObject = null;
                                }
                                c0jcn.LJII(jSONObject);
                            }

                            @Override // okhttp3.WebSocketListener
                            public final void onOpen(WebSocket webSocket, Response response) {
                                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                                Intrinsics.checkNotNullParameter(response, "response");
                                super.onOpen(webSocket, response);
                                C0JCN c0jcn2 = c0jcn;
                                RemoteDebugManager remoteDebugManager = (RemoteDebugManager) c0jcn2.LIZ.getService(RemoteDebugManager.class);
                                c0jcn2.LJ.setSocket(webSocket);
                                c0jcn2.LJ.sendAtFront("{\"id\":994,\"method\":\"Overlay.setShowViewportSizeOnResize\",\"params\":{\"show\":true}}");
                                c0jcn2.LJ.sendAtFront("{\"id\":993,\"method\":\"Overlay.enable\"}");
                                c0jcn2.LJ.sendAtFront("{\"id\":992,\"method\":\"CSS.enable\"}");
                                c0jcn2.LJ.sendAtFront("{\"id\":991,\"method\":\"DOM.enable\"}");
                                c0jcn2.LJ.sendAtFront("{\"id\":990,\"method\":\"Network.enable\"}");
                                c0jcn2.LJ.enable();
                                remoteDebugManager.onRenderInspectReady(c0jcn2.LIZLLL);
                                c0jcn2.LJFF();
                            }

                            @Override // okhttp3.WebSocketListener
                            public final void onClosed(WebSocket webSocket, int i, String reason) {
                                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                                Intrinsics.checkNotNullParameter(reason, "reason");
                                super.onClosed(webSocket, i, reason);
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d(c0jcn.LIZIZ, "onClose");
                                }
                                c0jcn.LJFF();
                            }

                            @Override // okhttp3.WebSocketListener
                            public final void onFailure(WebSocket webSocket, Throwable t2, Response response) {
                                Intrinsics.checkNotNullParameter(webSocket, "webSocket");
                                Intrinsics.checkNotNullParameter(t2, "t");
                                super.onFailure(webSocket, t2, response);
                                BdpLogger.e(c0jcn.LIZIZ, "onFailure", t2);
                                c0jcn.LJFF();
                            }
                        });
                    }
                }
            });
        }
    }

    public void LJII(JSONObject jSONObject) throws JSONException {
        if (jSONObject != null) {
            ((RemoteDebugManager) this.LIZ.getService(RemoteDebugManager.class)).sendToWebViewDevTool(jSONObject);
        }
    }

    @Override // X.InterfaceC472760IZb
    public void LIZIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        BdpLogger.i(this.LIZIZ, text);
        this.LJ.send(text);
    }

    public C0JCN(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = appContext;
        this.LIZIZ = "BaseRenderViewDebugger";
        Looper looper = HandlerThreadUtil.getDefaultHandlerThread().getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getDefaultHandlerThread().looper");
        this.LJ = new RemoteMessageQueue("RenderViewQueue", looper);
    }
}
