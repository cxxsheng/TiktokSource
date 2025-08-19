package X;

import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.national_task_impl.retrofit.LightMissionNetApi;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.19Wm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21594919Wm {
    public static long LIZ;
    public static final TransmitHandler LIZIZ;
    public static final RunnableC21595719Wu LIZJ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MissionReportHelper_<clinit>_handler");
        LIZIZ = transmitHandler;
        LIZJ = RunnableC21595719Wu.a;
    }

    public static void LIZJ() {
        LIZ = System.currentTimeMillis();
        TransmitHandler transmitHandler = LIZIZ;
        RunnableC21595719Wu runnableC21595719Wu = LIZJ;
        QmiHandler.removeCallbacks2(transmitHandler, runnableC21595719Wu);
        transmitHandler.postDelayed(runnableC21595719Wu, 15000L);
    }

    public static void LIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis() - LIZ;
        if (jCurrentTimeMillis > 15000) {
            jCurrentTimeMillis = 15000;
        }
        QmiHandler.removeCallbacks2(LIZIZ, LIZJ);
        if (jCurrentTimeMillis <= 2000) {
            return;
        }
        LIZIZ(jCurrentTimeMillis);
    }

    public static void LIZIZ(long j) {
        Object first;
        Pair pairLJ;
        String str;
        int i;
        String str2;
        Pair pairLJ2 = C21595419Wr.LJ();
        if (pairLJ2 != null && (first = pairLJ2.getFirst()) != null && (pairLJ = C21595419Wr.LJ()) != null && (str = (String) pairLJ.getSecond()) != null) {
            if (Intrinsics.areEqual(first, "profile")) {
                i = 10001;
            } else if (Intrinsics.areEqual(first, MiPushMessage.KEY_TOPIC)) {
                i = 10003;
            } else {
                return;
            }
            C1801670wsM c1801670wsMLIZJ = C21595419Wr.LIZJ();
            if (c1801670wsMLIZJ == null) {
                return;
            }
            LightMissionNetApi.LightMissionApi lightMissionApi = LightMissionNetApi.LIZ;
            C21596019Wx c21596019Wx = C21595419Wr.LIZ;
            final Runnable runnable = null;
            if (c21596019Wx != null) {
                str2 = c21596019Wx.LIZ;
            } else {
                str2 = null;
            }
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            String str4 = c1801670wsMLIZJ.LIZIZ;
            if (str4 != null) {
                str3 = str4;
            }
            final C19E9 c19e9 = new C19E9(Integer.valueOf(c1801670wsMLIZJ.LIZJ), str2, str3, i, j, str);
            int i2 = c19e9.LIZ;
            if (i2 != 10001) {
                if (i2 != 10003) {
                    Logger.throwException(new Exception("MissionMsgType is wrong!!!"));
                } else {
                    runnable = new Runnable() { // from class: X.19E7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                LightMissionNetApi.LightMissionApi lightMissionApi2 = LightMissionNetApi.LIZ;
                                if (lightMissionApi2 != null) {
                                    JSONObject jSONObject = new JSONObject();
                                    C19E9 c19e92 = c19e9;
                                    jSONObject.put("msg_type", c19e92.LIZ);
                                    jSONObject.put("update_type", c19e92.LJFF);
                                    jSONObject.put("mission_id", c19e92.LIZIZ);
                                    jSONObject.put("requirement_id", c19e92.LIZJ);
                                    jSONObject.put("topic_id", c19e92.LIZLLL);
                                    jSONObject.put("duration", c19e92.LJ);
                                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                    byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                    ListenableFuture<String> listenableFutureReportEvent = lightMissionApi2.reportEvent(1, new TypedByteArray("application/json", bytes, new String[0]));
                                    if (listenableFutureReportEvent != null) {
                                        listenableFutureReportEvent.get();
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.nat7.retrofit.LightMissionNetApi$reportStayPageEvent$runnable$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            }
                        }
                    };
                }
            } else {
                runnable = new Runnable() { // from class: X.19E8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            LightMissionNetApi.LightMissionApi lightMissionApi2 = LightMissionNetApi.LIZ;
                            if (lightMissionApi2 != null) {
                                JSONObject jSONObject = new JSONObject();
                                C19E9 c19e92 = c19e9;
                                jSONObject.put("msg_type", c19e92.LIZ);
                                jSONObject.put("update_type", c19e92.LJFF);
                                jSONObject.put("mission_id", c19e92.LIZIZ);
                                jSONObject.put("requirement_id", c19e92.LIZJ);
                                jSONObject.put("author_id", c19e92.LIZLLL);
                                jSONObject.put("duration", c19e92.LJ);
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
                                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                                ListenableFuture<String> listenableFutureReportEvent = lightMissionApi2.reportEvent(1, new TypedByteArray("application/json", bytes, new String[0]));
                                if (listenableFutureReportEvent != null) {
                                    listenableFutureReportEvent.get();
                                }
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.nat7.retrofit.LightMissionNetApi$reportStayPageEvent$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                };
            }
            Task.callInBackground(new Callable() { // from class: X.01ct
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            });
        }
    }
}
