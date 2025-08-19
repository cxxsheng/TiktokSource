package X;

import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.029r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5848029r {
    public static Map LIZ(String str, Map map) {
        Object objCreateFailure;
        long jLongValue;
        long jLongValue2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            Iterator it = map.keySet().iterator();
            while (true) {
                long jLongValue3 = 0;
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) it.next();
                if (StringsKt__StringsJVMKt.endsWith$default(str2, "_start", false, 2, null)) {
                    String strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "_start", "", false, 4, (Object) null);
                    Number number = (Number) map.get(str2);
                    if (number != null) {
                        jLongValue = number.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    if (jLongValue > 0) {
                        Map linkedHashMap3 = (Map) linkedHashMap2.get(strReplace$default);
                        if (linkedHashMap3 == null) {
                            linkedHashMap3 = new LinkedHashMap();
                        }
                        linkedHashMap3.put("start", Long.valueOf(jLongValue));
                        linkedHashMap2.put(strReplace$default, linkedHashMap3);
                    }
                } else if (StringsKt__StringsJVMKt.endsWith$default(str2, "_end", false, 2, null)) {
                    String strReplace$default2 = StringsKt__StringsJVMKt.replace$default(str2, "_end", "", false, 4, (Object) null);
                    Number number2 = (Number) map.get(str2);
                    if (number2 != null) {
                        jLongValue2 = number2.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    if (jLongValue2 > 0) {
                        Map linkedHashMap4 = (Map) linkedHashMap2.get(strReplace$default2);
                        if (linkedHashMap4 == null) {
                            linkedHashMap4 = new LinkedHashMap();
                        }
                        linkedHashMap4.put("end", Long.valueOf(jLongValue2));
                        linkedHashMap2.put(strReplace$default2, linkedHashMap4);
                    }
                } else {
                    Map linkedHashMap5 = (Map) linkedHashMap2.get(str2);
                    if (linkedHashMap5 == null) {
                        linkedHashMap5 = new LinkedHashMap();
                    }
                    Number number3 = (Number) map.get(str2);
                    if (number3 != null) {
                        jLongValue3 = number3.longValue();
                    }
                    linkedHashMap5.put(str2, Long.valueOf(jLongValue3));
                    linkedHashMap2.put(str2, linkedHashMap5);
                }
            }
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                if (((Map) entry.getValue()).containsKey("start") && ((Map) entry.getValue()).containsKey("end")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append((String) entry.getKey());
                    sb.append("_cost");
                    String strRelease = StringBuilderCache.release(sb);
                    if (StringUtilKt.isNotNullOrEmpty(str)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(strRelease);
                        strRelease = StringBuilderCache.release(sb2);
                    }
                    Object obj = ((Map) entry.getValue()).get("end");
                    if (obj == null) {
                        obj = 0L;
                    }
                    long jLongValue4 = ((Number) obj).longValue();
                    Object obj2 = ((Map) entry.getValue()).get("start");
                    if (obj2 == null) {
                        obj2 = 0L;
                    }
                    linkedHashMap.put(strRelease, Long.valueOf(jLongValue4 - ((Number) obj2).longValue()));
                } else {
                    for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                        if (!Intrinsics.areEqual(entry2.getKey(), "start") && !Intrinsics.areEqual(entry2.getKey(), "end")) {
                            String strRelease2 = (String) entry2.getKey();
                            if (StringUtilKt.isNotNullOrEmpty(str)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(str);
                                sb3.append(strRelease2);
                                strRelease2 = StringBuilderCache.release(sb3);
                            }
                            linkedHashMap.put(strRelease2, entry2.getValue());
                        } else {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append((String) entry.getKey());
                            sb4.append('_');
                            sb4.append((String) entry2.getKey());
                            String strRelease3 = StringBuilderCache.release(sb4);
                            if (StringUtilKt.isNotNullOrEmpty(str)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(str);
                                sb5.append(strRelease3);
                                strRelease3 = StringBuilderCache.release(sb5);
                            }
                            linkedHashMap.put(strRelease3, entry2.getValue());
                        }
                    }
                }
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.cu.api.mob.cub6", "extmet2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ALog.e("Cube", "extractSetupTiming error", thM1869exceptionOrNullimpl);
        }
        return linkedHashMap;
    }
}
