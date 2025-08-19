package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.depend.container.model.ActionCheckModel;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.model.CrossZoneUserType;
import com.bytedance.ug.sdk.luckydog.api.task.LuckyDogTaskManager;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14xK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20474714xK {
    public static final C20474714xK LJIIIIZZ = new C20474714xK();
    public long LIZLLL;
    public CrossZoneUserType LJ;
    public ActionCheckModel LJFF;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public final CopyOnWriteArrayList<InterfaceC20475114xO> LJI = new CopyOnWriteArrayList<>();
    public final AtomicBoolean LJII = new AtomicBoolean(false);

    public final void LIZ(String str) throws JSONException {
        LuckyDogApiConfigManager.INSTANCE.getClass();
        if (!LuckyDogApiConfigManager.LIZ()) {
            LuckyDogLogger.i("LuckyDogCheckCrossManager", "handleCrossVerifySuccess call, 端上没有接入, 逻辑不会被执行");
            return;
        }
        if (!this.LIZIZ.get()) {
            this.LIZ.compareAndSet(false, true);
            return;
        }
        if (this.LJII.get()) {
            LuckyDogLogger.d("LuckyDogCheckCrossManager", "进过后台 不上报lucydog_wait_cross_launch_verify_fail");
            return;
        }
        if (this.LIZ.get()) {
            LuckyDogLogger.d("LuckyDogCheckCrossManager", "已标记要等待, 不上报lucydog_wait_cross_launch_verify_fail");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            long j = (jCurrentTimeMillis - this.LIZLLL) / 1000;
            String str2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(jCurrentTimeMillis));
            Intrinsics.checkExpressionValueIsNotNull(str2, "sdf.format(Date(timeStamp))");
            jSONObject.put("from", str).put("delay_time", j).put("report_fail_time", str2);
            LuckyDogAppLog.onAppLogEvent("lucydog_wait_cross_launch_verify_fail", jSONObject);
            LuckyDogLogger.i("LuckyDogCheckCrossManager", "report lucydog_wait_cross_launch_verify_fail, from: " + str + ", delay_time: " + j);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.man.LuckyDogCheckCrossManager", "reportWaitingVerifyFail", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZIZ(ActionCheckModel actionCheckModel, CrossZoneUserType crossZoneUserType, String str) throws JSONException {
        String string;
        Object objValueOf;
        LuckyDogApiConfigManager.INSTANCE.getClass();
        if (!LuckyDogApiConfigManager.LIZ()) {
            LuckyDogLogger.i("LuckyDogCheckCrossManager", "notifyAllListeners call, 端上没有接入, 不会对端上发任何通知");
            return;
        }
        if (!this.LIZIZ.get()) {
            this.LIZLLL = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyAllListeners 被调用, 通知端上调用查询接口查询是否是导量用户, lastCheckResult: ");
            if (actionCheckModel != null) {
                string = actionCheckModel.toString();
            } else {
                string = null;
            }
            sb.append(string);
            sb.append(", notifyShortcutFlag(1拉新 2拉活):");
            if (crossZoneUserType != null) {
                objValueOf = Integer.valueOf(crossZoneUserType.getValue());
            } else {
                objValueOf = "null";
            }
            sb.append(objValueOf);
            LuckyDogLogger.i("LuckyDogCheckCrossManager", StringBuilderCache.release(sb));
            Iterator<InterfaceC20475114xO> it = this.LJI.iterator();
            while (it.hasNext()) {
                InterfaceC20475114xO next = it.next();
                LuckyDogTaskManager.INSTANCE.getClass();
                LuckyDogTaskManager.LIZ();
                next.LIZ();
            }
            this.LIZIZ.set(true);
            this.LJ = crossZoneUserType;
            this.LJFF = actionCheckModel;
            this.LIZJ.set(true);
            JSONObject jSONObject = new JSONObject();
            try {
                String str2 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(this.LIZLLL));
                Intrinsics.checkExpressionValueIsNotNull(str2, "sdf.format(Date(timeStamp))");
                jSONObject.put("notify_time", str2);
                jSONObject.put("from", str);
                LuckyDogAppLog.onAppLogEvent("lucydog_notify_check_cross", jSONObject);
                LuckyDogLogger.i("LuckyDogCheckCrossManager", "report lucydog_notify_check_cross, from: " + str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.man.LuckyDogCheckCrossManager", "reportNotifyCheckCross", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
