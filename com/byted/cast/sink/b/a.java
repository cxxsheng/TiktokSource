package com.byted.cast.sink.b;

import android.content.Context;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.PreferenceUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.util.Random;

/* loaded from: classes41.dex */
public class a {
    public static final Random a = new Random(System.currentTimeMillis());
    public static int b = -1;

    public static int a(int i, int i2) {
        return a.nextInt(i2 - i) + i;
    }

    public static int a(Context context, CastLogger castLogger) throws NumberFormatException {
        try {
            int i = b;
            if (i == -1) {
                i = Integer.parseInt(PreferenceUtils.getValue(context, "bytelink_avail_port", GeckoXAdapter.INVALID_BUCKET_ID));
            }
            if (a(i)) {
                b = i;
            } else {
                b = -1;
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getDiskAvailablePort:");
            sb.append(e);
            castLogger.w("SocketUtils", StringBuilderCache.release(sb));
            b = -1;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getDiskAvailablePort:");
        sb2.append(b);
        castLogger.i("SocketUtils", StringBuilderCache.release(sb2));
        return b;
    }

    public static int a(ContextManager.CastContext castContext, Context context) {
        return a(castContext, context, 49152, 65535);
    }

    public static int a(ContextManager.CastContext castContext, Context context, int i, int i2) throws NumberFormatException {
        int iA;
        CastLogger logger = ContextManager.getLogger(castContext);
        if (i < 49152 || i2 < i || i2 > 65535) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("findAvailablePort, wrong socket range, min:");
            sb.append(i);
            sb.append(", max:");
            sb.append(i2);
            logger.w("SocketUtils", StringBuilderCache.release(sb));
            return -1;
        }
        int iA2 = a(context, logger);
        if (iA2 > 0) {
            return iA2;
        }
        do {
            iA = a(i, i2);
        } while (!a(iA));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("findAvailablePort:");
        sb2.append(iA);
        logger.i("SocketUtils", StringBuilderCache.release(sb2));
        a(context, iA);
        return iA;
    }

    public static void a(Context context, int i) {
        b = i;
        PreferenceUtils.setValue(context, "bytelink_avail_port", Integer.toString(i));
    }

    public static boolean a(int i) {
        return a(i, (InetAddress) null);
    }

    public static boolean a(int i, InetAddress inetAddress) throws IOException {
        if (i < 49152 || i > 65535) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid start minPort: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        DatagramSocket datagramSocket = null;
        try {
            try {
                ServerSocket serverSocket = inetAddress != null ? new ServerSocket(i, 50, inetAddress) : new ServerSocket(i);
                try {
                    serverSocket.setReuseAddress(true);
                    datagramSocket = inetAddress != null ? new DatagramSocket(i, inetAddress) : new DatagramSocket(i);
                    datagramSocket.setReuseAddress(true);
                    datagramSocket.close();
                    try {
                        serverSocket.close();
                    } catch (IOException unused) {
                    }
                    return true;
                } catch (IOException unused2) {
                    if (datagramSocket != null) {
                        datagramSocket.close();
                    }
                    if (serverSocket == null) {
                        return false;
                    }
                    serverSocket.close();
                    return false;
                } catch (Throwable th) {
                    if (datagramSocket != null) {
                        datagramSocket.close();
                    }
                    if (serverSocket == null) {
                        throw th;
                    }
                    try {
                        serverSocket.close();
                        throw th;
                    } catch (IOException unused3) {
                        throw th;
                    }
                }
            } catch (IOException unused4) {
                return false;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
