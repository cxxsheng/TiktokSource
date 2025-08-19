package com.bytedance.android.btm.impl.pageshow.checker;

import X.C1F0D;
import X.C2302851EyG;
import X.C2302921EyN;
import X.C2304071F0o;
import X.C2304081F0p;
import X.C2304091F0q;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class DuplicatedEnterPageChecker {
    public static final HashMap<String, C1F0D> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(167));

    public static void LIZ(String str, final String str2) {
        final C1F0D c1f0d;
        if (str2 != null && (c1f0d = LIZ.get(str)) != null) {
            String str3 = c1f0d.LJ;
            if (str3 == null || str3.length() == 0) {
                c1f0d.LJ = str2;
                Lazy lazy = BtmMonitor.LIZ;
                new Runnable() { // from class: com.bytedance.android.btm.impl.pageshow.checker.DuplicatedEnterPageChecker$monitor$$inlined$monitor$btm_impl_cnRelease$1
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean a = true;
                    public final /* synthetic */ int b = 2501;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IMonitorDepend monitorDepend;
                        try {
                            JSONObject jSONObjectPut = new JSONObject().put("error_code", this.b).put("page_name", c1f0d.LIZIZ);
                            Regex regex = BtmFormatUtils.LIZ;
                            Triple triple = new Triple(Integer.valueOf(this.b), jSONObjectPut.put("btm_page", BtmFormatUtils.LIZIZ(c1f0d.LIZJ)).put("btm", BtmFormatUtils.LJ(c1f0d.LIZ)).put("event_name", str2), null);
                            int iIntValue = ((Number) triple.getFirst()).intValue();
                            JSONObject jSONObject = (JSONObject) triple.getSecond();
                            JSONObject jSONObject2 = (JSONObject) triple.getThird();
                            C2304071F0o c2304071F0oLJIIIZ = BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIIZ();
                            String str4 = "";
                            try {
                                if (c2304071F0oLJIIIZ.LJ() == 1 && c2304071F0oLJIIIZ.LIZLLL().containsKey(Integer.valueOf(iIntValue))) {
                                    C2304091F0q c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZLLL().get(Integer.valueOf(iIntValue));
                                    if (c2304091F0qLIZ == null) {
                                        c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZ();
                                    }
                                    Lazy lazy2 = BtmMonitor.LIZ;
                                    try {
                                        C2304081F0p c2304081F0pLIZJ = BtmMonitor.LIZJ(c2304091F0qLIZ, jSONObject);
                                        if ((c2304081F0pLIZJ.LIZ() < 2 || c2304071F0oLJIIIZ.LIZJ() != 0) && (monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend()) != null) {
                                            monitorDepend.monitorEvent("btmsdk_monitor", jSONObject, null, jSONObject2);
                                        }
                                        if (c2304091F0qLIZ.LIZIZ() == 1) {
                                            String strOptString = jSONObject.optString("btm");
                                            if (strOptString == null) {
                                                strOptString = "";
                                            }
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            Iterator<String> itKeys = jSONObject.keys();
                                            Intrinsics.checkExpressionValueIsNotNull(itKeys, "category.keys()");
                                            while (itKeys.hasNext()) {
                                                String key = itKeys.next();
                                                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                                linkedHashMap.put(key, jSONObject.opt(key));
                                            }
                                            if (jSONObject2 != null) {
                                                Iterator<String> itKeys2 = jSONObject2.keys();
                                                Intrinsics.checkExpressionValueIsNotNull(itKeys2, "extraLog.keys()");
                                                while (itKeys2.hasNext()) {
                                                    String key2 = itKeys2.next();
                                                    Intrinsics.checkExpressionValueIsNotNull(key2, "key");
                                                    linkedHashMap.put(key2, jSONObject2.opt(key2));
                                                }
                                            }
                                            linkedHashMap.put("error_code_level", Integer.valueOf(c2304081F0pLIZJ.LIZ()));
                                            linkedHashMap.put("error_code_sdk_error", Integer.valueOf(c2304091F0qLIZ.LIZLLL()));
                                            if (c2304091F0qLIZ.LIZ().size() > 1) {
                                                linkedHashMap.put("error_code_param", c2304081F0pLIZJ.LIZIZ());
                                                linkedHashMap.put("error_code_value", c2304081F0pLIZJ.LIZJ());
                                            }
                                            C2302851EyG.LIZ(iIntValue, strOptString, linkedHashMap);
                                        }
                                        if (c2304091F0qLIZ.LIZJ() == 1 && c2304071F0oLJIIIZ.LIZIZ() == 1) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("BtmSDK_Monitor_");
                                            sb.append(iIntValue);
                                            C2302921EyN.LIZ(iIntValue, StringBuilderCache.release(sb));
                                        }
                                        ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), this.a, Integer.valueOf(c2304081F0pLIZJ.LIZ()), new ALambdaS571S0200000_46(jSONObject, jSONObject2, 10));
                                    } catch (Throwable th) {
                                        th = th;
                                        CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pageshow.che.DuplicatedEnterPageChecker$monitor$$inlined$monitor$btm_impl_cnRelease$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                        return;
                                    }
                                } else {
                                    IMonitorDepend monitorDepend2 = BtmHostDependManager.INSTANCE.getMonitorDepend();
                                    if (monitorDepend2 != null) {
                                        monitorDepend2.monitorEvent("btmsdk_monitor", jSONObject, null, jSONObject2);
                                    }
                                    Lazy lazy3 = BtmMonitor.LIZ;
                                    try {
                                        String strOptString2 = jSONObject.optString("btm");
                                        if (strOptString2 != null) {
                                            str4 = strOptString2;
                                        }
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("category", jSONObject);
                                        jSONObject3.put("extraLog", jSONObject2);
                                        C2302851EyG.LIZIZ(iIntValue, str4, jSONObject3);
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.a.bt.im.pageshow.che.DuplicatedEnterPageChecker$monitor$$inlined$monitor$btm_impl_cnRelease$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    C2302921EyN.LIZIZ(iIntValue, "BtmSDK_Monitor_" + iIntValue);
                                    ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), this.a, null, new ALambdaS571S0200000_46(jSONObject, jSONObject2, 11));
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                        }
                    }
                }.run();
            }
        }
    }
}
