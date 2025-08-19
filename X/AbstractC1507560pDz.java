package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1507560pDz implements InterfaceC1507040pD9 {
    public final Context LIZ;
    public final C970780bGD LIZIZ;
    public InterfaceC1507590pE2 LIZJ;
    public int LIZLLL;
    public final String LJ;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0036 A[DONT_GENERATE] */
    @Override // X.InterfaceC1507040pD9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r8 = this;
            monitor-enter(r8)
            int r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> L3d
            monitor-exit(r8)
            r7 = -1
            if (r0 == r7) goto L3c
            r6 = r8
            X.0pE0 r6 = (X.C1507570pE0) r6
            r5 = 0
            X.0pCu r0 = r6.LJFF     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L32
            com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient r0 = r0.LIZ     // Catch: java.lang.Throwable -> L15
            r0.stopConnection()     // Catch: java.lang.Throwable -> L15
            goto L32
        L15:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.xb.web3.ut.ttn4"
            java.lang.String r2 = "stocon9rea1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L29
            java.lang.String r1 = "Task.ttnet"
            java.lang.String r0 = "stopConnection error"
            com.ss.android.agilelogger.ALog.w(r1, r0)     // Catch: java.lang.Throwable -> L29
            goto L32
        L29:
            r1 = move-exception
            X.0pE2 r0 = r6.LIZJ
            if (r0 == 0) goto L31
            r0.onClosed(r5)
        L31:
            throw r1
        L32:
            X.0pE2 r0 = r6.LIZJ
            if (r0 == 0) goto L39
            r0.onClosed(r5)
        L39:
            r8.LIZIZ(r7)
        L3c:
            return
        L3d:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1507560pDz.LIZ():void");
    }

    public final void LIZLLL() {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        String string;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.LIZ.getSystemService("connectivity");
            if (connectivityManager != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    C1507570pE0 c1507570pE0 = (C1507570pE0) this;
                    C1506890pCu c1506890pCu = c1507570pE0.LJFF;
                    if (c1506890pCu != null) {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        JSONObject jSONObject = c1507570pE0.LIZIZ.LIZIZ;
                        if (jSONObject != null) {
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (next.length() != 0) {
                                    Object objOpt = jSONObject.opt(next);
                                    if (objOpt == null || (string = objOpt.toString()) == null) {
                                        string = "";
                                    }
                                    map2.put(next, string);
                                }
                            }
                        }
                        JSONArray jSONArray = c1507570pE0.LIZIZ.LIZJ;
                        if (jSONArray != null) {
                            int length = jSONArray.length();
                            StringBuilder sb = new StringBuilder();
                            for (int i = 0; i < length; i++) {
                                sb.append(jSONArray.optString(i));
                                if (i != length - 1) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                            }
                            String string2 = sb.toString();
                            Intrinsics.checkNotNullExpressionValue(string2, "protocolBuilder.toString()");
                            if (string2.length() > 0) {
                                map2.put("Sec-WebSocket-Protocol", string2);
                            }
                        }
                        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1507570pE0.LIZIZ.LIZ);
                        if (listListOf != null && !listListOf.isEmpty()) {
                            c1506890pCu.LIZ.openConnection(map, map2, listListOf, false, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.xb.web3.ut.ttn3", "iscon9", "java/lang/Exception", ProfileManager.VERSION);
            ALog.stacktrace(6, C1512820pMT.LIZ, e.getStackTrace());
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("net error, url = ");
        sb2.append(this.LJ);
        ALog.w("Task.base", StringBuilderCache.release(sb2));
        InterfaceC1507590pE2 interfaceC1507590pE2 = this.LIZJ;
        if (interfaceC1507590pE2 != null) {
            interfaceC1507590pE2.onFailed("net error");
        }
    }

    public final synchronized void LIZIZ(int i) {
        this.LIZLLL = i;
    }

    public final void LIZJ(C1507010pD6 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
    }

    public AbstractC1507560pDz(Context context, C970780bGD requestTask) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
        this.LIZ = context;
        this.LIZIZ = requestTask;
        this.LIZLLL = -1;
        this.LJ = requestTask.LIZ;
    }
}
