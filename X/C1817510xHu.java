package X;

import X.AbstractC1814990xDq;
import X.AbstractC1816710xGc;
import X.C1814420xCv;
import X.C1816720xGd;
import X.C1817110xHG;
import X.C1817220xHR;
import X.C1817880xIV;
import X.C1820260xML;
import X.C1822560xQ3;
import X.C1824690xTU;
import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bd.im.model.xr.XrMobParams;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xferrari.network.ResultData;
import com.bytedance.android.xferrari.network.XQNameValuePair;
import com.bytedance.android.xferrari.network.XQNetworkUtils;
import com.bytedance.android.xr.business.ab.XrClearInnerPush;
import com.bytedance.android.xr.business.config.RtcConfig;
import com.bytedance.android.xr.business.event.XrRtcMonitorHelper;
import com.bytedance.android.xr.business.manager.xr.XRLiveCoreController;
import com.bytedance.android.xr.business.manager.xr.device.XrCollectDeviceManager;
import com.bytedance.android.xr.business.model.XrEvnModel;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.chatroom.data.server.ServerRoomParticipant;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.api.model.RoomType;
import com.bytedance.android.xr.group.room.VoipRoomCore;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.impl.env.XrAppEnvImpl;
import com.bytedance.android.xr.impl.preload.XrtcPreloadHelper;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.utils.XrHostUtils;
import com.bytedance.android.xr.xrsdk_api.base.env.IXrAppEnvApi;
import com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback;
import com.bytedance.android.xr.xrsdk_api.business.VoipType;
import com.bytedance.android.xr.xrsdk_api.business.livecore.IXRLiveCore;
import com.bytedance.android.xr.xrsdk_api.model.BizType;
import com.bytedance.android.xr.xrsdk_api.model.Call;
import com.bytedance.android.xr.xrsdk_api.model.CallType;
import com.bytedance.android.xr.xrsdk_api.model.MultiJoinRoomRequest;
import com.bytedance.android.xr.xrsdk_api.model.VoipInfoV2;
import com.bytedance.android.xr.xrsdk_api.model.VoipStatus;
import com.bytedance.android.xrsdk.api.host.monitor.IXrMonitorApi;
import com.bytedance.android.xrsdk.api.model.AwemeCallExtraParam;
import com.bytedance.android.xrtc.host.XrtcHostInquireServiceImpl;
import com.bytedance.android.xrtc.host.context.XQContextImpl;
import com.bytedance.android.xrtc.host.monitor.XrMonitorImpl;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xHu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1817510xHu {
    public static final C1817510xHu LIZ = new C1817510xHu();
    public static volatile Map<RoomType, XrRoomInfo> LIZIZ = Collections.synchronizedMap(new LinkedHashMap());
    public static final RoomType LIZJ = RoomType.ROOM_TYPE_CALL;
    public static final VoipRoomCore LIZLLL = new VoipRoomCore(new InterfaceC1818500xJV() { // from class: X.0xIP
        @Override // X.InterfaceC1818500xJV
        public final XrRoomInfo getRoomInfo() {
            return C1817510xHu.LIZIZ.get(C1817510xHu.LIZJ);
        }

        @Override // X.InterfaceC1818500xJV
        public final void LIZ(XrRoomInfo xrRoomInfo) {
            Map<RoomType, XrRoomInfo> map = C1817510xHu.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(map, "access$getRoomInfoMap$p(...)");
            map.put(C1817510xHu.LIZJ, xrRoomInfo);
        }
    });

    public static XrRoomInfo LIZJ() {
        return LIZIZ.get(LIZJ);
    }

    public static String LIZIZ() {
        ServerRoom serverRoom;
        XrRoomInfo xrRoomInfo = LIZIZ.get(LIZJ);
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            return serverRoom.getRoomId();
        }
        return null;
    }

    public static void LJI() {
        String str;
        VoipRoomCore voipRoomCore = LIZLLL;
        voipRoomCore.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" releaseCurrentRoomInfo. curRoomInfo = ");
        XrRoomInfo xrRoomInfoLJI = voipRoomCore.LJI();
        if (xrRoomInfoLJI != null) {
            str = xrRoomInfoLJI.LJIILLIIL;
        } else {
            str = null;
        }
        sb.append(str);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomCore", StringBuilderCache.release(sb), 1);
        voipRoomCore.LJFF = false;
        voipRoomCore.LJIIZILJ(null);
        C1814570xDA.LIZJ("XrCrashUploadHelper", "onAvCallEnd");
        IXrMonitorApi iXrMonitorApiLIZ = XrMonitorImpl.LIZ();
        if (iXrMonitorApiLIZ != null) {
            iXrMonitorApiLIZ.addNpthTags(MapsKt__MapsJVMKt.mapOf(new Pair("xrtc_type", "0")));
        }
        InterfaceC1819490xL6 interfaceC1819490xL6 = XrHostUtils.LIZ;
        InterfaceC1811220x7l interfaceC1811220x7l = (InterfaceC1811220x7l) XrHostUtils.LIZLLL.getValue();
        if (interfaceC1811220x7l != null) {
            interfaceC1811220x7l.onCallEnd();
        }
        XrHostUtils.LJII = true;
        XrHostUtils.LJII();
    }

    public static void LJII(XrRoomInfo xrRoomInfo) {
        String roomId;
        ServerRoom serverRoom;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRoomInfo = ");
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom.getRoomId();
        } else {
            roomId = null;
        }
        sb.append(roomId);
        xrRtcLogger.LJI("XrtcRoomCore", StringBuilderCache.release(sb));
        LIZLLL.LJIIZILJ(xrRoomInfo);
        XrFeedShareSceneManager.LJJIL(XrFeedShareSceneManager.a, xrRoomInfo);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ca A[PHI: r11
      0x00ca: PHI (r11v1 java.lang.String) = (r11v0 java.lang.String), (r11v3 java.lang.String), (r11v3 java.lang.String) binds: [B:31:0x00c7, B:16:0x0098, B:18:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dd A[Catch: JSONException -> 0x00ef, TryCatch #0 {JSONException -> 0x00ef, blocks: (B:35:0x00d6, B:37:0x00dd, B:38:0x00e2, B:40:0x00e9, B:34:0x00d1), top: B:55:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e9 A[Catch: JSONException -> 0x00ef, TRY_LEAVE, TryCatch #0 {JSONException -> 0x00ef, blocks: (B:35:0x00d6, B:37:0x00dd, B:38:0x00e2, B:40:0x00e9, B:34:0x00d1), top: B:55:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Intent r32, final kotlin.jvm.functions.Function1 r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1817510xHu.LIZ(android.content.Intent, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(android.content.Context r35, android.net.Uri r36, final boolean r37) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1817510xHu.LJ(android.content.Context, android.net.Uri, boolean):void");
    }

    public static void LJFF(boolean z, boolean z2, boolean z3, boolean z4) throws PendingIntent.CanceledException {
        boolean z5;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Integer callType;
        Long lValueOf;
        String onlineStatus;
        Integer onlineDot;
        String str;
        boolean z6;
        boolean z7;
        boolean z8;
        XrEvnModel xrEvnModel;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2;
        C1817880xIV c1817880xIV;
        XrEvnModel xrEvnModel2;
        XrEvnModel xrEvnModel3;
        ServerRoom serverRoom;
        String callId;
        ServerRoom serverRoom2;
        Integer callType2;
        ServerRoom serverRoom3;
        boolean z9;
        Boolean bool;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ3;
        VoipRoomCore voipRoomCore = LIZLLL;
        voipRoomCore.getClass();
        XrtcPreloadHelper.LIZIZ();
        XrRoomInfo xrRoomInfoLJI = voipRoomCore.LJI();
        if (xrRoomInfoLJI != null && (xrCollectDeviceManagerLJIIIZ3 = xrRoomInfoLJI.LJIIIZ()) != null && xrCollectDeviceManagerLJIIIZ3.LJFF) {
            z5 = true;
        } else {
            z5 = false;
        }
        boolean z10 = XrClearInnerPush.LIZJ;
        if (z10) {
            if (xrRoomInfoLJI != null) {
                XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ4 = xrRoomInfoLJI.LJIIIZ();
                if (xrCollectDeviceManagerLJIIIZ4 != null && (bool = xrCollectDeviceManagerLJIIIZ4.LJ) != null && !z5) {
                    xrCollectDeviceManagerLJIIIZ4.LJIIIZ(3, "", bool.booleanValue());
                }
                XrEvnModel xrEvnModel4 = xrRoomInfoLJI.LJI;
                if (xrEvnModel4 != null) {
                    if (xrRoomInfoLJI.LJJIJIIJI()) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    xrEvnModel4.setForbidAutoAccept(z9);
                }
            }
        } else if (xrRoomInfoLJI != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfoLJI.LJIIIZ()) != null) {
            xrCollectDeviceManagerLJIIIZ.LJIIIZ(3, "", Intrinsics.areEqual(xrCollectDeviceManagerLJIIIZ.LJ, Boolean.TRUE));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startAvCallActivity, ");
        Boolean boolValueOf = null;
        if (xrRoomInfoLJI != null && (serverRoom3 = xrRoomInfoLJI.LIZJ) != null) {
            callType = serverRoom3.getCallType();
        } else {
            callType = null;
        }
        sb.append(callType);
        StringBuilderCache.release(sb);
        IXrAppEnvApi iXrAppEnvApiLIZLLL = voipRoomCore.LIZLLL();
        if (xrRoomInfoLJI != null && (serverRoom2 = xrRoomInfoLJI.LIZJ) != null && (callType2 = serverRoom2.getCallType()) != null) {
            callType2.intValue();
        } else {
            CallType.Call_TYPE_NOT_USED.getValue();
        }
        Class clsLJIIL = iXrAppEnvApiLIZLLL.LJIIL();
        if (clsLJIIL != null) {
            XQContext xQContext = XQContext.INSTANCE;
            Intent intent = new Intent(xQContext.getContextSecurity(), (Class<?>) clsLJIIL);
            if (xrRoomInfoLJI != null && (serverRoom = xrRoomInfoLJI.LIZJ) != null && (callId = serverRoom.getCallId()) != null) {
                lValueOf = Long.valueOf(Long.parseLong(callId));
            } else {
                lValueOf = null;
            }
            intent.putExtra("call_id", lValueOf);
            if (xrRoomInfoLJI != null && (xrEvnModel3 = xrRoomInfoLJI.LJI) != null) {
                onlineStatus = xrEvnModel3.getOnlineStatus();
            } else {
                onlineStatus = null;
            }
            intent.putExtra("online_status", onlineStatus);
            if (xrRoomInfoLJI != null && (xrEvnModel2 = xrRoomInfoLJI.LJI) != null) {
                onlineDot = xrEvnModel2.getOnlineDot();
            } else {
                onlineDot = null;
            }
            intent.putExtra("online_dot", onlineDot);
            if (xrRoomInfoLJI != null && (c1817880xIV = xrRoomInfoLJI.LJIIJ) != null) {
                str = c1817880xIV.a;
            } else {
                str = null;
            }
            intent.putExtra("kefu_call_uuid_v2", str);
            intent.putExtra("kefu_call_reload_v2", true);
            intent.putExtra("av_enter_from", "chat");
            intent.putExtra("av_call_from_window", z);
            intent.putExtra("av_call_from_feed_share_window", z2);
            intent.putExtra("need_back_to_float_window", z3);
            intent.putExtra("is_auto_show_feed_share", z4);
            intent.putExtra("push", false);
            intent.addFlags(268435456);
            if (XrtcHostInquireServiceImpl.LIZ().LJFF()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(xQContext.getContextSecurity(), intent);
            } else {
                int i = Build.VERSION.SDK_INT;
                PendingIntent pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(xQContext.getContextSecurity(), 0, intent, 201326592);
                if (i >= 34) {
                    Bundle bundle = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
                    if (pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity != null) {
                        pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity.send(bundle);
                    }
                } else if (pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity != null) {
                    pendingIntentCom_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity.send();
                }
            }
            if (z2 && !z4) {
                XRLiveCoreController.a.getClass();
                IXRLiveCore iXRLiveCore = XRLiveCoreController.d;
                if (iXRLiveCore != null) {
                    iXRLiveCore.switchFeedShare(false, null);
                }
            }
            boolean z11 = !C1814390xCs.LJ(xrRoomInfoLJI);
            StringBuilder sb2 = new StringBuilder("xr/innerpush/recoveryAvCall, enable = ");
            sb2.append(z10);
            sb2.append(", isRinging = ");
            if (xrRoomInfoLJI != null && xrRoomInfoLJI.LJJIJIIJI()) {
                z6 = true;
            } else {
                z6 = false;
            }
            sb2.append(z6);
            sb2.append(", localCameraOn = ");
            if (xrRoomInfoLJI != null && (xrCollectDeviceManagerLJIIIZ2 = xrRoomInfoLJI.LJIIIZ()) != null) {
                boolValueOf = Boolean.valueOf(xrCollectDeviceManagerLJIIIZ2.LIZLLL());
            }
            sb2.append(boolValueOf);
            sb2.append(" isPlay = ");
            if (xrRoomInfoLJI != null && xrRoomInfoLJI.LJJIII()) {
                z7 = true;
            } else {
                z7 = false;
            }
            sb2.append(z7);
            sb2.append(",  isWatch = ");
            if (xrRoomInfoLJI != null && xrRoomInfoLJI.LJJIIJ()) {
                z8 = true;
            } else {
                z8 = false;
            }
            sb2.append(z8);
            sb2.append(",  disableCameraByServer = ");
            sb2.append(z5);
            sb2.append(",  initCameraOn = ");
            sb2.append(z11);
            IMLog.i(sb2.toString());
            if (z10 && !z5 && xrRoomInfoLJI != null && (xrEvnModel = xrRoomInfoLJI.LJI) != null && !xrEvnModel.getHasEnterFullScreen() && xrRoomInfoLJI.LJJIJIIJI() && !xrRoomInfoLJI.LJIIIZ().LIZLLL() && z11) {
                xrRoomInfoLJI.LJIIIZ().LJIIIZ(1, "recoveryAvCall", true);
            }
        }
    }

    public static void LJIIIIZZ(int i, VoipType type, Long l, Object obj, String str, Function0 function0) throws Resources.NotFoundException {
        String toSecUid;
        String[] strArr;
        int i2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (obj instanceof AwemeCallExtraParam) {
            final AwemeCallExtraParam awemeCallExtraParam = (AwemeCallExtraParam) obj;
            if (awemeCallExtraParam.getCustomerCallParams() != null) {
                AwemeCallExtraParam.CustomerCallParams customerCallParams = awemeCallExtraParam.getCustomerCallParams();
                if (customerCallParams != null && customerCallParams.isKefuCallV2Entrance()) {
                    final VoipRoomCore voipRoomCore = LIZLLL;
                    voipRoomCore.getClass();
                    Task.callInBackground(new Callable() { // from class: X.0i7s
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            XrtcProxyServiceImpl.LJJIJ().LJIL();
                            return Unit.INSTANCE;
                        }
                    });
                    Activity activityLJ = XQContextImpl.LJIIIIZZ().LJ();
                    if (activityLJ != null) {
                        VoipType voipType = VoipType.VOIP_TYPE_VIDEO;
                        if (type == voipType && i != 1) {
                            strArr = RtcConfig.LJFF;
                        } else {
                            strArr = RtcConfig.LJI;
                        }
                        IXrAppEnvApi iXrAppEnvApiLIZLLL = voipRoomCore.LIZLLL();
                        PermissionRequestCallback permissionRequestCallback = new PermissionRequestCallback() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$openKefuCallV2Page$2$1
                            @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                            public void onDenied() {
                            }

                            @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                            public void onGranted() {
                                String uuid;
                                String uuid2;
                                AwemeCallExtraParam.CustomerCallParams customerCallParams2 = awemeCallExtraParam.getCustomerCallParams();
                                if (customerCallParams2 != null && (uuid = customerCallParams2.getUuid()) != null) {
                                    C1817880xIV.d.put(uuid, customerCallParams2);
                                    VoipRoomCore voipRoomCore2 = voipRoomCore;
                                    AwemeCallExtraParam.CustomerCallParams customerCallParams3 = awemeCallExtraParam.getCustomerCallParams();
                                    if (customerCallParams3 != null) {
                                        uuid2 = customerCallParams3.getUuid();
                                    } else {
                                        uuid2 = null;
                                    }
                                    VoipRoomCore.LJIJJLI(voipRoomCore2, "kefuCall", false, false, false, null, false, false, uuid2, 0, 6078);
                                }
                            }
                        };
                        Resources resources = XQContext.INSTANCE.getContextSecurity().getResources();
                        if (type == voipType && i != 1) {
                            i2 = R.string.__res_0x7f11bb51;
                        } else {
                            i2 = R.string.__res_0x7f11bb42;
                        }
                        String string = resources.getString(i2);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        iXrAppEnvApiLIZLLL.LJIIJJI(activityLJ, strArr, permissionRequestCallback, string);
                        return;
                    }
                    return;
                }
                LIZLLL.LJIJI(str, l, i, type, obj, function0, new Integer[0]);
                return;
            }
            toSecUid = ((AwemeCallExtraParam) obj).getToSecUid();
        } else {
            toSecUid = null;
        }
        if (i == 0 && toSecUid != null && toSecUid.length() != 0) {
            LIZLLL.LJIJI(str, l, i, type, obj, function0, new Integer[0]);
        } else {
            LIZLLL.LJIJI(str, l, i, type, obj, function0, new Integer[0]);
        }
    }

    public static void LIZLLL(final long j, final String enterFrom, final String clickFrom, boolean z, final boolean z2, final String str, final Function2 function2, final XrMobParams xrMobParams) throws Resources.NotFoundException {
        boolean z3;
        final String str2;
        String[] strArr;
        int i;
        XrRoomInfo xrRoomInfoLJI;
        XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        Intrinsics.checkNotNullParameter(xrMobParams, "xrMobParams");
        final VoipRoomCore voipRoomCore = LIZLLL;
        voipRoomCore.getClass();
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinCall, enterFrom=");
        sb.append(enterFrom);
        sb.append(", clickFrom=");
        sb.append(clickFrom);
        sb.append(", has activity = ");
        if (XQContextImpl.LJIIIIZZ().getCurrentActivity() != null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "VoipRoomCore", StringBuilderCache.release(sb), 1);
        if (Intrinsics.areEqual(enterFrom, "chat") && Intrinsics.areEqual(clickFrom, "chat_card")) {
            str2 = "rtv_feed_invite_message_card";
        } else if (Intrinsics.areEqual(enterFrom, "chat") && Intrinsics.areEqual(clickFrom, "join_banner")) {
            str2 = "im_conversation_page_top_hint";
        } else if (Intrinsics.areEqual(enterFrom, "chat") && Intrinsics.areEqual(clickFrom, "top")) {
            str2 = "im_conversation_page_top_entrance";
        } else {
            str2 = "unknown";
        }
        voipRoomCore.LJIILLIIL();
        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$joinCall$invokeCallback$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                BizType bizType;
                final String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (AvCallFrequencyChecker.LIZ(string, true)) {
                    Long lValueOf = Long.valueOf(j);
                    if (z2) {
                        bizType = BizType.ITEM_SHARING;
                    } else {
                        bizType = BizType.NOT_USED;
                    }
                    MultiJoinRoomRequest multiJoinRoomRequest = new MultiJoinRoomRequest(lValueOf, Integer.valueOf(bizType.getType()));
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    final boolean zAreEqual = Intrinsics.areEqual(clickFrom, "chat_card");
                    final boolean z4 = !zAreEqual;
                    final XrMobParams xrMobParams2 = xrMobParams;
                    final String str3 = enterFrom;
                    final String str4 = clickFrom;
                    final boolean z5 = z2;
                    final String str5 = str;
                    final VoipRoomCore voipRoomCore2 = voipRoomCore;
                    final Function2<Boolean, String, Unit> function22 = function2;
                    final long j2 = j;
                    final String str6 = str2;
                    AbstractC1816710xGc<ResultData<VoipInfoV2>> abstractC1816710xGc = new AbstractC1816710xGc<ResultData<VoipInfoV2>>(z4) { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$joinCall$invokeCallback$1$callback$1
                        @Override // X.AbstractC1816710xGc
                        public final C1816720xGd LIZ() {
                            XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                            return new C1816720xGd("join", Long.valueOf(j2), jCurrentTimeMillis, "callee", UGCMonitor.TYPE_VIDEO, "group", "join", str6);
                        }

                        @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
                        public final void onError(C1824690xTU errorData, List<? extends XQNameValuePair> list) throws JSONException {
                            Intrinsics.checkNotNullParameter(errorData, "errorData");
                            ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
                            AvCallFrequencyChecker.LIZIZ(string, AFLambdaS394S0000000_36.get$arr$(27), false);
                            voipRoomCore2.LIZJ(true);
                            super.onError(errorData, list);
                            Function2<Boolean, String, Unit> function23 = function22;
                            if (function23 != null) {
                                function23.invoke(Boolean.FALSE, errorData.LIZJ);
                            }
                        }

                        @Override // X.AbstractC1816710xGc, com.bytedance.android.xferrari.network.INetworkCallBack
                        public final void onSuccess(Object obj, List list) throws JSONException {
                            final ResultData resultData = (ResultData) obj;
                            super.onSuccess(resultData, list);
                            ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
                            String str7 = string;
                            final XrMobParams xrMobParams3 = xrMobParams2;
                            final String str8 = str3;
                            final String str9 = str4;
                            final boolean z6 = zAreEqual;
                            final boolean z7 = z5;
                            final String str10 = str5;
                            final VoipRoomCore voipRoomCore3 = voipRoomCore2;
                            final Function2<Boolean, String, Unit> function23 = function22;
                            AvCallFrequencyChecker.LIZIZ(str7, new Function1<Boolean, Unit>() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$joinCall$invokeCallback$1$callback$1$onSuccess$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                /* JADX WARN: Multi-variable type inference failed */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) throws JSONException {
                                    VoipInfoV2 data;
                                    String room_id;
                                    String callId;
                                    ServerRoom serverRoom;
                                    AbstractC1814990xDq abstractC1814990xDq;
                                    ServerRoom serverRoom2;
                                    ServerRoomParticipant serverRoomParticipantLJIIJ;
                                    Map<String, String> extras;
                                    XrEvnModel xrEvnModel;
                                    IXrAppEnvApi iXrAppEnvApiLIZ;
                                    XrEvnModel xrEvnModel2;
                                    String str11;
                                    boolean zBooleanValue = bool.booleanValue();
                                    ResultData<VoipInfoV2> resultData2 = resultData;
                                    if (resultData2 != null && (data = resultData2.getData()) != null) {
                                        XrMobParams xrMobParams4 = xrMobParams3;
                                        String str12 = str8;
                                        String str13 = str9;
                                        boolean z8 = z6;
                                        boolean z9 = z7;
                                        String str14 = str10;
                                        VoipRoomCore voipRoomCore4 = voipRoomCore3;
                                        Function2<Boolean, String, Unit> function24 = function23;
                                        XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("joinCall onSuccess,  roomId = ");
                                        Call call_info = data.getCall_info();
                                        if (call_info != null) {
                                            room_id = call_info.getRoom_id();
                                        } else {
                                            room_id = null;
                                        }
                                        sb2.append(room_id);
                                        xrRtcLogger2.LIZJ("xr_debug", StringBuilderCache.release(sb2));
                                        ConcurrentHashMap<String, XrRoomInfo> concurrentHashMap2 = C1817110xHG.LIZ;
                                        boolean z10 = false;
                                        XrRoomInfo xrRoomInfoLIZ = C1817110xHG.LIZ(data, RoomUpdateReason.HTTP, RoomRole.JOINER, false, 24);
                                        if (xrRoomInfoLIZ != null) {
                                            C1817220xHR c1817220xHR = xrRoomInfoLIZ.LJJIIZI;
                                            if (c1817220xHR != null) {
                                                C1817220xHR.LJ(c1817220xHR, "join_result", 0);
                                            }
                                            XrEvnModel xrEvnModel3 = xrRoomInfoLIZ.LJI;
                                            if (xrEvnModel3 != null) {
                                                xrEvnModel3.setMobParams(xrMobParams4);
                                            }
                                            XrEvnModel xrEvnModel4 = xrRoomInfoLIZ.LJI;
                                            if (xrEvnModel4 != null) {
                                                xrEvnModel4.setEnterFrom(str12);
                                            }
                                            XrEvnModel xrEvnModel5 = xrRoomInfoLIZ.LJI;
                                            if (xrEvnModel5 != null) {
                                                xrEvnModel5.setClickFrom(str13);
                                            }
                                        }
                                        String str15 = "join_feed";
                                        if (xrRoomInfoLIZ != null) {
                                            XrEvnModel xrEvnModel6 = xrRoomInfoLIZ.LJI;
                                            if (xrEvnModel6 != null) {
                                                if (z8) {
                                                    str11 = "join_feed";
                                                } else {
                                                    str11 = "join";
                                                }
                                                xrEvnModel6.setSource(str11);
                                            }
                                            XrEvnModel xrEvnModel7 = xrRoomInfoLIZ.LJI;
                                            if (xrEvnModel7 != null) {
                                                xrEvnModel7.setClickAcceptTime(SystemClock.elapsedRealtime());
                                            }
                                        }
                                        if (xrRoomInfoLIZ != null && (xrEvnModel2 = xrRoomInfoLIZ.LJI) != null) {
                                            xrEvnModel2.setSelfEnter(true);
                                        }
                                        if (z9 && (((iXrAppEnvApiLIZ = XrAppEnvImpl.LIZ()) == null || !iXrAppEnvApiLIZ.LJIILIIL(XQContextImpl.LJIIIIZZ().getCurrentActivity(), RtcConfig.LJI)) && xrRoomInfoLIZ != null)) {
                                            xrRoomInfoLIZ.LJJJJL(false);
                                            XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ2 = xrRoomInfoLIZ.LJIIIZ();
                                            if (xrCollectDeviceManagerLJIIIZ2 != null) {
                                                xrCollectDeviceManagerLJIIIZ2.LJIIJ(0, "VoipRoomCore joinCall 一起看 无权限", false);
                                            }
                                        }
                                        if (!TextUtils.isEmpty(str14) && xrRoomInfoLIZ != null && (xrEvnModel = xrRoomInfoLIZ.LJI) != null) {
                                            xrEvnModel.setFollowUid(str14);
                                        }
                                        if (z8) {
                                            if (xrRoomInfoLIZ != null) {
                                                serverRoomParticipantLJIIJ = xrRoomInfoLIZ.LJIIJ();
                                            } else {
                                                serverRoomParticipantLJIIJ = null;
                                            }
                                            if ((serverRoomParticipantLJIIJ instanceof ServerRoomParticipant) && serverRoomParticipantLJIIJ != null && (extras = serverRoomParticipantLJIIJ.getExtras()) != null) {
                                                extras.put("camera_off", ProfileManager.VERSION);
                                            }
                                            if (xrRoomInfoLIZ != null) {
                                                xrRoomInfoLIZ.LJJJJJL(false);
                                                XrCollectDeviceManager xrCollectDeviceManagerLJIIIZ3 = xrRoomInfoLIZ.LJIIIZ();
                                                if (xrCollectDeviceManagerLJIIIZ3 != null) {
                                                    xrCollectDeviceManagerLJIIIZ3.LJIIIZ(0, "joinCall isImCardJoin", false);
                                                }
                                                XrEvnModel xrEvnModel8 = xrRoomInfoLIZ.LJI;
                                                if (xrEvnModel8 != null) {
                                                    xrEvnModel8.setEnterFromForFeed(str12);
                                                }
                                                XrEvnModel xrEvnModel9 = xrRoomInfoLIZ.LJI;
                                                if (xrEvnModel9 != null) {
                                                    xrEvnModel9.setEnterMethodForFeed(str13);
                                                }
                                            }
                                        }
                                        Long fromImUid = data.getFromImUid();
                                        long jLIZJ = XrUserManager.LIZJ();
                                        if (fromImUid != null && fromImUid.longValue() == jLIZJ) {
                                            z10 = true;
                                        }
                                        XrRtcMonitorHelper xrRtcMonitorHelper = XrRtcMonitorHelper.LIZ;
                                        if (xrRoomInfoLIZ != null && (serverRoom2 = xrRoomInfoLIZ.LIZJ) != null) {
                                            callId = serverRoom2.getCallId();
                                        } else {
                                            callId = null;
                                        }
                                        String strLJIIIIZZ = XrRtcMonitorHelper.LJIIIIZZ(z10);
                                        if (xrRoomInfoLIZ != null) {
                                            serverRoom = xrRoomInfoLIZ.LIZJ;
                                        } else {
                                            serverRoom = null;
                                        }
                                        String strLJII = XrRtcMonitorHelper.LJII(serverRoom);
                                        if (!z8) {
                                            str15 = "join";
                                        }
                                        JSONObject jSONObject = new JSONObject();
                                        JSONObject jSONObject2 = new JSONObject();
                                        JSONObject jSONObject3 = new JSONObject();
                                        if (callId != null) {
                                            try {
                                                jSONObject.put("room_id", callId);
                                            } catch (JSONException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.x.bu.ev.xrr", "lvicaldev1jocal", "org/json/JSONException", ProfileManager.VERSION);
                                            }
                                        }
                                        jSONObject.put("rtc_user_role", strLJIIIIZZ);
                                        jSONObject2.put("rtc_user_role", strLJIIIIZZ);
                                        if (strLJII != null) {
                                            jSONObject.put("rtc_media_type", strLJII);
                                            jSONObject2.put("rtc_media_type", strLJII);
                                        }
                                        jSONObject.put("chat_type", "group");
                                        jSONObject.put("source", str15);
                                        XrRtcMonitorHelper.LJJJI("video_call_dev_join_call", jSONObject, jSONObject2, jSONObject3);
                                        XrFeedShareSceneManager.LJJIL(XrFeedShareSceneManager.a, xrRoomInfoLIZ);
                                        if (!zBooleanValue) {
                                            voipRoomCore4.LJFF = true;
                                            VoipRoomCore.LJIJJLI(voipRoomCore4, "joinCall", false, z8, false, null, false, false, null, 0, 8182);
                                            if (function24 != null) {
                                                function24.invoke(Boolean.TRUE, null);
                                            }
                                        } else {
                                            Bundle bundle = new Bundle();
                                            bundle.putInt("key_voip_entrance_type", 2);
                                            if (function24 != null) {
                                                function24.invoke(Boolean.FALSE, null);
                                            }
                                            C1814420xCv c1814420xCv = new C1814420xCv(false, bundle, Integer.valueOf(VoipStatus.CANCELLED.getValue()), "210", "join_call", 1);
                                            if (xrRoomInfoLIZ != null && (abstractC1814990xDq = xrRoomInfoLIZ.LJJIIZ) != null) {
                                                abstractC1814990xDq.LIZIZ(c1814420xCv);
                                            }
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, true);
                        }
                    };
                    XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("joinRoomXrApi ");
                    sb2.append(multiJoinRoomRequest);
                    C1822560xQ3.LIZLLL(xrRtcLogger2, "XrApiManager", StringBuilderCache.release(sb2), null, 4);
                    Lazy lazy = XQNetworkUtils.LIZ;
                    XQNetworkUtils.LJFF(RtcConfig.LJIIJJI, "/im/voip/call/join/", new ArrayList(), multiJoinRoomRequest, abstractC1816710xGc, new TypeToken<ResultData<VoipInfoV2>>() { // from class: X.0xJP
                    }.getType(), false, 192);
                    VoipRoomCore.LJIILL(voipRoomCore);
                    XrtcPreloadHelper.LIZIZ();
                }
                return Unit.INSTANCE;
            }
        };
        Activity currentActivity = XQContextImpl.LJIIIIZZ().getCurrentActivity();
        if (currentActivity != null) {
            Lazy lazy = RtcConfig.LIZ;
            if (z) {
                strArr = RtcConfig.LJFF;
            } else {
                strArr = RtcConfig.LJI;
            }
            PermissionRequestCallback permissionRequestCallback = new PermissionRequestCallback() { // from class: com.bytedance.android.xr.group.room.VoipRoomCore$joinCall$1$permissionRequestCallback$1
                @Override // com.bytedance.android.xr.xrsdk_api.base.permission.PermissionRequestCallback
                public void onGranted() {
                    super.onGranted();
                    function0.invoke();
                }
            };
            if (z2) {
                if (!XrAppEnvImpl.LIZ().LJIILIIL(XQContextImpl.LJIIIIZZ().getCurrentActivity(), strArr) && (xrRoomInfoLJI = voipRoomCore.LJI()) != null && (xrCollectDeviceManagerLJIIIZ = xrRoomInfoLJI.LJIIIZ()) != null) {
                    xrCollectDeviceManagerLJIIIZ.LJIIJ(1, "VoipRoomCore joinCall 一起看 无麦克风权限", false);
                }
                permissionRequestCallback.onGranted();
                return;
            }
            IXrAppEnvApi iXrAppEnvApiLIZLLL = voipRoomCore.LIZLLL();
            Resources resources = XQContext.INSTANCE.getContextSecurity().getResources();
            if (z) {
                i = R.string.__res_0x7f11bb51;
            } else {
                i = R.string.__res_0x7f11bb42;
            }
            String string = resources.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            iXrAppEnvApiLIZLLL.LJIIJJI(currentActivity, strArr, permissionRequestCallback, string);
        }
    }
}
