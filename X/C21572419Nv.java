package X;

import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapphost.AppBrandLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.BufferedWriter;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.Writer;
import java.net.SocketTimeoutException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19Nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21572419Nv extends TransmitThread {
    public static C21572419Nv y;
    public CallbackRunnable _d_p;
    public final LocalServerSocket u;
    public boolean v;
    public String w = "";
    public final Map<String, C2229181C6n> x = new ConcurrentHashMap();
    public static final Pattern z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);
    public static final Pattern A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("Content-Length:", 2);
    public static final Pattern B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("User-Agent:", 2);
    public static final Pattern C = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("Host:", 2);
    public static final Pattern D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("Connection:", 2);
    public static final Pattern E = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("Accept-Encoding:", 2);
    public static final Pattern F = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("Upgrade:", 2);
    public static final Pattern G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("sec-websocket-key:", 2);
    public static final Pattern H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("/app/(.*)", 2);

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public static synchronized C21572419Nv LJFF() {
        if (y == null) {
            synchronized (C21572419Nv.class) {
                if (y == null) {
                    y = new C21572419Nv();
                }
            }
        }
        return y;
    }

    public C21572419Nv() {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("minigame_debug_");
            sb.append(Process.myPid());
            this.u = new LocalServerSocket(StringBuilderCache.release(sb));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.ser4.deb10", "<i", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("DebugServer", "init", e);
        }
    }

    public final void LIZLLL() throws IOException {
        BdpLogger.i("DebugServer", "run");
        BdpLogger.i("DebugServer", "run");
        while (this.v) {
            try {
                final LocalSocket localSocketAccept = this.u.accept();
                ThreadMethodProxy.start(new TransmitThread(localSocketAccept) { // from class: X.19Nw
                    public CallbackRunnable _d_p;
                    public final LocalSocket u;

                    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay((IContextGetter) this);
                            LIZLLL();
                        } finally {
                            StackCarrier.restore((IContextGetter) this);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:66:0x01bf  */
                    /* JADX WARN: Removed duplicated region for block: B:71:0x01cd A[Catch: Exception -> 0x01f9, TryCatch #1 {Exception -> 0x01f9, blocks: (B:3:0x000f, B:4:0x002b, B:6:0x0032, B:50:0x013f, B:51:0x014e, B:53:0x015c, B:62:0x01a4, B:64:0x01b6, B:68:0x01c4, B:80:0x01e1, B:82:0x01e9, B:84:0x01ef, B:71:0x01cd, B:55:0x0168, B:57:0x017d, B:59:0x018f, B:60:0x0195), top: B:95:0x000f, inners: #5 }] */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x01d7  */
                    /* JADX WARN: Removed duplicated region for block: B:78:0x01de  */
                    /* JADX WARN: Removed duplicated region for block: B:84:0x01ef A[Catch: Exception -> 0x01f9, TryCatch #1 {Exception -> 0x01f9, blocks: (B:3:0x000f, B:4:0x002b, B:6:0x0032, B:50:0x013f, B:51:0x014e, B:53:0x015c, B:62:0x01a4, B:64:0x01b6, B:68:0x01c4, B:80:0x01e1, B:82:0x01e9, B:84:0x01ef, B:71:0x01cd, B:55:0x0168, B:57:0x017d, B:59:0x018f, B:60:0x0195), top: B:95:0x000f, inners: #5 }] */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZLLL() throws java.io.IOException {
                        /*
                            Method dump skipped, instructions count: 539
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C21572519Nw.LIZLLL():void");
                    }

                    {
                        this.u = localSocketAccept;
                    }
                });
            } catch (SocketTimeoutException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.ser4.deb10", "com_minigame_merge_miniapp_debug_server_DebugServer_fork_by_async_run", "java/net/SocketTimeoutException", ProfileManager.VERSION);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.mi.me.m.deb.ser4.deb10", "com_minigame_merge_miniapp_debug_server_DebugServer_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("DebugServer", "accept socket", e2);
            }
        }
        BdpLogger.i("DebugServer", "run end");
    }

    public final String LJ() throws JSONException {
        boolean z2;
        boolean z3;
        String str;
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((ConcurrentHashMap) this.x).entrySet().iterator();
        while (it.hasNext()) {
            C2229181C6n c2229181C6n = (C2229181C6n) ((Map.Entry) it.next()).getValue();
            String hostName = this.w;
            c2229181C6n.getClass();
            Intrinsics.checkNotNullParameter(hostName, "hostName");
            JSONObject jSONObject = new JSONObject();
            if (c2229181C6n.LIZLLL.length() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2 && c2229181C6n.LJFF) {
                String str2 = "ws://" + hostName + "/app/" + c2229181C6n.LIZ;
                StringBuilder sb = new StringBuilder("chrome-devtools://devtools/bundled/js_app.html?experiments=true&v8only=true&ws=");
                String strSubstring = str2.substring(5);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                sb.append(strSubstring);
                String string = sb.toString();
                try {
                    if (c2229181C6n.LJI.length() > 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (z3) {
                        str = c2229181C6n.LJI;
                    } else {
                        str = "Unknown littleapp name";
                    }
                    jSONObject.put(MiPushMessage.KEY_TITLE, str + '-' + c2229181C6n.LJ.getAppId());
                    jSONObject.put("id", c2229181C6n.LIZ);
                    jSONObject.put("faviconUrl", c2229181C6n.LJII);
                    jSONObject.put("devtoolsFrontendUrl", string);
                    jSONObject.put("webSocketDebuggerUrl", str2);
                    jSONObject.put("type", "node");
                    jSONObject.put("mpId", c2229181C6n.LJ.getAppId());
                    jSONObject.put("isGame", c2229181C6n.LJ.isGame());
                    jSONObject.put("webSocketInnerUrl", c2229181C6n.LIZIZ());
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.deb.ser4.deb17", "geres1", "org/json/JSONException", ProfileManager.VERSION);
                    AppBrandLogger.e(c2229181C6n.LJIIIIZZ, e);
                }
            }
            jSONArray.put(jSONObject);
        }
        return jSONArray.toString();
    }

    public static void LJI(PrintWriter printWriter, String str, String str2) {
        printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
    }

    public static void LJII(DataOutputStream dataOutputStream, String str, String str2) {
        BdpLogger.i("DebugServer", "writeToRes", str, str2);
        PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(dataOutputStream)), false);
        printWriter.append((CharSequence) "HTTP/1.1 ").append((CharSequence) str2).append((CharSequence) " \r\n");
        LJI(printWriter, "Connection", "close");
        LJI(printWriter, "Content-Type", "application/json");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str.getBytes().length);
        sb.append("");
        LJI(printWriter, "Content-Length", StringBuilderCache.release(sb));
        LJI(printWriter, "Server", "Minigame.DebugServer");
        printWriter.append((CharSequence) "\r\n");
        printWriter.append((CharSequence) str);
        printWriter.flush();
    }
}
