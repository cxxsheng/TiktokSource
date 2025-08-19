package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.common.wschannel.channel.IWsChannelClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ttnet.org.chromium.net.CronetEngine;
import com.ttnet.org.chromium.net.TTWebsocketConnection;
import com.ttnet.org.chromium.net.impl.CronetFrontierClient;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import java.net.CookieHandler;
import java.net.URI;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.CronetClient;
import org.json.JSONObject;

/* renamed from: X.1HW3, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HW3 {
    public static CronetEngine LJIILJJIL = null;
    public static volatile String LJIILL = "";
    public static final String LJIILLIIL = UUID.randomUUID().toString();
    public static volatile AtomicInteger LJIIZILJ = new AtomicInteger(0);
    public static volatile int LJIJ = -1;
    public final IWsChannelClient LIZ;
    public CronetFrontierClient LJII;
    public TTWebsocketConnection LJIIJJI;
    public final C1HW4 LJIIL;
    public C2355331H1s LJIILIIL;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final AtomicInteger LIZLLL = new AtomicInteger(0);
    public int LJ = 10000;
    public int LJFF = 10000;
    public final Map<Integer, Boolean> LJI = new ConcurrentHashMap();
    public final AtomicBoolean LJIIIIZZ = new AtomicBoolean(false);
    public volatile int LJIIIZ = -1;
    public volatile boolean LJIIJ = false;

    public static Map LIZIZ() {
        try {
            return (Map) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.clientkey.ClientKeyManager").getMethod("getClientKeyHeaders", new Class[0]), null, new Object[0]);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public final boolean LIZLLL() {
        if (((ConcurrentHashMap) this.LJI).isEmpty()) {
            return false;
        }
        Iterator it = ((ConcurrentHashMap) this.LJI).entrySet().iterator();
        while (it.hasNext()) {
            if (!((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public final void LIZ() {
        TTWebsocketConnection tTWebsocketConnection = this.LJIIJJI;
        if (tTWebsocketConnection != null) {
            tTWebsocketConnection.stopConnection();
            this.LJIIJJI.destroyConnection();
        }
        CronetFrontierClient cronetFrontierClient = this.LJII;
        if (cronetFrontierClient != null) {
            cronetFrontierClient.destroy();
            if (C1A6D.LIZLLL == null) {
                synchronized (C1A6D.class) {
                    if (C1A6D.LIZLLL == null) {
                        C1A6D.LIZLLL = new C1A6D();
                    }
                }
            }
            C1A6D c1a6d = C1A6D.LIZLLL;
            String str = LJIILLIIL;
            c1a6d.getClass();
            if (!TextUtils.isEmpty(str)) {
                try {
                    Iterator<Map.Entry<AbstractRunnableC21689019nh, Runnable>> it = c1a6d.LIZJ.entrySet().iterator();
                    while (it.hasNext()) {
                        AbstractRunnableC21689019nh key = it.next().getKey();
                        if (str.equals(key.a)) {
                            it.remove();
                            c1a6d.LIZ.remove(key);
                        }
                    }
                    Iterator<Map.Entry<AbstractRunnableC21689019nh, ScheduledFuture>> it2 = c1a6d.LIZIZ.entrySet().iterator();
                    while (it2.hasNext()) {
                        Map.Entry<AbstractRunnableC21689019nh, ScheduledFuture> next = it2.next();
                        if (str.equals(next.getKey().a)) {
                            ScheduledFuture value = next.getValue();
                            if (value != null) {
                                value.cancel(true);
                            }
                            it2.remove();
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.uti.AsyncIOTaskManager", "removeTaskById", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            this.LJIIIIZZ.set(false);
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1HW4] */
    public C1HW3(final IWsChannelClient iWsChannelClient) {
        this.LIZ = iWsChannelClient;
        this.LJIIL = new TTWebsocketConnection.Callback(iWsChannelClient) { // from class: X.1HW4
            public final IWsChannelClient LIZ;

            {
                this.LIZ = iWsChannelClient;
            }

            @Override // com.ttnet.org.chromium.net.TTWebsocketConnection.Callback
            public final void onMessageReceived(TTWebsocketConnection tTWebsocketConnection, ByteBuffer byteBuffer, int i) {
                byte[] bArr = new byte[byteBuffer.capacity()];
                try {
                    byteBuffer.get(bArr);
                    this.LIZ.onMessage(bArr);
                } catch (Throwable unused) {
                }
            }

            @Override // com.ttnet.org.chromium.net.TTWebsocketConnection.Callback
            public final void onConnectionStateChanged(TTWebsocketConnection tTWebsocketConnection, int i, String str) {
                if (i != -1) {
                    if (i != 0) {
                        if (i == 1) {
                            i = 6;
                        }
                    } else {
                        i = 1;
                    }
                } else {
                    i = 0;
                }
                Logger.debug();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", 1);
                    jSONObject.put("state", i);
                    jSONObject.put("url", str);
                    this.LIZ.onConnection(jSONObject);
                } catch (Throwable unused) {
                }
            }

            @Override // com.ttnet.org.chromium.net.TTWebsocketConnection.Callback
            public final void onConnectionError(TTWebsocketConnection tTWebsocketConnection, int i, String str, String str2) {
                if (i != -1) {
                    if (i != 0) {
                        if (i == 1) {
                            i = 6;
                        }
                    } else {
                        i = 1;
                    }
                } else {
                    i = 0;
                }
                Logger.debug();
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", 0);
                    jSONObject.put("state", i);
                    jSONObject.put("url", str);
                    jSONObject.put("error", str2);
                    if (C2355331H1s.LIZIZ(str2, true)) {
                        jSONObject.put("error_code", -192);
                        Logger.debug();
                    }
                    this.LIZ.onConnection(jSONObject);
                } catch (Throwable unused) {
                }
            }

            @Override // com.ttnet.org.chromium.net.TTWebsocketConnection.Callback
            public final void onTrafficChanged(TTWebsocketConnection tTWebsocketConnection, String str, long j, long j2, boolean z) {
                try {
                    C20341314bo.LIZ().LIZIZ(str, j, j2, z);
                } catch (Throwable unused) {
                }
            }
        };
        try {
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance();
            Reflect.on(objNewInstance).call("getInitCompletedLatch");
            Reflect.on(objNewInstance).call("preInitCronetKernel");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.debug();
        }
        LJIILJJIL = CronetClient.getCronetEngine();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.util.Map] */
    public static String LIZJ(URI uri) throws IOException {
        HashMap map = new HashMap();
        StringBuilder sb = new StringBuilder();
        String str = 0;
        Map map2 = null;
        try {
            CookieHandler cookieHandler = CookieHandler.getDefault();
            if (cookieHandler != null) {
                str = cookieHandler.get(uri, map);
                map2 = str;
            }
            if (map2 != null && map2.size() > 0) {
                for (Map.Entry entry : map2.entrySet()) {
                    if ("cookie".equalsIgnoreCase((String) entry.getKey()) && !((List) entry.getValue()).isEmpty()) {
                        int i = 0;
                        for (String str2 : (List) entry.getValue()) {
                            if (i > 0) {
                                sb.append("; ");
                            }
                            sb.append(str2);
                            i++;
                        }
                    }
                }
            }
            return sb.toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public final void LJ(List list, Map map) {
        int iIntValue;
        this.LIZIZ.set(false);
        this.LIZJ.set(false);
        LJIIZILJ.incrementAndGet();
        Object obj = map.get("channel_id");
        if (obj == null) {
            iIntValue = -1;
        } else {
            iIntValue = ((Integer) obj).intValue();
        }
        if (LJIJ == -1 && iIntValue > 0 && LJIIZILJ.get() == 1) {
            LJIJ = iIntValue;
        }
        TTWebsocketConnection.Builder builderNewWebsocketConnectionBuilder = LJIILJJIL.newWebsocketConnectionBuilder(this.LJIIL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor());
        try {
            builderNewWebsocketConnectionBuilder.setUrlList(list);
            builderNewWebsocketConnectionBuilder.setAppKey(String.valueOf(map.get("app_key")));
            builderNewWebsocketConnectionBuilder.setFpid(((Integer) map.get("fpid")).intValue());
            builderNewWebsocketConnectionBuilder.setAppVersion(((Integer) map.get(Constants.EXTRA_KEY_APP_VERSION)).intValue());
            builderNewWebsocketConnectionBuilder.setAppId(((Integer) map.get("aid")).intValue());
            builderNewWebsocketConnectionBuilder.setDeviceId(Long.parseLong((String) map.get("device_id")));
            builderNewWebsocketConnectionBuilder.setInstallId(Long.parseLong((String) map.get("iid")));
            builderNewWebsocketConnectionBuilder.setSharedConnection(false);
            if (map.containsKey("sid")) {
                builderNewWebsocketConnectionBuilder.setSessionId((String) map.get("sid"));
            }
            String str = (String) map.get(MiPushMessage.KEY_EXTRA);
            HashMap map2 = new HashMap();
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split("&")) {
                    if (!TextUtils.isEmpty(str2)) {
                        String[] strArrSplit = str2.split("=");
                        if (strArrSplit.length == 2) {
                            map2.put(strArrSplit[0], strArrSplit[1]);
                        }
                    }
                }
            }
            try {
                HashMap map3 = new HashMap();
                Map mapLIZIZ = LIZIZ();
                Logger.debug();
                if (mapLIZIZ != null && !mapLIZIZ.isEmpty()) {
                    map3.putAll(mapLIZIZ);
                }
                Map map4 = (Map) map.get("custom_headers");
                if (map4 != null && !map4.isEmpty()) {
                    map3.putAll(map4);
                }
                if (!map3.isEmpty()) {
                    builderNewWebsocketConnectionBuilder.setCustomizedHeaders(map3);
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            C2355331H1s c2355331H1s = this.LJIILIIL;
            if (c2355331H1s != null) {
                long j = 0;
                if (C2355331H1s.LJ && c2355331H1s.LIZ > 0) {
                    C2355331H1s c2355331H1s2 = this.LJIILIIL;
                    if (!C2355331H1s.LJ) {
                        c2355331H1s2.getClass();
                    } else {
                        j = c2355331H1s2.LIZ;
                    }
                    Logger.debug();
                    map2.put("ttnet_timeout_millis", String.valueOf(j));
                }
            }
            builderNewWebsocketConnectionBuilder.setCustomizedParams(map2);
            TTWebsocketConnection tTWebsocketConnectionBuild = builderNewWebsocketConnectionBuilder.build();
            this.LJIIJJI = tTWebsocketConnectionBuild;
            tTWebsocketConnectionBuild.startConnection();
        } catch (Throwable th2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            throw new IllegalArgumentException("configMap contain err params !!!");
        }
    }
}
