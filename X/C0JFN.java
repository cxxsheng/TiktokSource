package X;

import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* renamed from: X.0JFN, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JFN extends WebSocketListener {
    public static WebSocket LIZJ;
    public static boolean LJ;
    public static OkHttpClient LJFF;
    public static final TransmitHandler LJII;
    public static final C0JFU LJIIIIZZ;
    public static final C0JFN LIZ = new C0JFN();
    public static final String LIZIZ = "MockWsHelper";
    public static final ArrayList<WebSocketListener> LIZLLL = new ArrayList<>();
    public static String LJI = "";

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0JFU] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MockWsHelper_<clinit>_handler");
        LJII = transmitHandler;
        LJIIIIZZ = new Runnable() { // from class: X.0JFU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0JFN c0jfn = C0JFN.LIZ;
                c0jfn.getClass();
                if (!C0JFN.LJ) {
                    c0jfn.LIZ(C0JFN.LJI);
                }
                C0JFN.LJII.postDelayed(this, 5000L);
            }
        };
    }

    public final void LIZ(String wsUrl) {
        Intrinsics.checkNotNullParameter(wsUrl, "wsUrl");
        LJI = wsUrl;
        LJFF = new OkHttpClient();
        Request.Builder builder = new Request.Builder();
        builder.url(wsUrl);
        Request requestBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(requestBuild, "Builder()\n            .u…Url)\n            .build()");
        WebSocket webSocket = LIZJ;
        if (webSocket != null) {
            webSocket.cancel();
        }
        WebSocket webSocket2 = LIZJ;
        if (webSocket2 != null) {
            webSocket2.close(1000, "close");
        }
        BdpLogger.i(LIZIZ, "WebSocket startWebSocket");
        OkHttpClient okHttpClient = LJFF;
        Intrinsics.checkNotNull(okHttpClient);
        LIZJ = okHttpClient.newWebSocket(requestBuild, this);
        LJII.postDelayed(LJIIIIZZ, 5000L);
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, String text) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(text, "text");
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Received message: ");
        sb.append(text);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        Iterator<WebSocketListener> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onMessage(webSocket, text);
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onOpen(WebSocket webSocket, Response response) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        LJ = true;
        BdpLogger.i(LIZIZ, "WebSocket opened");
        Iterator<WebSocketListener> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onOpen(webSocket, response);
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, ByteString bytes) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Received bytes: ");
        sb.append(bytes.hex());
        BdpLogger.i(str, StringBuilderCache.release(sb));
        Iterator<WebSocketListener> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onMessage(webSocket, bytes);
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosing(WebSocket webSocket, int i, String reason) {
        Intrinsics.checkNotNullParameter(webSocket, "webSocket");
        Intrinsics.checkNotNullParameter(reason, "reason");
        LJ = false;
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebSocket closing: ");
        sb.append(reason);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        Iterator<WebSocketListener> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onClosing(webSocket, i, reason);
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onFailure(WebSocket webSocket, Throwable t2, Response response) {
        Intrinsics.checkNotNullParameter(t2, "t");
        LJ = false;
        String str = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WebSocket error: ");
        sb.append(t2.getMessage());
        sb.append(" response = ");
        sb.append(response);
        BdpLogger.e(str, StringBuilderCache.release(sb));
        Iterator<WebSocketListener> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onFailure(webSocket, t2, response);
        }
    }
}
