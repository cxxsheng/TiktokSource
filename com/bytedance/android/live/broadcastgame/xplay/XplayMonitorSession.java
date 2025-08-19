package com.bytedance.android.live.broadcastgame.xplay;

import X.C07VH;
import X.C0PBD;
import X.C1428350nAE;
import X.C1464610o6i;
import X.C1465740o8X;
import X.C1466870oAM;
import X.C1467230oAw;
import X.C1467260oAz;
import X.C1484290ocS;
import X.InterfaceC1462520o3L;
import X.InterfaceC1467590oBW;
import X.InterfaceC1468260oCb;
import X.InterfaceC644650PAe;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.xplay.XplayMessage;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS967S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class XplayMonitorSession implements C07VH {
    public static final Regex f;
    public final C1464610o6i a;
    public long b;
    public Boolean c;
    public int d;
    public final Map<String, Long> e;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        this.b = System.currentTimeMillis();
    }

    static {
        new Companion();
        f = new Regex("[^_0-9a-zA-Z]");
    }

    public XplayMonitorSession(C1464610o6i newEnv) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        this.a = newEnv;
        this.e = new LinkedHashMap();
    }

    public final void LJIIIIZZ(int i) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        LIZ(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        LIZ(jSONObject2);
        Companion.LIZ("ttlive_xplay_continue_play", jSONObject, jSONObject2);
    }

    public final void LIZJ(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (this.c != null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.b;
        if (throwable instanceof XplayException) {
            XplayException xplayException = (XplayException) throwable;
            LJIIJJI(jCurrentTimeMillis, 0, xplayException.getErrorInfo());
            LIZIZ(xplayException.getErrorInfo().LIZ(), "xplay_exception", xplayException.getErrorInfo().LIZIZ());
        } else {
            LJIIJJI(jCurrentTimeMillis, 0, C1467260oAz.LIZJ(null, throwable, 3));
            int iLIZ = C1428350nAE.LIZ(throwable);
            String strErrorMsg = ErrorUtilsKt.errorMsg(throwable);
            if (strErrorMsg == null) {
                strErrorMsg = "";
            }
            LIZIZ(iLIZ, "launch_throwable", strErrorMsg);
        }
    }

    public final void LIZ(JSONObject jSONObject) {
        String strLIZIZ;
        String strLIZ;
        String str;
        jSONObject.put(Constants.APP_ID, this.a.LJII.LIZIZ);
        C1466870oAM c1466870oAM = this.a.LJII.LJIIJJI;
        String str2 = "";
        if (c1466870oAM == null || (strLIZIZ = c1466870oAM.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        jSONObject.put("game_id", strLIZIZ);
        C1466870oAM c1466870oAM2 = this.a.LJII.LJIIJJI;
        if (c1466870oAM2 == null || (strLIZ = c1466870oAM2.LIZ()) == null) {
            strLIZ = "";
        }
        jSONObject.put("channel", strLIZ);
        String str3 = this.a.LIZJ;
        if (str3 != null) {
            str2 = str3;
        }
        jSONObject.put("anchor_id", str2);
        jSONObject.put("game_name", this.a.LJII.LIZJ);
        jSONObject.put("scene_type", String.valueOf(this.a.LJFF.getSceneId()));
        if (this.a.LIZLLL) {
            str = "anchor";
        } else {
            str = "audience";
        }
        jSONObject.put("launch_from", str);
        jSONObject.put("is_xplay", 1);
        jSONObject.put("game_category", "barrage");
        jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, this.a.LJII.LJIIIIZZ);
    }

    public static final class Companion {
        public static void LIZIZ(InterfaceC1468260oCb interfaceC1468260oCb, XplayMonitorSession session) {
            Intrinsics.checkNotNullParameter(interfaceC1468260oCb, "<this>");
            Intrinsics.checkNotNullParameter(session, "session");
            interfaceC1468260oCb.LIZIZ(new ALambdaS967S0100000_30(new ALambdaS967S0100000_30(session, 70), (Function2<? super InterfaceC1467590oBW, ? super C1484290ocS, Unit>) 74));
        }

        public static void LIZ(String str, JSONObject jSONObject, JSONObject jSONObject2) {
            LiveTracingMonitor.LJ(str, LiveTracingMonitor.EventModule.XPLAY, jSONObject, new JSONObject(), jSONObject2);
        }
    }

    public final void LJFF(long j, String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        String lowerCase = taskName.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.e.put(f.replace(lowerCase, "_"), Long.valueOf(j));
    }

    public final void LJIIIZ(int i, int i2) {
        IInteractService iInteractService;
        C0PBD linkMicGameFullLinkMonitor;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", 0);
        jSONObject.put("code", i);
        jSONObject.put(MiPushCommandMessage.KEY_REASON, i2);
        LIZ(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        LIZ(jSONObject2);
        Companion.LIZ("ttlive_xplay_force_stop", jSONObject, jSONObject2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code: ");
        sb.append(i);
        sb.append(", reason: ");
        sb.append(i2);
        LJIILIIL(i, "xplayForceStop", StringBuilderCache.release(sb));
        if (this.a.LJFF == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
            linkMicGameFullLinkMonitor.LIZ(LinkMonitorData.XplayForceStop, null, null, i, Integer.valueOf(i2), null, null, null, null);
        }
    }

    public final void LJIIJ(int i, C1467230oAw c1467230oAw) {
        String str;
        Integer numValueOf;
        Integer numValueOf2;
        String strLIZIZ;
        Object key;
        ErrorCodeException errorCodeException;
        ErrorCodeException errorCodeException2;
        C1465740o8X c1465740o8X;
        C1464610o6i c1464610o6i = this.a;
        if (c1464610o6i != null && (c1465740o8X = c1464610o6i.LJIIIZ) != null && c1465740o8X.LJI) {
            str = "pod_merge";
        } else {
            str = "rtc_merge";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        jSONObject.put("merge_type", str);
        String msg = null;
        if (c1467230oAw != null) {
            numValueOf = Integer.valueOf(c1467230oAw.LIZ());
        } else {
            numValueOf = null;
        }
        jSONObject.put("error_code", numValueOf);
        if (c1467230oAw != null && (errorCodeException2 = c1467230oAw.LIZIZ) != null) {
            numValueOf2 = Integer.valueOf(errorCodeException2.getCode());
        } else {
            numValueOf2 = null;
        }
        jSONObject.put("cause_error_code", numValueOf2);
        LIZ(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        LIZ(jSONObject2);
        if (c1467230oAw != null) {
            strLIZIZ = c1467230oAw.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        jSONObject2.put("error_msg", strLIZIZ);
        if (c1467230oAw != null && (errorCodeException = c1467230oAw.LIZIZ) != null) {
            msg = errorCodeException.getMsg();
        }
        jSONObject2.put("cause_error_msg", msg);
        Map.Entry entry = (Map.Entry) CollectionsKt___CollectionsKt.lastOrNull(((LinkedHashMap) this.e).entrySet());
        if (entry == null || (key = entry.getKey()) == null) {
            key = "";
        }
        jSONObject2.put("last_completed_task", key);
        Companion.LIZ("ttlive_xplay_server_merge_start", jSONObject, jSONObject2);
    }

    public final void LJIILIIL(int i, String event, String statusMsg) {
        IInteractService iInteractService;
        InterfaceC644650PAe linkMicGameTraceUtils;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        if (this.a.LJFF == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameTraceUtils = iInteractService.getLinkMicGameTraceUtils()) != null) {
            linkMicGameTraceUtils.LIZ(i, event, statusMsg, this.a.LIZLLL);
        }
    }

    public final void LIZIZ(int i, String failReason, String errorMsg) {
        InterfaceC644650PAe linkMicGameTraceUtils;
        InterfaceC1462520o3L linkMicGameLogUtils;
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C1464610o6i c1464610o6i = this.a;
        if (c1464610o6i.LJFF == XplayScene.TalkRoom && c1464610o6i.LIZLLL) {
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkMicGameLogUtils = iInteractService.getLinkMicGameLogUtils()) != null) {
                linkMicGameLogUtils.LIZLLL(failReason, String.valueOf(i), errorMsg, false);
            }
            IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService2 != null && (linkMicGameTraceUtils = iInteractService2.getLinkMicGameTraceUtils()) != null) {
                linkMicGameTraceUtils.LIZ(i, failReason, errorMsg, this.a.LIZLLL);
            }
        }
    }

    public final void LJII(int i, int i2, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("status", i);
        jSONObject.put("error_code", i2);
        LIZ(jSONObject);
        JSONObject jSONObject2 = new JSONObject();
        LIZ(jSONObject2);
        jSONObject2.put("error_msg", str);
        Companion.LIZ("ttlive_open_platform_app_start", jSONObject, jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("status", i);
        jSONObject3.put("error_code", i2);
        jSONObject3.put("error_msg", str);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        LJIILIIL(i2, "appStartApi", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x01ec A[PHI: r15
      0x01ec: PHI (r15v3 java.lang.Integer) = (r15v2 java.lang.Integer), (r15v5 java.lang.Integer), (r15v5 java.lang.Integer) binds: [B:97:0x01fa, B:90:0x01e4, B:92:0x01ea] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(long r22, int r24, X.C1467230oAw r25) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.xplay.XplayMonitorSession.LJIIJJI(long, int, X.0oAw):void");
    }

    public static void LIZLLL(XplayMonitorSession xplayMonitorSession, String type, Integer num, String str, XplayMessage xplayMessage, String str2, int i) {
        Object obj;
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        if ((i & 8) != 0) {
            xplayMessage = null;
        }
        if ((i & 16) != 0) {
            str2 = null;
        }
        xplayMonitorSession.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("code", num);
            jSONObject.put("type", type);
            if (str == null) {
                str = GsonHelper.get().toJson(xplayMessage);
            }
            jSONObject.put("message", str);
            jSONObject.put("seq", str2);
            xplayMonitorSession.LIZ(jSONObject);
            Result.m1866constructorimpl(jSONObject);
            obj = jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.XplayMonitorSession", "monitorMessageSend", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        Object jSONObject2 = new JSONObject();
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj2 = obj;
        if (zM1872isFailureimpl) {
            obj2 = jSONObject2;
        }
        JSONObject jSONObject3 = new JSONObject();
        xplayMonitorSession.LIZ(jSONObject3);
        Companion.LIZ("ttlive_xplay_custom_message", (JSONObject) obj2, jSONObject3);
    }
}
