package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1507550pDy implements InterfaceC518480KEx {
    public final Context LIZ;
    public final C970770bGC LIZIZ;
    public InterfaceC1507600pE3 LIZJ;
    public int LIZLLL;
    public final String LJ;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034 A[DONT_GENERATE] */
    @Override // X.InterfaceC518480KEx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r8 = this;
            monitor-enter(r8)
            int r0 = r8.LIZLLL     // Catch: java.lang.Throwable -> L3b
            monitor-exit(r8)
            r7 = -1
            if (r0 == r7) goto L3a
            r6 = r8
            X.0pE1 r6 = (X.C1507580pE1) r6
            r5 = 0
            X.0pCm r0 = r6.LJFF     // Catch: java.lang.Throwable -> L15
            if (r0 == 0) goto L30
            com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient r0 = r0.LIZ     // Catch: java.lang.Throwable -> L15
            r0.stopConnection()     // Catch: java.lang.Throwable -> L15
            goto L30
        L15:
            r4 = move-exception
            java.lang.String r3 = "c.b.sd.xb.cn.web3.ut.ttn4"
            java.lang.String r2 = "stocon9rea1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L27
            java.lang.String r0 = "Task.ttnet:stopConnection error"
            com.bytedance.sdk.xbridge.cn.XBridge.LIZ(r0)     // Catch: java.lang.Throwable -> L27
            goto L30
        L27:
            r1 = move-exception
            X.0pE3 r0 = r6.LIZJ
            if (r0 == 0) goto L2f
            r0.onClosed(r5)
        L2f:
            throw r1
        L30:
            X.0pE3 r0 = r6.LIZJ
            if (r0 == 0) goto L37
            r0.onClosed(r5)
        L37:
            r8.LIZIZ(r7)
        L3a:
            return
        L3b:
            r0 = move-exception
            monitor-exit(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1507550pDy.LIZ():void");
    }

    public final void LIZLLL() {
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        String string;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) this.LIZ.getSystemService("connectivity");
            if (connectivityManager != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                    C1507580pE1 c1507580pE1 = (C1507580pE1) this;
                    C1506810pCm c1506810pCm = c1507580pE1.LJFF;
                    if (c1506810pCm != null) {
                        HashMap map = new HashMap();
                        HashMap map2 = new HashMap();
                        JSONObject jSONObject = c1507580pE1.LIZIZ.LIZIZ;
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
                        JSONArray jSONArray = c1507580pE1.LIZIZ.LIZJ;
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
                        List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(c1507580pE1.LIZIZ.LIZ);
                        if (listListOf != null && !listListOf.isEmpty()) {
                            c1506810pCm.LIZ.openConnection(map, map2, listListOf, false, false);
                            return;
                        }
                        return;
                    }
                    return;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.xb.cn.web3.ut.ttn3", "iscon9", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "";
            }
            XBridge.LIZ(message);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("net error, url = ");
        sb2.append(this.LJ);
        XBridge.LIZ(StringBuilderCache.release(sb2));
        InterfaceC1507600pE3 interfaceC1507600pE3 = this.LIZJ;
        if (interfaceC1507600pE3 != null) {
            interfaceC1507600pE3.onFailed("net error");
        }
    }

    public final synchronized void LIZIZ(int i) {
        this.LIZLLL = i;
    }

    public final void LIZJ(C1506970pD2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
    }

    public AbstractC1507550pDy(Context context, C970770bGC requestTask) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
        this.LIZ = context;
        this.LIZIZ = requestTask;
        this.LIZLLL = -1;
        this.LJ = requestTask.LIZ;
    }
}
