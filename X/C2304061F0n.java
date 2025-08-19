package X;

import X.C2302691Ey0;
import X.C2302701Ey1;
import X.C2302851EyG;
import X.C2302921EyN;
import X.C2303151Eyk;
import X.C2304061F0n;
import X.C2304071F0o;
import X.C2304081F0p;
import X.C2304091F0q;
import android.util.Log;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* renamed from: X.1F0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304061F0n {
    public static final /* synthetic */ int LIZ = 0;

    public static C2304081F0p LIZ(C2304091F0q c2304091F0q, JSONObject jSONObject) {
        for (C2304081F0p c2304081F0p : c2304091F0q.LIZ()) {
            if (c2304081F0p.LIZJ().isEmpty() || c2304081F0p.LIZJ().contains(jSONObject.optString(c2304081F0p.LIZIZ()))) {
                return c2304081F0p;
            }
        }
        return new C2304081F0p();
    }

    public static void LIZJ(final int i, final C2302691Ey0 c2302691Ey0, String str, String str2, String str3, int i2) {
        final String str4 = str3;
        final String str5 = str2;
        final String str6 = str;
        final String str7 = null;
        if ((i2 & 4) != 0) {
            str6 = null;
        }
        if ((i2 & 8) != 0) {
            str5 = null;
        }
        if ((i2 & 16) != 0) {
            str4 = null;
        }
        final boolean z = false;
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: com.bytedance.android.bcm.impl.monitor.BcmMonitor$monitorParamsCheck$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMonitorDepend monitorDepend;
                try {
                    JSONObject category = new JSONObject().putOpt("btm_page", str6).putOpt("error_code", Integer.valueOf(i)).putOpt("btm", str5).putOpt("page_name", str4);
                    JSONObject extraLog = new JSONObject().putOpt("error_msg", str7);
                    C2302691Ey0 c2302691Ey02 = c2302691Ey0;
                    Intrinsics.checkExpressionValueIsNotNull(extraLog, "extraLog");
                    c2302691Ey02.LIZ(extraLog);
                    C2304071F0o c2304071F0oLJIIIZ = BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIIZ();
                    String str8 = "unknown";
                    if (c2304071F0oLJIIIZ.LJ() == 1 && c2304071F0oLJIIIZ.LIZLLL().containsKey(Integer.valueOf(i))) {
                        C2304091F0q c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZLLL().get(Integer.valueOf(i));
                        if (c2304091F0qLIZ == null) {
                            c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZ();
                        }
                        Intrinsics.checkExpressionValueIsNotNull(category, "category");
                        C2304081F0p c2304081F0pLIZ = C2304061F0n.LIZ(c2304091F0qLIZ, category);
                        if ((c2304081F0pLIZ.LIZ() < 2 || c2304071F0oLJIIIZ.LIZJ() != 0) && (monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend()) != null) {
                            monitorDepend.monitorEvent("btmsdk_monitor", category, null, extraLog);
                        }
                        if (c2304091F0qLIZ.LIZIZ() == 1) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<String> itKeys = extraLog.keys();
                            Intrinsics.checkExpressionValueIsNotNull(itKeys, "extraLog.keys()");
                            while (itKeys.hasNext()) {
                                String key = itKeys.next();
                                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                linkedHashMap.put(key, extraLog.opt(key));
                            }
                            linkedHashMap.put("error_code_level", Integer.valueOf(c2304081F0pLIZ.LIZ()));
                            linkedHashMap.put("error_code_sdk_error", Integer.valueOf(c2304091F0qLIZ.LIZLLL()));
                            if (c2304091F0qLIZ.LIZ().size() > 1) {
                                linkedHashMap.put("error_code_param", c2304081F0pLIZ.LIZIZ());
                                linkedHashMap.put("error_code_value", c2304081F0pLIZ.LIZJ());
                            }
                            C2303151Eyk c2303151Eyk = C2302851EyG.LIZ;
                            int i3 = i;
                            String str9 = str5;
                            if (str9 != null || (str9 = str6) != null) {
                                str8 = str9;
                            }
                            C2302851EyG.LIZ(i3, str8, linkedHashMap);
                        }
                        ALogger.INSTANCE.bcmMonitor(String.valueOf(i), z, Integer.valueOf(c2304081F0pLIZ.LIZ()), new ALambdaS571S0200000_46(category, extraLog, 2));
                    } else {
                        IMonitorDepend monitorDepend2 = BtmHostDependManager.INSTANCE.getMonitorDepend();
                        if (monitorDepend2 != null) {
                            monitorDepend2.monitorEvent("btmsdk_monitor", category, null, extraLog);
                        }
                        C2303151Eyk c2303151Eyk2 = C2302851EyG.LIZ;
                        int i4 = i;
                        String str10 = str5;
                        if (str10 != null || (str10 = str6) != null) {
                            str8 = str10;
                        }
                        C2302851EyG.LIZIZ(i4, str8, extraLog);
                        ALogger.INSTANCE.bcmMonitor(String.valueOf(i), z, null, new ALambdaS571S0200000_46(category, extraLog, 3));
                    }
                    C2302701Ey1.LIZ(c2302691Ey0, str6, str5);
                    Result.m1866constructorimpl(null);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bc.im.mon.BcmMonitor$monitorParamsCheck$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }, true);
    }

    public static void LIZIZ(final int i, String str, String str2, String str3, Throwable th, Function1 function1, int i2) {
        final AFLambdaS348S0000000_50 aFLambdaS348S0000000_50;
        final String str4 = str2;
        final AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = function1;
        final String str5 = str3;
        final String str6 = str;
        if ((i2 & 2) != 0) {
            str6 = "";
        }
        final Throwable th2 = null;
        if ((i2 & 4) != 0) {
            str4 = null;
        }
        if ((i2 & 8) != 0) {
            str5 = null;
        }
        final boolean z = false;
        if ((i2 & 32) != 0) {
            aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(14);
        } else {
            aFLambdaS348S0000000_50 = null;
        }
        if ((i2 & 64) == 0) {
            th2 = th;
        }
        if ((i2 & 128) != 0) {
            aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(1);
        }
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: com.bytedance.android.bcm.impl.monitor.BcmMonitor$monitor$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMonitorDepend monitorDepend;
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        String str7 = str5;
                        if (str7 == null) {
                            str7 = "";
                        }
                        jSONObject.put("page_name", str7);
                        jSONObject.put("error_code", i);
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.a.bc.im.mon.BcmMonitor$monitor$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    aFLambdaS397S0000000_39.invoke(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_msg", str6);
                        jSONObject2.put("lazy_msg", String.valueOf(aFLambdaS348S0000000_50.invoke()));
                        Throwable th4 = th2;
                        if (th4 != null) {
                            String stackTraceString = Log.getStackTraceString(th4);
                            Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(it)");
                            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(stackTraceString.length(), 1000);
                            if (iCoerceAtMost > 0) {
                                String strSubstring = stackTraceString.substring(0, iCoerceAtMost);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                jSONObject2.put("stack_trace", strSubstring);
                            }
                        }
                    } catch (Throwable th5) {
                        CatcherTrace.reportThrowable(th5, "c.b.a.bc.im.mon.BcmMonitor$monitor$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    BtmSetting btmSetting = BtmSetting.LIZLLL;
                    C2304071F0o c2304071F0oLJIIIZ = btmSetting.LIZIZ().LIZLLL().LJIIIZ();
                    if (btmSetting.LIZIZ().LIZLLL().LJIIIZ().LJ() == 1 && c2304071F0oLJIIIZ.LIZLLL().containsKey(Integer.valueOf(i))) {
                        C2304091F0q c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZLLL().get(Integer.valueOf(i));
                        if (c2304091F0qLIZ == null) {
                            c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZ();
                        }
                        C2304081F0p c2304081F0pLIZ = C2304061F0n.LIZ(c2304091F0qLIZ, jSONObject);
                        if ((c2304081F0pLIZ.LIZ() < 2 || c2304071F0oLJIIIZ.LIZJ() != 0) && (monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend()) != null) {
                            monitorDepend.monitorEvent("btmsdk_monitor", jSONObject, null, jSONObject2);
                        }
                        ALogger.INSTANCE.btmMonitor(String.valueOf(i), z, Integer.valueOf(c2304081F0pLIZ.LIZ()), new ALambdaS571S0200000_46(jSONObject, jSONObject2, 0));
                        if (c2304091F0qLIZ.LIZIZ() == 1) {
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator<String> itKeys = jSONObject2.keys();
                            Intrinsics.checkExpressionValueIsNotNull(itKeys, "extraLog.keys()");
                            while (itKeys.hasNext()) {
                                String key = itKeys.next();
                                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                linkedHashMap.put(key, jSONObject2.opt(key));
                            }
                            Iterator<String> itKeys2 = jSONObject.keys();
                            Intrinsics.checkExpressionValueIsNotNull(itKeys2, "category.keys()");
                            while (itKeys2.hasNext()) {
                                String key2 = itKeys2.next();
                                Intrinsics.checkExpressionValueIsNotNull(key2, "key");
                                linkedHashMap.put(key2, jSONObject.opt(key2));
                            }
                            linkedHashMap.put("error_code_level", Integer.valueOf(c2304081F0pLIZ.LIZ()));
                            linkedHashMap.put("error_code_sdk_error", Integer.valueOf(c2304091F0qLIZ.LIZLLL()));
                            if (c2304091F0qLIZ.LIZ().size() > 1) {
                                linkedHashMap.put("error_code_param", c2304081F0pLIZ.LIZIZ());
                                linkedHashMap.put("error_code_value", c2304081F0pLIZ.LIZJ());
                            }
                            C2303151Eyk c2303151Eyk = C2302851EyG.LIZ;
                            int i3 = i;
                            String str8 = str4;
                            if (str8 == null && (str8 = str5) == null) {
                                str8 = "unknown";
                            }
                            C2302851EyG.LIZ(i3, str8, linkedHashMap);
                        }
                        if (c2304091F0qLIZ.LIZJ() == 1 && c2304071F0oLJIIIZ.LIZIZ() == 1) {
                            C2302921EyN.LIZ(i, "BtmSDK_Monitor_" + i);
                        }
                    } else {
                        IMonitorDepend monitorDepend2 = BtmHostDependManager.INSTANCE.getMonitorDepend();
                        if (monitorDepend2 != null) {
                            monitorDepend2.monitorEvent("btmsdk_monitor", jSONObject, null, jSONObject2);
                        }
                        ALogger.INSTANCE.btmMonitor(String.valueOf(i), z, null, new ALambdaS571S0200000_46(jSONObject, jSONObject2, 1));
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th6) {
                    CatcherTrace.reportThrowable(th6, "c.b.a.bc.im.mon.BcmMonitor$monitor$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th6));
                }
            }
        }, true);
    }
}
