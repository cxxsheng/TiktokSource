package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsClient;
import com.ss.android.ugc.aweme.live.livehostimpl.Status;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* renamed from: X.1C6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229161C6l implements ILiveWsClient {
    public static final /* synthetic */ int LJII = 0;
    public final C14OV LIZ;
    public final OkHttpClient LIZIZ;
    public WebSocket LIZJ;
    public volatile Status LIZLLL;
    public boolean LJ;
    public final AtomicInteger LJFF;
    public final C2229171C6m LJI;

    static {
        new C14OW();
    }

    public final void LIZIZ() {
        this.LJ = false;
        synchronized (this) {
            Status status = this.LIZLLL;
            Status status2 = Status.CONNECTING;
            if (status != status2 && this.LIZLLL != Status.CONNECTED) {
                LIZ(status2);
                Request.Builder builder = new Request.Builder();
                builder.url(this.LIZ.LIZ);
                WebSocket webSocketNewWebSocket = this.LIZIZ.newWebSocket(builder.build(), this.LJI);
                Intrinsics.checkNotNullExpressionValue(webSocketNewWebSocket, "newWebSocket(...)");
                this.LIZJ = webSocketNewWebSocket;
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.game_ws.ILiveWsClient
    public final void disconnect() {
        this.LJ = true;
        this.LJFF.set(0);
        synchronized (this) {
            int i = C20315914Uo.LIZ[this.LIZLLL.ordinal()];
            WebSocket webSocket = null;
            if (i != 1) {
                if (i == 2) {
                    WebSocket webSocket2 = this.LIZJ;
                    if (webSocket2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("webSocket");
                    } else {
                        webSocket = webSocket2;
                    }
                    webSocket.cancel();
                }
            } else {
                WebSocket webSocket3 = this.LIZJ;
                if (webSocket3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("webSocket");
                } else {
                    webSocket = webSocket3;
                }
                webSocket.close(1000, "normal close");
            }
            LIZ(Status.DISCONNECTED);
        }
    }

    public final synchronized void LIZ(Status status) {
        this.LIZLLL = status;
    }

    @Override // com.bytedance.android.livesdkapi.game_ws.ILiveWsClient
    public final synchronized void send(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (this.LIZLLL == Status.CONNECTED) {
            WebSocket webSocket = this.LIZJ;
            if (webSocket == null) {
                Intrinsics.throwUninitializedPropertyAccessException("webSocket");
                webSocket = null;
            }
            webSocket.send(content);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1C6m] */
    public C2229161C6l(C14OV c14ov) {
        this.LIZ = c14ov;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.pingInterval(c14ov.LIZLLL, TimeUnit.SECONDS);
        OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
        Intrinsics.checkNotNullExpressionValue(okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build, "build(...)");
        this.LIZIZ = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build;
        this.LIZLLL = Status.DISCONNECTED;
        this.LJFF = new AtomicInteger(0);
        this.LJI = new WebSocketListener() { // from class: X.1C6m
            @Override // okhttp3.WebSocketListener
            public final void onClosing(WebSocket webSocket, int i, String str) {
            }

            @Override // okhttp3.WebSocketListener
            public final void onMessage(WebSocket webSocket, ByteString byteString) {
            }

            @Override // okhttp3.WebSocketListener
            public final void onMessage(WebSocket webSocket, String str) {
                if (str != null) {
                    this.LIZ.LIZ.LIZJ.onMessage(str);
                }
            }

            @Override // okhttp3.WebSocketListener
            public final void onOpen(WebSocket webSocket, Response response) {
                this.LIZ.LIZ(Status.CONNECTED);
                this.LIZ.LIZ.LIZJ.onConnect();
            }

            @Override // okhttp3.WebSocketListener
            public final void onFailure(WebSocket webSocket, Throwable th, Response response) {
                this.LIZ.LIZ(Status.FAILED);
                this.LIZ.LIZ.LIZJ.onFailure();
            }

            @Override // okhttp3.WebSocketListener
            public final void onClosed(WebSocket webSocket, int i, String str) {
                C2229161C6l c2229161C6l = this.LIZ;
                boolean z = c2229161C6l.LJ;
                if (z) {
                    c2229161C6l.LIZ.LIZJ.onClosed(z);
                    return;
                }
                if (c2229161C6l.LIZ.LJ && i != 1000 && c2229161C6l.LJFF.getAndIncrement() < c2229161C6l.LIZ.LJFF) {
                    this.LIZ.LIZIZ();
                } else {
                    C2229161C6l c2229161C6l2 = this.LIZ;
                    c2229161C6l2.LIZ.LIZJ.onClosed(c2229161C6l2.LJ);
                }
            }
        };
        LIZIZ();
    }
}
