package X;

import android.app.Activity;
import android.app.Application;
import android.os.Handler;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.AsyncReportMobError;
import com.ss.android.ugc.aweme.kiwi.util.QExecutor;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0u9t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697220u9t {
    @JvmStatic
    public static void LIZIZ(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ALog.i("MobErrorReport", errorMsg);
    }

    @JvmStatic
    public static void LIZJ(String tag, String errorMsg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ALog.i(tag, errorMsg);
    }

    public static void LIZLLL(C1697220u9t c1697220u9t, final MobTrackerChain mobTrackerChain, final int i, final Map extras) {
        c1697220u9t.getClass();
        Intrinsics.checkNotNullParameter(mobTrackerChain, "mobTrackerChain");
        Intrinsics.checkNotNullParameter(extras, "extras");
        final Throwable th = null;
        if (((Boolean) AsyncReportMobError.LIZ.getValue()).booleanValue()) {
            Handler handlerLIZIZ = QExecutor.INSTANCE.LIZIZ();
            if (handlerLIZIZ != null) {
                handlerLIZIZ.post(new Runnable() { // from class: X.0u9u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1697220u9t c1697220u9t2 = C1697210u9s.LIZ;
                        MobTrackerChain mobTrackerChain2 = mobTrackerChain;
                        int i2 = i;
                        Map<String, String> map = extras;
                        Throwable th2 = th;
                        c1697220u9t2.getClass();
                        C1697220u9t.LJ(mobTrackerChain2, i2, map, th2);
                    }
                });
                return;
            }
            return;
        }
        LJ(mobTrackerChain, i, extras, null);
    }

    @JvmStatic
    public static void LJ(final MobTrackerChain mobTrackerChain, int i, Map extras, Throwable th) {
        String simpleName;
        Throwable illegalArgumentException = th;
        Intrinsics.checkNotNullParameter(mobTrackerChain, "mobTrackerChain");
        Intrinsics.checkNotNullParameter(extras, "extras");
        ALog.i("MobErrorReport", "errorKey: " + mobTrackerChain.LJFF + " errorCode:" + i + ", extras:" + extras);
        if (illegalArgumentException == null) {
            illegalArgumentException = new IllegalArgumentException("key:" + i + ' ' + mobTrackerChain.LIZ + ' ' + mobTrackerChain.LJFF + " :" + extras);
        }
        try {
            JSONObject jSONObject = new JSONObject(extras);
            jSONObject.put("error_code", i);
            jSONObject.put("event_name", mobTrackerChain.LJFF);
            jSONObject.put("event_type", mobTrackerChain.LIZ);
            jSONObject.put("current_class", ActivityStack.getTopActivity());
            jSONObject.put("error_chain", C1697140u9l.LJFF());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("throwable", StackTraceUtils.getStackTraceString(illegalArgumentException));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("error_code", String.valueOf(i));
            linkedHashMap.put("event_name", mobTrackerChain.LJFF);
            linkedHashMap.put("event_type", mobTrackerChain.LIZ);
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                simpleName = topActivity.getClass().getSimpleName();
            } else {
                simpleName = "";
            }
            linkedHashMap.put("current_class", simpleName);
            linkedHashMap.put("error_chain", C1697140u9l.LJFF());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("mob_error_report", linkedHashMap, "com.ss.android.ugc.aweme.playlet.mob.util.MobErrorReport", "com.ss.android.ugc.aweme.playlet.mob.util.MobErrorReport$Companion", "reportErrorInternal", "(Lcom/ss/android/ugc/aweme/playlet/mob/MobTrackerChain;ILjava/util/Map;Ljava/lang/Throwable;)V", "0");
            ApmAgent.monitorEvent("entertainment_mob_error", jSONObject, null, jSONObject2);
            if (i < 0) {
                if (Intrinsics.areEqual(AppContextManager.INSTANCE.getChannel(), "local_test")) {
                    final String str = (String) extras.get("force_toast");
                    QExecutor.INSTANCE.main().post(new Runnable() { // from class: X.0WOn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Activity topActivity2 = ActivityStack.getTopActivity();
                            if (topActivity2 != null) {
                                Application application = topActivity2.getApplication();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(mobTrackerChain.LJFF);
                                sb.append(" 核心参数");
                                sb.append(str);
                                sb.append("上报为空");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(application, StringBuilderCache.release(sb), 0));
                            }
                        }
                    });
                }
                String errorMsg = "!!!! error:" + mobTrackerChain.LJFF + ' ' + extras;
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                ALog.e("MobErrorReport", errorMsg);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pla2.mob.uti.mob17", "rerint1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static void LIZ(String firstMapKey, Map firstMap, Map secondMap, Map errorMap, String secondMapKey) {
        Intrinsics.checkNotNullParameter(firstMap, "firstMap");
        Intrinsics.checkNotNullParameter(firstMapKey, "firstMapKey");
        Intrinsics.checkNotNullParameter(secondMap, "secondMap");
        Intrinsics.checkNotNullParameter(secondMapKey, "secondMapKey");
        Intrinsics.checkNotNullParameter(errorMap, "errorMap");
        ArrayList arrayList = new ArrayList(firstMap.size());
        Iterator it = firstMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getKey());
        }
        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
        ArrayList arrayList2 = new ArrayList(secondMap.size());
        Iterator it2 = secondMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList2.add(((Map.Entry) it2.next()).getKey());
        }
        for (String str : CollectionsKt___CollectionsKt.intersect(set, CollectionsKt___CollectionsKt.toSet(arrayList2))) {
            String str2 = (String) firstMap.get(str);
            String str3 = (String) secondMap.get(str);
            if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0 && !Intrinsics.areEqual(str2, str3)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("covered key:");
                sb.append(str);
                String strRelease = StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" value is diff ");
                sb2.append(firstMapKey);
                sb2.append(':');
                sb2.append(str2);
                sb2.append(' ');
                sb2.append(secondMapKey);
                sb2.append(':');
                sb2.append(str3);
                ((HashMap) errorMap).put(strRelease, StringBuilderCache.release(sb2));
            }
        }
    }
}
