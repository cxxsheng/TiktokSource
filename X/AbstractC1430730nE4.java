package X;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nE4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1430730nE4 implements InterfaceC1422200n0J, InterfaceC2229131C6i {
    public final Context LIZ;
    public final C967890bBY LIZIZ;
    public InterfaceC1430740nE5 LIZJ;
    public int LIZLLL;

    /* JADX WARN: Removed duplicated region for block: B:20:0x002c A[DONT_GENERATE] */
    @Override // X.InterfaceC1422200n0J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r7 = this;
            monitor-enter(r7)
            int r0 = r7.LIZLLL     // Catch: java.lang.Throwable -> L33
            monitor-exit(r7)
            r6 = -1
            if (r0 == r6) goto L32
            r5 = r7
            X.0nE3 r5 = (X.C1430720nE3) r5
            com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient r0 = r5.LJ     // Catch: java.lang.Throwable -> L12
            if (r0 == 0) goto L28
            r0.stopConnection()     // Catch: java.lang.Throwable -> L12
            goto L28
        L12:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.ann.web3.ttn4"
            java.lang.String r2 = "stocon9rea1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L1f
            goto L28
        L1f:
            r1 = move-exception
            X.0nE5 r0 = r5.LIZJ
            if (r0 == 0) goto L27
            r0.onClosed()
        L27:
            throw r1
        L28:
            X.0nE5 r0 = r5.LIZJ
            if (r0 == 0) goto L2f
            r0.onClosed()
        L2f:
            r7.LIZJ(r6)
        L32:
            return
        L33:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1430730nE4.LIZ():void");
    }

    public final void LIZLLL() {
        Object systemService;
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        IWsClient iWsClient;
        Unit unit;
        Unit unit2;
        String string;
        try {
            systemService = this.LIZ.getSystemService("connectivity");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.web3.bas138", "iscon9", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if ((systemService instanceof ConnectivityManager) && (connectivityManager = (ConnectivityManager) systemService) != null && (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected() && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
            C1430720nE3 c1430720nE3 = (C1430720nE3) this;
            String str = c1430720nE3.LIZIZ.LIZ;
            if (str != null && !StringsKt__StringsKt.isBlank(str) && (iWsClient = c1430720nE3.LJ) != null) {
                HashMap map = new HashMap();
                HashMap map2 = new HashMap();
                try {
                    JsonObject jsonObject = c1430720nE3.LIZIZ.LIZIZ;
                    if (jsonObject != null) {
                        for (String str2 : jsonObject.keySet()) {
                            if (str2.length() != 0) {
                                JsonElement jsonElement = jsonObject.get(str2);
                                if (jsonElement == null || (string = jsonElement.toString()) == null) {
                                    string = "";
                                }
                                map2.put(str2, string);
                            }
                        }
                        unit2 = Unit.INSTANCE;
                    } else {
                        unit2 = null;
                    }
                    Result.m1866constructorimpl(unit2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.ann.web3.ttn4", "set3hea", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                try {
                    List<String> list = c1430720nE3.LIZIZ.LIZJ;
                    if (list != null) {
                        int size = list.size();
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < size; i++) {
                            sb.append(list.get(i));
                            if (i != size - 1) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            }
                        }
                        String string2 = sb.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "protocolBuilder.toString()");
                        if (string2.length() > 0) {
                            map2.put("Sec-WebSocket-Protocol", string2);
                        }
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.m1866constructorimpl(unit);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.a.ann.web3.ttn4", "set3hea", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th3));
                }
                iWsClient.openConnection(map, map2, CollectionsKt__CollectionsJVMKt.listOf(c1430720nE3.LIZIZ.LIZ), false, false);
                return;
            }
            return;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        InterfaceC1430740nE5 interfaceC1430740nE5 = this.LIZJ;
        if (interfaceC1430740nE5 != null) {
            interfaceC1430740nE5.onFailed("net error");
        }
    }

    public final synchronized void LIZJ(int i) {
        this.LIZLLL = i;
    }

    public AbstractC1430730nE4(Context context, C967890bBY requestTask) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestTask, "requestTask");
        this.LIZ = context;
        this.LIZIZ = requestTask;
        this.LIZLLL = -1;
    }

    @Override // X.InterfaceC2229131C6i
    public final void LIZIZ(int i, String reason) {
        if (i != 2) {
            if (i == 4) {
                synchronized (this) {
                    this.LIZLLL = 1;
                }
                InterfaceC1430740nE5 interfaceC1430740nE5 = this.LIZJ;
                if (interfaceC1430740nE5 != null) {
                    interfaceC1430740nE5.onConnected();
                    return;
                }
                return;
            }
            return;
        }
        if (reason != null && reason.length() != 0) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            InterfaceC1430740nE5 interfaceC1430740nE52 = this.LIZJ;
            if (interfaceC1430740nE52 != null) {
                interfaceC1430740nE52.onFailed(reason);
                return;
            }
            return;
        }
        InterfaceC1430740nE5 interfaceC1430740nE53 = this.LIZJ;
        if (interfaceC1430740nE53 != null) {
            interfaceC1430740nE53.onFailed("unknown error");
        }
    }

    @Override // X.InterfaceC2229131C6i
    public final void onMessage(byte[] bArr, int i) {
        String str;
        if (1 == i) {
            if (bArr != null) {
                Charset UTF_8 = StandardCharsets.UTF_8;
                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                str = new String(bArr, UTF_8);
            } else {
                str = "";
            }
            InterfaceC1430740nE5 interfaceC1430740nE5 = this.LIZJ;
            if (interfaceC1430740nE5 != null) {
                interfaceC1430740nE5.onMessage(str);
                return;
            }
            return;
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        InterfaceC1430740nE5 interfaceC1430740nE52 = this.LIZJ;
        if (interfaceC1430740nE52 == null) {
            return;
        }
        interfaceC1430740nE52.onMessage(bArr);
    }
}
