package X;

import Y.AObjectS77S0400000_30;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor;
import com.bytedance.android.livesdkapi.livetrace.TraceMetaWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.1Cb6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237531Cb6 implements ILiveCloudGameTraceMonitor {
    public static final C2237531Cb6 LIZ = new C2237531Cb6();
    public static final boolean LIZIZ = new SSettingKey<C959720ayN>() { // from class: X.12Me
        {
            new C959720ayN(true, true);
            new C959720ayN(true, true);
        }
    }.getValue().LIZ();
    public static PthreadHandlerThreadV2 LIZJ;
    public static C0HUF LIZLLL;

    public static C2237351Cao LIZ(TraceMetaWrapper traceMetaWrapper) {
        C929660aBt c929660aBtLIZ = C929670aBu.LIZ(traceMetaWrapper.LIZ, traceMetaWrapper.LIZIZ);
        c929660aBtLIZ.LJIIIIZZ = traceMetaWrapper.LJIIIIZZ;
        c929660aBtLIZ.LJII = traceMetaWrapper.LJII;
        c929660aBtLIZ.LIZJ = traceMetaWrapper.LIZJ;
        c929660aBtLIZ.LJI = traceMetaWrapper.LJI;
        Map<String, Object> linkedHashMap = traceMetaWrapper.LJIIJJI;
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        c929660aBtLIZ.LJIIJJI = linkedHashMap;
        c929660aBtLIZ.LIZLLL = traceMetaWrapper.LIZLLL;
        c929660aBtLIZ.LJFF = traceMetaWrapper.LJFF;
        c929660aBtLIZ.LJ = traceMetaWrapper.LJ;
        c929660aBtLIZ.LJIIIZ = traceMetaWrapper.LJIIIZ;
        c929660aBtLIZ.LJIIJ = traceMetaWrapper.LJIIJ;
        return c929660aBtLIZ.LIZ();
    }

    @Override // com.bytedance.android.livesdkapi.livetrace.ILiveCloudGameTraceMonitor
    public final void reportTraceEvent(String businessType, String eventType, String step, String str, String str2, Map<String, Object> map, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        boolean z;
        boolean z2;
        String str3;
        String str4;
        int iIntValue;
        Integer num;
        Map<String, Object> linkedHashMap = map;
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(step, "step");
        if (!LIZIZ) {
            return;
        }
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        TraceMetaWrapper.Builder builder = TraceMetaWrapper.Companion.builder(eventType, businessType);
        builder.productId("webcast_client_game");
        builder.step(step);
        builder.traceId(str);
        builder.userId(currentUserIdStr);
        builder.roomId(str2);
        if (linkedHashMap != null && linkedHashMap.containsKey("error_code")) {
            z = true;
        } else {
            z = false;
        }
        Object objCreateFailure = null;
        if (z) {
            Object obj = linkedHashMap.get("error_code");
            if ((obj instanceof Integer) && (num = (Integer) obj) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            builder.statusCode(Integer.valueOf(iIntValue));
            linkedHashMap.remove("error_code");
        }
        if (linkedHashMap != null && linkedHashMap.containsKey("error_msg")) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str5 = "";
        if (z2) {
            Object obj2 = linkedHashMap.get("error_msg");
            if (!(obj2 instanceof String) || (str4 = (String) obj2) == null) {
                str4 = "";
            }
            builder.statusMsg(str4);
            linkedHashMap.remove("error_msg");
        }
        if (linkedHashMap != null) {
            if (linkedHashMap.containsKey("log_id")) {
                Object obj3 = linkedHashMap.get("log_id");
                if ((obj3 instanceof String) && (str3 = (String) obj3) != null) {
                    str5 = str3;
                }
                builder.logId(str5);
                linkedHashMap.remove("log_id");
            }
            linkedHashMap.put("report_source", "Android");
        } else {
            linkedHashMap = new LinkedHashMap<>();
        }
        builder.index(linkedHashMap);
        TraceMetaWrapper traceMetaWrapperBuild = builder.build();
        if (LIZJ == null) {
            C1484260ocP.LIZLLL("CloudGameTraceMonitor", "initialize monitor thread", false);
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("cloud_game_monitor");
            LIZJ = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
            C0HUF c0huf = LIZLLL;
            if (c0huf != null) {
                QmiHandler.removeCallbacksAndMessages2(c0huf, null);
            }
            final Looper looper = pthreadHandlerThreadV2.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.0HUF
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(looper);
                    Intrinsics.checkNotNullParameter(looper, "looper");
                }

                public final void LJI(Message msg) {
                    Function0 function0;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    int i = msg.what;
                    Object objInvoke = null;
                    if (i != -1) {
                        if (i == 0) {
                            QmiHandler.removeMessages2(this, -1);
                            try {
                                Object obj4 = msg.obj;
                                if (TypeIntrinsics.isFunctionOfArity(obj4, 0) && (function0 = (Function0) obj4) != null) {
                                    objInvoke = function0.invoke();
                                }
                                Result.m1866constructorimpl(objInvoke);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.li.g.clo28", "com_bytedance_android_livesdk_gamecp_CloudGameTraceMonitor$MonitorHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            sendEmptyMessageDelayed(-1, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                            return;
                        }
                        return;
                    }
                    QmiHandler.removeCallbacksAndMessages2(this, null);
                    try {
                        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = C2237531Cb6.LIZJ;
                        if (pthreadHandlerThreadV22 != null) {
                            pthreadHandlerThreadV22.quitSafely();
                        }
                        C2237531Cb6.LIZJ = null;
                        C2237531Cb6.LIZLLL = null;
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.li.g.clo28", "com_bytedance_android_livesdk_gamecp_CloudGameTraceMonitor$MonitorHandler_fork_by_async_handleMessage", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "CloudGameTraceMonitor_reportTraceEvent");
            LIZLLL = (C0HUF) transmitHandler;
        }
        try {
            C2237351Cao c2237351CaoLIZ = LIZ(traceMetaWrapperBuild);
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            messageObtain.obj = new AObjectS77S0400000_30(c2237351CaoLIZ, jSONObject, jSONObject2, jSONObject3, 1);
            C0HUF c0huf2 = LIZLLL;
            if (c0huf2 != null) {
                objCreateFailure = Boolean.valueOf(c0huf2.sendMessage(messageObtain));
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.g.clo62", "rtra1e", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1484260ocP.LIZJ("CloudGameTraceMonitor", thM1869exceptionOrNullimpl, false);
        }
    }
}
