package X;

import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapphost.AppBrandLogger;
import java.io.BufferedWriter;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;

/* renamed from: X.1C6n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2229181C6n {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final SchemaInfo LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final AtomicInteger LJIIIZ;
    public final Lazy LJIIJ;
    public volatile WebSocket LJIIJJI;
    public final ConcurrentHashMap<Integer, C2229191C6o> LJIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Boolean.valueOf(this.LJFF), this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2229181C6n) {
            return CheckNpe.checkEqual(((C2229181C6n) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DebugCase:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return (String) this.LJIIJ.getValue();
    }

    public final synchronized void LIZJ(String str) {
        AppBrandLogger.i(this.LJIIIIZZ, "receiveOuterMessage", str);
        WebSocket webSocket = this.LJIIJJI;
        if (webSocket != null) {
            webSocket.send(str);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1C6q] */
    public final void LIZLLL(String secWebsocketKey, final DataOutputStream finalOut, final DataInputStream finalIn) throws NoSuchAlgorithmException, IOException {
        WebSocket webSocket;
        String string;
        boolean z;
        int i;
        int i2;
        boolean z2;
        Intrinsics.checkNotNullParameter(secWebsocketKey, "secWebsocketKey");
        Intrinsics.checkNotNullParameter(finalOut, "finalOut");
        Intrinsics.checkNotNullParameter(finalIn, "finalIn");
        final int iIncrementAndGet = this.LJIIIZ.incrementAndGet();
        C2229191C6o c2229191C6o = new C2229191C6o(new InterfaceC2229221C6r() { // from class: X.1C6q
            @Override // X.InterfaceC2229221C6r
            public final void onMessage(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                AppBrandLogger.i(this.LIZ.LJIIIIZZ, "from devtool", message);
                this.LIZ.LIZJ(message);
            }

            @Override // X.InterfaceC2229221C6r
            public final void LIZIZ(byte[] frame) throws IOException {
                Intrinsics.checkNotNullParameter(frame, "frame");
                try {
                    finalOut.write(frame);
                    finalOut.flush();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.ser4.DebugCase$receiveNewDevTool$frameParser$1", "sendFrame", "java/io/IOException", ProfileManager.VERSION);
                    AppBrandLogger.e(this.LIZ.LJIIIIZZ, "sendFrame", e);
                }
            }

            @Override // X.InterfaceC2229221C6r
            public final void onMessage(byte[] data) {
                Intrinsics.checkNotNullParameter(data, "data");
                AppBrandLogger.i(this.LIZ.LJIIIIZZ, "from devtool", Arrays.toString(data));
                C2229181C6n c2229181C6n = this.LIZ;
                String string2 = Arrays.toString(data);
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                c2229181C6n.LIZJ(string2);
            }

            @Override // X.InterfaceC2229221C6r
            public final void LIZ(int i3, String str) {
                AppBrandLogger.e(this.LIZ.LJIIIIZZ, "onDisconnect", Integer.valueOf(i3), str);
                this.LIZ.LJIIL.remove(Integer.valueOf(iIncrementAndGet));
            }
        });
        this.LJIIL.put(Integer.valueOf(iIncrementAndGet), c2229191C6o);
        PrintWriter printWriter = new PrintWriter(new BufferedWriter(new OutputStreamWriter(finalOut)));
        synchronized (this) {
            if (this.LJIIJJI != null) {
                webSocket = this.LJIIJJI;
            } else {
                AppBrandLogger.i(this.LJIIIIZZ, LIZIZ(), "createV8Scokect");
                OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(new OkHttpClient.Builder());
                Request.Builder builder = new Request.Builder();
                builder.url(LIZIZ());
                Request requestBuild = builder.build();
                final CountDownLatch countDownLatch = new CountDownLatch(1);
                okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.newWebSocket(requestBuild, new WebSocketListener() { // from class: X.1C6p
                    @Override // okhttp3.WebSocketListener
                    public final void onOpen(WebSocket ws, Response response) {
                        Intrinsics.checkNotNullParameter(ws, "ws");
                        Intrinsics.checkNotNullParameter(response, "response");
                        C2229181C6n c2229181C6n = this.LIZ;
                        AppBrandLogger.i(c2229181C6n.LJIIIIZZ, c2229181C6n.LIZIZ(), "open");
                        this.LIZ.LJIIJJI = ws;
                        countDownLatch.countDown();
                    }

                    @Override // okhttp3.WebSocketListener
                    public final void onMessage(WebSocket ws, String text) {
                        Intrinsics.checkNotNullParameter(ws, "ws");
                        Intrinsics.checkNotNullParameter(text, "text");
                        C2229181C6n c2229181C6n = this.LIZ;
                        AppBrandLogger.i(c2229181C6n.LJIIIIZZ, c2229181C6n.LIZIZ(), "to devtool", text);
                        Iterator<Map.Entry<Integer, C2229191C6o>> it = this.LIZ.LJIIL.entrySet().iterator();
                        while (it.hasNext()) {
                            it.next().getValue().LIZ.LIZIZ(C2229191C6o.LIZJ(1, text));
                        }
                    }

                    @Override // okhttp3.WebSocketListener
                    public final void onClosed(WebSocket ws, int i3, String reason) {
                        Intrinsics.checkNotNullParameter(ws, "ws");
                        Intrinsics.checkNotNullParameter(reason, "reason");
                        this.LIZ.LJIIJJI = null;
                        C2229181C6n c2229181C6n = this.LIZ;
                        AppBrandLogger.e(c2229181C6n.LJIIIIZZ, c2229181C6n.LIZIZ(), "onClosed", Integer.valueOf(i3), reason);
                        countDownLatch.countDown();
                    }

                    @Override // okhttp3.WebSocketListener
                    public final void onFailure(WebSocket ws, Throwable t2, Response response) {
                        Intrinsics.checkNotNullParameter(ws, "ws");
                        Intrinsics.checkNotNullParameter(t2, "t");
                        String strMessage = null;
                        this.LIZ.LJIIJJI = null;
                        this.LIZ.getClass();
                        C2229181C6n c2229181C6n = this.LIZ;
                        String str = c2229181C6n.LJIIIIZZ;
                        Object[] objArr = new Object[4];
                        objArr[0] = c2229181C6n.LIZIZ();
                        objArr[1] = "onFailure";
                        objArr[2] = t2;
                        if (response != null) {
                            strMessage = response.message();
                        }
                        objArr[3] = String.valueOf(strMessage);
                        AppBrandLogger.e(str, objArr);
                        countDownLatch.countDown();
                    }
                });
                AppBrandLogger.i(this.LJIIIIZZ, LIZIZ(), "await");
                countDownLatch.await();
                webSocket = this.LJIIJJI;
            }
        }
        if (webSocket != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HTTP/1.1 101 Switch Protocol\r\nUpgrade: websocket\r\nConnection: Upgrade\r\nSec-Websocket-Accept:");
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                byte[] bytes = (secWebsocketKey + "258EAFA5-E914-47DA-95CA-C5AB0DC85B11").getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                messageDigest.update(bytes);
                String strEncodeToString = Base64.encodeToString(messageDigest.digest(), 0);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(md.digest(), Base64.DEFAULT)");
                int length = strEncodeToString.length() - 1;
                int i3 = 0;
                boolean z3 = false;
                while (i3 <= length) {
                    if (!z3) {
                        i2 = i3;
                    } else {
                        i2 = length;
                    }
                    if (Intrinsics.compare((int) strEncodeToString.charAt(i2), 32) > 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (!z3) {
                        if (!z2) {
                            z3 = true;
                        } else {
                            i3++;
                        }
                    } else if (!z2) {
                        break;
                    } else {
                        length--;
                    }
                }
                string = strEncodeToString.subSequence(i3, length + 1).toString();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.ser4.deb17", "csecwesocacc3", "java/lang/Exception", ProfileManager.VERSION);
                AppBrandLogger.e(this.LJIIIIZZ, "createSecWebSocketAccept", e);
                string = null;
            }
            sb.append(string);
            sb.append("\r\n");
            printWriter.print(StringBuilderCache.release(sb));
            printWriter.print("\r\n");
            printWriter.flush();
            DataInputStream dataInputStream = new DataInputStream(finalIn) { // from class: X.1C6s
            };
            while (dataInputStream.available() != -1) {
                try {
                    int i4 = c2229191C6o.LIZIZ;
                    if (i4 != 0) {
                        int i5 = 3;
                        if (i4 != 1) {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    if (i4 == 4) {
                                        byte[] bArr = new byte[c2229191C6o.LJI];
                                        dataInputStream.readFully(bArr);
                                        c2229191C6o.LJIIIZ = bArr;
                                        c2229191C6o.LIZ();
                                        c2229191C6o.LIZIZ = 0;
                                    }
                                } else {
                                    byte[] bArr2 = new byte[4];
                                    dataInputStream.readFully(bArr2);
                                    c2229191C6o.LJIIIIZZ = bArr2;
                                    c2229191C6o.LIZIZ = 4;
                                }
                            } else {
                                byte[] bArr3 = new byte[c2229191C6o.LJFF];
                                dataInputStream.readFully(bArr3);
                                c2229191C6o.LIZLLL(bArr3);
                            }
                        } else {
                            byte b = dataInputStream.readByte();
                            if ((b & 128) == 128) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c2229191C6o.LIZLLL = z;
                            int i6 = b & Byte.MAX_VALUE;
                            c2229191C6o.LJI = i6;
                            if (i6 >= 0) {
                                if (i6 <= 125) {
                                    if (!z) {
                                        i5 = 4;
                                    }
                                    c2229191C6o.LIZIZ = i5;
                                } else {
                                    if (i6 == 126) {
                                        i = 2;
                                    }
                                    c2229191C6o.LJFF = i;
                                    c2229191C6o.LIZIZ = 2;
                                }
                            }
                            i = 8;
                            c2229191C6o.LJFF = i;
                            c2229191C6o.LIZIZ = 2;
                        }
                    } else {
                        c2229191C6o.LJ(dataInputStream.readByte());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.deb.ser4.web28", "st", "java/lang/Exception", ProfileManager.VERSION);
                    c2229191C6o.LIZ.LIZ(0, "EOF " + e2.toString());
                    return;
                }
            }
            return;
        }
        C21572419Nv.LJII(finalOut, "connect v8 socket error", "500");
    }

    public C2229181C6n(String pid, String uniqueId, String uuid, String port, SchemaInfo schemaInfo, String mpName, String mpIcon) {
        Intrinsics.checkNotNullParameter(pid, "pid");
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(port, "port");
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(mpName, "mpName");
        Intrinsics.checkNotNullParameter(mpIcon, "mpIcon");
        this.LIZ = pid;
        this.LIZIZ = uniqueId;
        this.LIZJ = uuid;
        this.LIZLLL = port;
        this.LJ = schemaInfo;
        this.LJFF = true;
        this.LJI = mpName;
        this.LJII = mpIcon;
        this.LJIIIIZZ = "DebugCase";
        this.LJIIIZ = new AtomicInteger(0);
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 42));
        this.LJIIL = new ConcurrentHashMap<>();
    }
}
