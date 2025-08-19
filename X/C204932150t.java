package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.task.taskmanager.ExtsKt;
import com.bytedance.ug.sdk.luckydog.api.time.TimeManager;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.bytedance.ug.sdk.tools.lifecycle.callback.EmptyLifecycleCallback;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.ALambdaS872S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.150t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C204932150t {
    public static final /* synthetic */ KProperty[] LJI;
    public final SharePrefHelper LIZJ;
    public final Lazy LIZLLL;
    public final InterfaceC204936150x LJFF;
    public final String LJ = "luckydog_dialog";
    public volatile ConcurrentHashMap<String, JSONObject> LIZ = new ConcurrentHashMap<>();
    public final CopyOnWriteArrayList<String> LIZIZ = new CopyOnWriteArrayList<>();

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C204932150t.class), "appStatusCallback", "getAppStatusCallback()Lcom/bytedance/ug/sdk/tools/lifecycle/callback/EmptyLifecycleCallback;");
        Reflection.property1(propertyReference1Impl);
        LJI = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C204932150t(C204935150w c204935150w) {
        JSONObject jSONObject;
        Object objCreateFailure;
        this.LJFF = c204935150w;
        SharePrefHelper sharePrefHelper = SharePrefHelper.getInstance("lucky_sidechain_tracker");
        this.LIZJ = sharePrefHelper;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS872S0100000_41(this, 123));
        this.LIZLLL = lazy;
        KProperty[] kPropertyArr = LJI;
        LifecycleSDK.registerAppLifecycleCallback((EmptyLifecycleCallback) lazy.getValue());
        try {
            String pref = sharePrefHelper.getPref("luckydog_dialog", "");
            if (TextUtils.isEmpty(pref)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(pref);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sidechaintracker.LuckySideChainTracker", "getTotalCatch", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(this.LJ, ExtsKt.LIZ("getCachedData() ", th.getLocalizedMessage()), th);
            jSONObject = new JSONObject();
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String identity = itKeys.next();
            ConcurrentHashMap<String, JSONObject> concurrentHashMap = this.LIZ;
            Intrinsics.checkExpressionValueIsNotNull(identity, "identity");
            try {
                objCreateFailure = new JSONObject(jSONObject.optString(identity, ""));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.api.sidechaintracker.LuckySideChainTracker", "onStartup", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                String str = this.LJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStartup e = ");
                sb.append(thM1869exceptionOrNullimpl);
                LuckyDogLogger.e(str, StringBuilderCache.release(sb));
            }
            if (Result.m1872isFailureimpl(objCreateFailure) || objCreateFailure == null) {
                objCreateFailure = new JSONObject();
            }
            concurrentHashMap.put(identity, objCreateFailure);
        }
    }

    public final void LIZ(String str, JSONObject jSONObject) {
        JSONObject jSONObjectLIZIZ = this.LIZ.get(str);
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (jSONObject != null) {
                if (jSONObjectLIZIZ != null) {
                    jSONObjectLIZIZ.put("tracker_data", jSONObject);
                } else {
                    jSONObject2.put("init_from_cache", 1);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("receive_count", 0);
                    TimeManager timeManagerInst = TimeManager.inst();
                    Intrinsics.checkExpressionValueIsNotNull(timeManagerInst, "TimeManager.inst()");
                    jSONObject3.put("event_receive_time_ms", timeManagerInst.getCurrentTimeStamp());
                    jSONObjectLIZIZ = LIZIZ(str, jSONObject, jSONObject2, jSONObject3);
                }
                this.LIZ.put(str, jSONObjectLIZIZ);
            }
            this.LIZIZ.add(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sidechaintracker.LuckySideChainTracker", "activateCachedTrackedObject", "java/lang/Throwable", ProfileManager.VERSION);
            String str2 = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("activateCachedTrackedObject e = ");
            sb.append(th);
            LuckyDogLogger.e(str2, StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(String str, JSONObject jSONObject) {
        if (str != null && str.length() != 0) {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reason_map");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                jSONObjectOptJSONObject.put(str, jSONObjectOptJSONObject.optInt(str, 0) + 1);
                jSONObject.put("reason_map", jSONObjectOptJSONObject);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sidechaintracker.LuckySideChainTracker", "updateDataReasonMap", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.i(this.LJ, "updateDataReasonMap e = " + th);
                return;
            }
        }
        LuckyDogLogger.i(this.LJ, "updateDataReasonMap reason is null");
    }

    public final void LIZLLL(String str, String str2) {
        JSONObject jSONObject = this.LIZ.get(str);
        try {
            if (jSONObject == null) {
                LuckyDogLogger.e(this.LJ, "updateObjectStatus data = null");
                return;
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extra_data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("status", str2);
            jSONObject.put("extra_data", jSONObjectOptJSONObject);
            this.LIZ.put(str, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sidechaintracker.LuckySideChainTracker", "updateObjectStatus", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(this.LJ, "updateObjectStatus e = " + th);
        }
    }

    public final JSONObject LIZIZ(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("identity", str);
            if (jSONObject != null) {
                jSONObject4.put("tracker_data", jSONObject);
            }
            jSONObject4.put("reason_map", jSONObject2);
            jSONObject4.put("extra_data", jSONObject3);
            return jSONObject4;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.api.sidechaintracker.LuckySideChainTracker", "gned", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e(this.LJ, "getNewData e = " + th);
            return jSONObject4;
        }
    }
}
