package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.push.BuildConfig;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0P9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644470P9m implements InterfaceC300460BjN {
    public static C644460P9l LIZIZ;
    public static C644510P9q LIZJ;
    public static C645280PCp LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static C300420BjJ LJIIIIZZ;
    public static final C644490P9o LJIIJJI;
    public static final C644470P9m LIZ = new C644470P9m();
    public static String LJII = "";
    public static final C300390BjG LJIIIZ = new InterfaceC644530P9s() { // from class: X.0BjG
        @Override // X.InterfaceC644530P9s
        public final void LJ() {
            ALogger.i("AdventureLinkService", "onSelfLeaveRtcRoomSuccess");
        }

        @Override // X.InterfaceC644530P9s
        public final void LIZ(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRemoteRtcUserJoined, rtcUserId: ");
            sb.append(str);
            ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC644530P9s
        public final void LIZIZ(String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRemoteRtcUserLeave, rtcUserId: ");
            sb.append(str);
            ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0BjH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C644470P9m c644470P9m = C644470P9m.LIZ;
                    C644470P9m.LJ("remote_user_leave", false);
                }
            });
        }

        @Override // X.InterfaceC644530P9s
        public final void LIZLLL(int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSelfJoinRtcRoomFailed, errorCode: ");
            sb.append(i);
            ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0BjI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C644470P9m c644470P9m = C644470P9m.LIZ;
                    C644470P9m.LJ("self_user_join_failed", false);
                }
            });
        }

        @Override // X.InterfaceC644530P9s
        public final void LIZJ(String rtcRoomId, String rtcUserId) {
            Intrinsics.checkNotNullParameter(rtcRoomId, "rtcRoomId");
            Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSelfJoinRtcRoomSuccess, rtcRoomId: ");
            sb.append(rtcRoomId);
            sb.append(", rtcUserId: ");
            sb.append(rtcUserId);
            ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
            C644470P9m c644470P9m = C644470P9m.LIZ;
            C644470P9m.LIZJ("onSelfJoinRtcRoomSuccess", true);
        }
    };
    public static final C644520P9r LJIIJ = new InterfaceC644540P9t() { // from class: X.0P9r
        @Override // X.InterfaceC644540P9t
        public final void LJ() {
            ALogger.i("AdventureLinkService", "onFirstLocalAudioFrame");
        }

        @Override // X.InterfaceC644540P9t
        public final void LIZIZ(boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLocalAudioPublishStateChanged, isPublishOpen: ");
            sb.append(z);
            ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
        }

        @Override // X.InterfaceC644540P9t
        public final void LIZLLL(boolean z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLocalAudioCaptureStateChanged, isCaptureOpen: ");
            sb.append(z);
            ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
        }
    };

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0BjG] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0P9r] */
    static {
        C644490P9o c644490P9o = new C644490P9o();
        LJIIJJI = c644490P9o;
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null) {
            iMiddlewareHostApp.registerLiveLifeCycleListener(c644490P9o);
        }
    }

    public static void LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release, source: ");
        sb.append(str);
        ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
        LJFF = false;
        LJI = false;
        C644460P9l c644460P9l = LIZIZ;
        if (c644460P9l != null) {
            c644460P9l.LIZ();
        }
        LIZIZ = null;
        C644510P9q c644510P9q = LIZJ;
        if (c644510P9q != null) {
            ALogger.i("AdventureLinkSecurityManager", BuildConfig.BUILD_TYPE);
            c644510P9q.LIZIZ.clear();
        }
        LIZJ = null;
        LIZJ(BuildConfig.BUILD_TYPE, false);
        final C645280PCp c645280PCp = LIZLLL;
        if (c645280PCp != null) {
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0PCo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IRoomEventHub eventHub;
                    MutableLiveData<Boolean> playerMute;
                    ALogger.i("AdventureMediaManager", "onDestroy");
                    ILivePlayerClient iLivePlayerClient = c645280PCp.LIZ;
                    if (iLivePlayerClient != null && (eventHub = iLivePlayerClient.getEventHub()) != null && (playerMute = eventHub.getPlayerMute()) != null) {
                        playerMute.removeObserver(c645280PCp.LIZIZ);
                    }
                }
            });
        }
        LIZLLL = null;
        LJ = false;
        LJII = "";
    }

    @Override // X.InterfaceC300460BjN
    public final void LIZ(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRtcRoom, source: ");
        sb.append(str);
        ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
        ToastUtil.showDebugToast("checkRtcRoom");
        C644460P9l c644460P9l = LIZIZ;
        boolean z = false;
        if (c644460P9l != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("checkRtcRoom, isSelfJoinedRTCRoom: ");
            sb2.append(c644460P9l.LJ);
            sb2.append(", isRemoteJoinedRTCRoom: ");
            sb2.append(c644460P9l.LJFF);
            ALogger.i("AdventureLinkEngine", StringBuilderCache.release(sb2));
            if (c644460P9l.LJ && c644460P9l.LJFF) {
                z = true;
            }
        }
        LJ(str, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r10) throws org.json.JSONException {
        /*
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "leaveRtcRoom, source: "
            r1.append(r0)
            r1.append(r10)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "AdventureLinkService"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            if (r10 != 0) goto L19
            java.lang.String r10 = "unknown"
        L19:
            java.lang.String r0 = "reason"
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            r8.put(r0, r10)
            java.lang.String r1 = "adventure_call_user_type"
            java.lang.String r0 = X.C300470BjO.LIZ
            r8.put(r1, r0)
            java.lang.String r1 = "code"
            java.lang.String r0 = "native"
            r8.put(r1, r0)
            com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness r3 = com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness.MultiRevenue
            com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent r4 = com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent.AdventureCall
            java.lang.String r5 = "adventure_call_leave_rtc_room"
            r6 = 0
            r7 = 0
            r9 = 88
            X.C936650aNA.LIZIZ(r3, r4, r5, r6, r7, r8, r9)
            r5 = 1
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r4 = 0
            r0[r6] = r8
            java.lang.Object[] r1 = java.util.Arrays.copyOf(r0, r5)
            java.lang.String r0 = "leaveRtcRoom, extra: %s"
            java.lang.String r1 = java.lang.String.format(r0, r1)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "AdventureFullLinkMonitor"
            com.bytedance.android.live.core.log.ALogger.d(r0, r1)
            java.lang.String r2 = "leaveRtcRoom"
            com.bytedance.android.live.core.utils.ToastUtil.showDebugToast(r2)
            X.0P9l r1 = X.C644470P9m.LIZIZ
            if (r1 == 0) goto Lb3
            java.lang.String r0 = "AdventureLinkEngine"
            com.bytedance.android.live.core.log.ALogger.i(r0, r2)
            com.ss.bytertc.engine.RTCRoom r0 = r1.LIZJ
            if (r0 == 0) goto L6d
            r0.leaveRoom()
        L6d:
            X.0CAc r0 = r1.LIZ
            if (r0 == 0) goto Lb3
            X.0Ovs r7 = r0.getLiveStream()
            if (r7 == 0) goto Lb3
            r3 = 9200013(0x8c618d, float:1.2891964E-38)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7)
            java.lang.String r1 = "adventure leave rtc room"
            if (r0 != 0) goto Lb7
            java.lang.Object[] r8 = new java.lang.Object[r5]
            r8[r4] = r1
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r7, r8)
            if (r0 != 0) goto Lb7
            com.bytedance.helios.statichook.api.HeliosApiHook r3 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r3.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r10 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(Ljava/lang/String;)V"
            r10.<init>(r4, r0)
            r0 = 1207813570(0x47fdc5c2, float:129931.516)
            r10.setHashTokenValue(r0)
            r10.psm = r4
            r4 = 9200013(0x8c618d, float:1.2891964E-38)
            java.lang.String r5 = "com/bytedance/android/live/pushstream/ILiveStream"
            java.lang.String r6 = "stopAudioCapture"
            java.lang.String r9 = "void"
            com.bytedance.helios.statichook.api.Result r0 = r3.preInvoke(r4, r5, r6, r7, r8, r9, r10)
            boolean r0 = r0.isIntercept()
            if (r0 == 0) goto Lb7
        Lb3:
            LIZLLL(r2)
            return
        Lb7:
            r7.LJJJJLI(r1)
            goto Lb3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C644470P9m.LIZIZ(java.lang.String):void");
    }

    public static void LIZJ(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteLiveRoom, isMute: ");
        sb.append(z);
        sb.append(", source: ");
        sb.append(str);
        sb.append(", isMuteByAdventure: ");
        sb.append(LJ);
        ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
        if (z) {
            final boolean z2 = true;
            LJ = true;
            final C645280PCp c645280PCp = LIZLLL;
            if (c645280PCp != null) {
                MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0PBM
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("muteLiveRoom, isMute: ");
                        sb2.append(z2);
                        ALogger.i("AdventureMediaManager", StringBuilderCache.release(sb2));
                        if (z2) {
                            ILivePlayerClient iLivePlayerClientLIZ = c645280PCp.LIZ();
                            if (iLivePlayerClientLIZ != null) {
                                iLivePlayerClientLIZ.mute("AdventureMediaManager.muteLiveRoom");
                                return;
                            }
                            return;
                        }
                        ILivePlayerClient iLivePlayerClientLIZ2 = c645280PCp.LIZ();
                        if (iLivePlayerClientLIZ2 == null) {
                            return;
                        }
                        iLivePlayerClientLIZ2.unmute("AdventureMediaManager.muteLiveRoom");
                    }
                });
                return;
            }
            return;
        }
        if (!LJ) {
            return;
        }
        final boolean z3 = false;
        LJ = false;
        final C645280PCp c645280PCp2 = LIZLLL;
        if (c645280PCp2 == null) {
            return;
        }
        MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0PBM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("muteLiveRoom, isMute: ");
                sb2.append(z3);
                ALogger.i("AdventureMediaManager", StringBuilderCache.release(sb2));
                if (z3) {
                    ILivePlayerClient iLivePlayerClientLIZ = c645280PCp2.LIZ();
                    if (iLivePlayerClientLIZ != null) {
                        iLivePlayerClientLIZ.mute("AdventureMediaManager.muteLiveRoom");
                        return;
                    }
                    return;
                }
                ILivePlayerClient iLivePlayerClientLIZ2 = c645280PCp2.LIZ();
                if (iLivePlayerClientLIZ2 == null) {
                    return;
                }
                iLivePlayerClientLIZ2.unmute("AdventureMediaManager.muteLiveRoom");
            }
        });
    }

    public static void LJ(String str, boolean z) throws JSONException {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        Boolean boolValueOf4;
        boolean z2;
        boolean z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendCheckRtcRoomResult, success: ");
        sb.append(z);
        sb.append(", source: ");
        sb.append(str);
        sb.append(", isSelfJoin: ");
        C644460P9l c644460P9l = LIZIZ;
        if (c644460P9l != null) {
            boolValueOf = Boolean.valueOf(c644460P9l.LJ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", isRemoteJoin: ");
        C644460P9l c644460P9l2 = LIZIZ;
        if (c644460P9l2 != null) {
            boolValueOf2 = Boolean.valueOf(c644460P9l2.LJFF);
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkRtcRoom ");
        sb2.append(z);
        sb2.append(", self: ");
        C644460P9l c644460P9l3 = LIZIZ;
        if (c644460P9l3 != null) {
            boolValueOf3 = Boolean.valueOf(c644460P9l3.LJ);
        } else {
            boolValueOf3 = null;
        }
        sb2.append(boolValueOf3);
        sb2.append(", remote: ");
        C644460P9l c644460P9l4 = LIZIZ;
        if (c644460P9l4 != null) {
            boolValueOf4 = Boolean.valueOf(c644460P9l4.LJFF);
        } else {
            boolValueOf4 = null;
        }
        sb2.append(boolValueOf4);
        sb2.append(", ");
        sb2.append(str);
        ToastUtil.showDebugToast(StringBuilderCache.release(sb2));
        if (str == null) {
            str = "unknown";
        }
        String rtcExtInfo = LJII;
        C644460P9l c644460P9l5 = LIZIZ;
        if (c644460P9l5 != null) {
            z2 = c644460P9l5.LJ;
            z3 = c644460P9l5.LJFF;
        } else {
            z2 = false;
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(rtcExtInfo, "rtcExtInfo");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        jSONObject.put("adventure_call_user_type", C300470BjO.LIZ);
        jSONObject.put("adventure_call_rtc_ext_info", rtcExtInfo);
        jSONObject.put("isSuccess", z);
        jSONObject.put("isSelfUserJoinSuccess", z2);
        jSONObject.put("isRemoteUserJoinSuccess", z3);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiRevenue, MultiTraceData$TraceEvent.AdventureCall, "adventure_call_check_rtc_room", 0, null, jSONObject, 88);
        String str2 = String.format("checkRtcRoom, extra: %s", Arrays.copyOf(new Object[]{jSONObject}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ALogger.d("AdventureFullLinkMonitor", str2);
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("success", Boolean.valueOf(z));
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.addProperty("type", "check_rtc_room");
        jsonObject2.add("data", jsonObject);
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("adventure", jsonObject2, "adventure_event", false);
        }
        if (z) {
            MainThreadPostUtils.LIZIZ(new RunnableC300430BjK(null));
        } else {
            LIZIZ("check_rtc_room_failed");
        }
    }
}
