package X;

import android.app.NotificationManager;
import android.os.SystemClock;
import android.service.notification.StatusBarNotification;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.ies.im.core.api.exp.IMAccountChangeOptExperiment;
import com.bytedance.ies.im.core.api.exp.PullConfigAb;
import com.bytedance.ies.im.core.api.net.NetworkState;
import com.bytedance.ies.im.core.core.TokenManager;
import com.bytedance.ies.im.core.opt.SDKMessagePuller;
import com.bytedance.ies.im.core.opt.SendMessageMonitor;
import com.bytedance.ies.im.core.sdk.SDKBridge;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.im.core.service.IMCoreProxyService;
import com.bytedance.ies.im.core.ws.WsBridge;
import com.bytedance.im.core.abtest.PullConfig;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.TraceStruct;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.iescore.depend.NetworkDependImpl;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.14qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20434714qs implements InterfaceC20452714tm, InterfaceC1865560yXP, InterfaceC20352914dg {
    public static volatile boolean b;
    public static volatile boolean c;
    public static boolean e;
    public static long f;
    public static final C20434714qs a = new C20434714qs();
    public static final ActivityStack.OnAppBackGroundListener d = new ActivityStack.OnAppBackGroundListener() { // from class: X.14qu
        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppBackground() {
            C20437814rN.LIZLLL();
            C20429814q5.LIZ(C20437914rO.LIZ, ImsdkModuleTag.PullUserMsg, "onAppBackground");
        }

        @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
        public final void onAppForeground() {
            C20437814rN.LIZLLL();
            C20429814q5.LIZ(C20437914rO.LIZ, ImsdkModuleTag.PullUserMsg, "onAppForeground");
            PullConfig pullConfig = (PullConfig) PullConfigAb.LIZIZ.getValue();
            if (pullConfig != null && pullConfig.LIZ()) {
                C20437814rN.LIZJ();
                Callable callable = new Callable() { // from class: X.14rS
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z = false;
                        try {
                            C20437814rN.LJI();
                            Object systemService = C1740710vI2.LIZJ().getSystemService("notification");
                            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                            StatusBarNotification[] activeNotifications = ((NotificationManager) systemService).getActiveNotifications();
                            if (activeNotifications != null && activeNotifications.length != 0) {
                                long jCoerceAtLeast = 0;
                                for (StatusBarNotification statusBarNotification : activeNotifications) {
                                    jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(jCoerceAtLeast, statusBarNotification.getNotification().when);
                                }
                                if (jCoerceAtLeast > C20440514ro.LIZ) {
                                    C20440514ro.LIZ = jCoerceAtLeast;
                                    z = true;
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.exp1.AbFixAppBackgroundSetting", "hasNotification", "java/lang/Throwable", ProfileManager.VERSION);
                            C20437814rN.LIZLLL();
                            C20429814q5.LIZ(C20437914rO.LIZ, ImsdkModuleTag.PullUserMsg, "manualPullMessage checkNotification error");
                        }
                        if (z) {
                            SDKMessagePuller.LIZ.LIZLLL(8, "onAppForeground_at_once");
                        } else {
                            SDKMessagePuller.LIZ.LIZLLL(8, "onAppForeground");
                        }
                        return Unit.INSTANCE;
                    }
                };
                Intrinsics.checkNotNullParameter(callable, "callable");
                ImTask.callInBackground("SDKMessagePuller_onAppForeground", callable);
            }
        }
    };

    public final void LIZ() {
        if (b) {
            return;
        }
        synchronized (this) {
            if (b) {
                return;
            }
            int i = IMCoreProxyService.LIZIZ;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - IMCoreProxyService.LIZ;
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("session_list initPlatform: ");
            sb.append(b);
            sb.append(", ");
            sb.append(0);
            sb.append(", ");
            sb.append(jElapsedRealtime);
            c20437914rO.LIZJ("PlatformManager", StringBuilderCache.release(sb));
            C20434714qs c20434714qs = a;
            c20434714qs.LIZIZ(PlatformAbility.LIZIZ.getBusinessCommon().LJIIJJI());
            StringsKt__StringNumberConversionsKt.toLongOrNull(C20437814rN.LIZ().LIZLLL());
            C20437814rN.LIZ().LIZ(c20434714qs);
            C20437814rN.LJ();
            NetworkDependImpl.LIZ.LIZ(c20434714qs);
            WsBridge wsBridge = WsBridge.a;
            wsBridge.LJFF(c20434714qs);
            SendMessageMonitor sendMessageMonitor = SendMessageMonitor.a;
            sendMessageMonitor.getClass();
            wsBridge.LJFF(sendMessageMonitor);
            TokenManager.r.getClass();
            ((CopyOnWriteArraySet) TokenManager.w.getValue()).add(sendMessageMonitor);
            C20437814rN.LIZ().LIZ(sendMessageMonitor);
            SDKManager.a.LJII("initPlatform", IMEnum.LoginSdkSource.INIT);
            b = true;
        }
    }

    @Override // X.InterfaceC20352914dg
    public void onLogConnectEvent(String str) {
        C1856470yIk.onLogConnectEvent(this, str);
    }

    public final void LIZIZ(long j) {
        if (c) {
            return;
        }
        synchronized (this) {
            if (c) {
                return;
            }
            PullConfig pullConfig = (PullConfig) PullConfigAb.LIZIZ.getValue();
            ActivityStack.OnAppBackGroundListener onAppBackGroundListener = d;
            if (onAppBackGroundListener != null && pullConfig != null && pullConfig.LIZ()) {
                ActivityStack.removeAppBackGroundListener(onAppBackGroundListener);
                ActivityStack.addAppBackGroundListener(onAppBackGroundListener);
            }
            SDKManager.n = j;
            C20437814rN.LIZLLL();
            C20437914rO.LIZ.LIZJ("SDKManager", "call pre init");
            C20437814rN.LJI();
            SDKManager.o.preInit(C1740710vI2.LIZJ(), SDKBridge.LIZ, "preInit");
            c = true;
        }
    }

    @Override // X.InterfaceC1865560yXP
    public final void LIZLLL(C1865490yXI stateInfo) {
        boolean z;
        Intrinsics.checkNotNullParameter(stateInfo, "stateInfo");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkStateChanged: ");
        sb.append(stateInfo);
        c20437914rO.LIZJ("PlatformManager", StringBuilderCache.release(sb));
        if (stateInfo.LIZ == NetworkState.CONNECTED) {
            z = true;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jAbs = Math.abs(jCurrentTimeMillis - f);
            if (!e && jAbs > 300) {
                SDKMessagePuller.LIZ.LJ(SDKMessagePuller.Reason.NET, "net_connect_1");
            } else {
                C20437814rN.LIZLLL();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onNetworkStateChanged: lastNetIsConnected = ");
                sb2.append(e);
                sb2.append(" lastNet = ");
                sb2.append(jAbs);
                c20437914rO.LIZJ("PlatformManager", StringBuilderCache.release(sb2));
            }
            f = jCurrentTimeMillis;
        } else {
            z = false;
        }
        e = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c1  */
    @Override // X.InterfaceC20352914dg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(X.C1354600lFH r17) {
        /*
            r16 = this;
            java.lang.String r0 = "stateInfo"
            r7 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.C20437814rN.LIZLLL()
            X.14rO r3 = X.C20437914rO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onStateChanged: "
            r1.append(r0)
            com.bytedance.common.wschannel.event.ConnectionState r0 = r7.LIZ
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "PlatformManager"
            r3.LIZJ(r0, r1)
            com.bytedance.ies.im.core.opt.SDKMessagePuller r6 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LIZ
            r6.getClass()
            com.bytedance.common.wschannel.event.ConnectionState r0 = r7.LIZ
            int r1 = r0.ordinal()
            com.bytedance.common.wschannel.event.ConnectionState r0 = com.bytedance.common.wschannel.event.ConnectionState.CONNECTED
            int r0 = r0.ordinal()
            r5 = 0
            if (r1 != r0) goto Le2
            r4 = 1
        L38:
            com.bytedance.im.core.abtest.PullConfig r0 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LIZLLL
            boolean r0 = r0.LJ()
            if (r0 == 0) goto La3
            X.C20437814rN.LIZLLL()
            com.bytedance.im.core.utils.ImsdkModuleTag r2 = com.bytedance.im.core.utils.ImsdkModuleTag.PullUserMsg
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "SDKMessagePuller onStateChanged isConnected :"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C20429814q5.LIZ(r3, r2, r0)
            r14 = 0
            if (r4 == 0) goto Lcf
            long r8 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJI
            int r0 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r0 <= 0) goto L68
            long r1 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJII
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 >= 0) goto La3
        L68:
            long r12 = android.os.SystemClock.uptimeMillis()
            com.bytedance.ies.im.core.opt.SDKMessagePuller.LJI = r12
            long r1 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJII
            int r0 = (r1 > r14 ? 1 : (r1 == r14 ? 0 : -1))
            if (r0 > 0) goto Lc8
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.15vB r0 = r0.getBusinessCommon()
            long r1 = r0.LJIIJ()
        L7e:
            long r12 = r12 - r1
        L7f:
            long r2 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LIZJ
            long r0 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJIIIZ
            long r2 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r0)
            long r10 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJIIIIZZ
            long r8 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJII
            int r0 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r0 > 0) goto Lc1
            long r12 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJI
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.15vB r0 = r0.getBusinessCommon()
            long r0 = r0.LJIIJ()
            long r0 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r0)
            long r12 = r12 - r0
        La0:
            long r10 = r10 + r12
            com.bytedance.ies.im.core.opt.SDKMessagePuller.LJIIIIZZ = r10
        La3:
            com.bytedance.im.core.abtest.PullMsgConfig r0 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJ
            boolean r0 = r0.LJ()
            if (r0 == 0) goto Lb4
            if (r4 == 0) goto Lbd
            com.bytedance.ies.im.core.opt.SDKMessagePuller$Reason r1 = com.bytedance.ies.im.core.opt.SDKMessagePuller.Reason.WS
            java.lang.String r0 = "onStateChanged"
            r6.LJ(r1, r0)
        Lb4:
            X.C20437814rN.LIZIZ()
            com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl r0 = com.ss.android.ugc.aweme.im.sdk.iescore.client.ClientBridgeImpl.LIZ
            r0.LJJIJL(r7)
            return
        Lbd:
            r6.LIZIZ(r5)
            goto Lb4
        Lc1:
            int r0 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r0 >= 0) goto La0
            long r2 = r2 - r8
            long r12 = r12 - r2
            goto La0
        Lc8:
            int r0 = (r1 > r12 ? 1 : (r1 == r12 ? 0 : -1))
            if (r0 < 0) goto L7e
            r12 = 0
            goto L7f
        Lcf:
            long r8 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJI
            int r0 = (r8 > r14 ? 1 : (r8 == r14 ? 0 : -1))
            if (r0 <= 0) goto La3
            long r1 = com.bytedance.ies.im.core.opt.SDKMessagePuller.LJII
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 >= 0) goto La3
            long r0 = android.os.SystemClock.uptimeMillis()
            com.bytedance.ies.im.core.opt.SDKMessagePuller.LJII = r0
            goto La3
        Le2:
            r4 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20434714qs.LJIIJJI(X.0lFH):void");
    }

    @Override // X.InterfaceC20352914dg
    public final void LJ(WsChannelMsg channelMsg, TraceStruct traceStruct) {
        Intrinsics.checkNotNullParameter(channelMsg, "channelMsg");
        Intrinsics.checkNotNullParameter(traceStruct, "traceStruct");
    }

    @Override // X.InterfaceC20452714tm
    public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
        AccountChangeType accountChangeType;
        String str;
        Long longOrNull;
        Intrinsics.checkNotNullParameter(type, "type");
        String string = null;
        if (IMAccountChangeOptExperiment.LIZ()) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAccountChange: ");
            sb.append(type);
            sb.append(", ");
            if (c20440214rl != null) {
                string = c20440214rl.LIZ;
            }
            sb.append(string);
            c20437914rO.LIZJ("PlatformManager", StringBuilderCache.release(sb));
            SDKManager.a.onAccountChange(type, c20440214rl);
            TokenManager.r.LJIIJJI(type, type, c20440214rl);
            return;
        }
        String str2 = "";
        String string2 = C1103850eiq.LIZ().getString("last_login_uid", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        if (c20440214rl != null && (str = c20440214rl.LIZ) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            string = longOrNull.toString();
        }
        Keva kevaLIZ = C1103850eiq.LIZ();
        if (string != null) {
            str2 = string;
        }
        kevaLIZ.storeString("last_login_uid", str2);
        AccountChangeType accountChangeType2 = AccountChangeType.UNKNOWN;
        if (C20437814rN.LIZ().LJ() && string != null && string.length() != 0) {
            if (string2.length() == 0 && C1748690vUu.LIZ(string)) {
                accountChangeType = AccountChangeType.LOGIN;
            } else if (string2.length() > 0 && C1748690vUu.LIZ(string) && !Intrinsics.areEqual(string2, string)) {
                accountChangeType = AccountChangeType.SWITCH;
            } else {
                accountChangeType = accountChangeType2;
            }
        } else {
            accountChangeType = AccountChangeType.LOGOUT;
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO2 = C20437914rO.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onAccountChange: ");
        sb2.append(type);
        sb2.append(", ");
        sb2.append(accountChangeType);
        sb2.append(", ");
        sb2.append(string2);
        sb2.append(", ");
        sb2.append(string);
        c20437914rO2.LIZJ("PlatformManager", StringBuilderCache.release(sb2));
        if (accountChangeType == accountChangeType2) {
            return;
        }
        SDKManager.a.onAccountChange(accountChangeType, c20440214rl);
        TokenManager.r.LJIIJJI(type, accountChangeType, c20440214rl);
    }
}
