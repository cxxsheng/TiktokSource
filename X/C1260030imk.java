package X;

import O.O;
import android.os.Debug;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0imk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1260030imk {
    public static final Debug.MemoryInfo LIZ = new Debug.MemoryInfo();

    /* JADX WARN: Can't wrap try/catch for region: R(8:3|(2:41|4)|(6:6|35|7|39|14|(4:16|37|21|(5:23|28|(1:30)|31|(2:46|33)(1:34))(3:24|25|45))(3:17|18|44))(3:8|9|43)|10|13|39|14|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0099, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x009a, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.sw.t.com.MemoryHelper", "getOtherMemoryItem", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0085 A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:14:0x0064, B:16:0x0085, B:17:0x0093, B:18:0x0098), top: B:39:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0093 A[Catch: all -> 0x0099, TryCatch #2 {all -> 0x0099, blocks: (B:14:0x0064, B:16:0x0085, B:17:0x0093, B:18:0x0098), top: B:39:0x0064 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1990907kG LIZJ() {
        /*
            Method dump skipped, instructions count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1260030imk.LIZJ():X.07kG");
    }

    public static C1990907kG LIZ() {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        Long longOrNull;
        Long longOrNull2;
        Long longOrNull3;
        Long longOrNull4;
        Long longOrNull5;
        Long longOrNull6;
        C1990907kG c1990907kG = new C1990907kG(new ArrayList());
        Debug.MemoryInfo memoryInfo = LIZ;
        Debug.getMemoryInfo(memoryInfo);
        Map<String, String> memoryStats = memoryInfo.getMemoryStats();
        C1260040iml c1260040iml = new C1260040iml("", -1L, -1L);
        c1260040iml.LIZJ("java-heap");
        String str = memoryStats.get(Intrinsics.stringPlus("summary.", c1260040iml.LIZ()));
        long jLongValue6 = -1;
        if (str != null && (longOrNull6 = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull6.longValue();
        } else {
            jLongValue = -1;
        }
        c1260040iml.LIZLLL(jLongValue);
        c1260040iml.LJ(LIZIZ(memoryInfo, "getSummaryJavaHeapRss"));
        c1990907kG.LIZ().add(c1260040iml);
        C1260040iml c1260040iml2 = new C1260040iml("", -1L, -1L);
        c1260040iml2.LIZJ("native-heap");
        String str2 = memoryStats.get(Intrinsics.stringPlus("summary.", c1260040iml2.LIZ()));
        if (str2 != null && (longOrNull5 = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
            jLongValue2 = longOrNull5.longValue();
        } else {
            jLongValue2 = -1;
        }
        c1260040iml2.LIZLLL(jLongValue2);
        c1260040iml2.LJ(LIZIZ(memoryInfo, "getSummaryNativeHeapRss"));
        c1990907kG.LIZ().add(c1260040iml2);
        C1260040iml c1260040iml3 = new C1260040iml("", -1L, -1L);
        c1260040iml3.LIZJ("code");
        String str3 = memoryStats.get(Intrinsics.stringPlus("summary.", c1260040iml3.LIZ()));
        if (str3 != null && (longOrNull4 = StringsKt__StringNumberConversionsKt.toLongOrNull(str3)) != null) {
            jLongValue3 = longOrNull4.longValue();
        } else {
            jLongValue3 = -1;
        }
        c1260040iml3.LIZLLL(jLongValue3);
        c1260040iml3.LJ(LIZIZ(memoryInfo, "getSummaryCodeRss"));
        c1990907kG.LIZ().add(c1260040iml3);
        C1260040iml c1260040iml4 = new C1260040iml("", -1L, -1L);
        c1260040iml4.LIZJ("graphics");
        String str4 = memoryStats.get(Intrinsics.stringPlus("summary.", c1260040iml4.LIZ()));
        if (str4 != null && (longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(str4)) != null) {
            jLongValue4 = longOrNull3.longValue();
        } else {
            jLongValue4 = -1;
        }
        c1260040iml4.LIZLLL(jLongValue4);
        c1260040iml4.LJ(LIZIZ(memoryInfo, "getSummaryGraphicsRss"));
        c1990907kG.LIZ().add(c1260040iml4);
        C1260040iml c1260040iml5 = new C1260040iml("", -1L, -1L);
        c1260040iml5.LIZJ("private-other");
        String str5 = memoryStats.get(Intrinsics.stringPlus("summary.", c1260040iml5.LIZ()));
        if (str5 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str5)) != null) {
            jLongValue5 = longOrNull2.longValue();
        } else {
            jLongValue5 = -1;
        }
        c1260040iml5.LIZLLL(jLongValue5);
        c1260040iml5.LJ(-1L);
        c1990907kG.LIZ().add(c1260040iml5);
        C1260040iml c1260040iml6 = new C1260040iml("", -1L, -1L);
        c1260040iml6.LIZJ("total");
        String str6 = memoryStats.get(O.C("summary.", c1260040iml6.LIZ(), "-pss"));
        if (str6 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str6)) != null) {
            jLongValue6 = longOrNull.longValue();
        }
        c1260040iml6.LIZLLL(jLongValue6);
        c1260040iml6.LJ(LIZIZ(memoryInfo, "getTotalRss"));
        c1990907kG.LIZ().add(c1260040iml6);
        return c1990907kG;
    }

    public static long LIZIZ(Debug.MemoryInfo memoryInfo, String str) {
        try {
            Method declaredMethod = memoryInfo.getClass().getDeclaredMethod(str, new Class[0]);
            declaredMethod.setAccessible(true);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, memoryInfo, new Object[0]) != null) {
                return ((Integer) r0).intValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sw.t.com.MemoryHelper", "glonva", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return -1L;
        }
    }
}
