package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxConvertUtils;
import com.google.gson.Gson;
import com.lynx.react.bridge.JavaOnlyMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ian, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252620ian {
    public final C1518800pW7 LIZ;
    public final String LIZIZ;
    public final C1251420iYr LIZJ;

    public C1252620ian(C1518800pW7 airSolutionContext) {
        Intrinsics.checkNotNullParameter(airSolutionContext, "airSolutionContext");
        this.LIZ = airSolutionContext;
        this.LIZIZ = "AirSolution_ParamExecutor";
        this.LIZJ = new C1251420iYr();
    }

    public final JavaOnlyMap LIZJ(Map<String, ? extends Object> fields, Map<String, ? extends Object> map) {
        Map<String, ? extends Object> map2;
        Intrinsics.checkNotNullParameter(fields, "fields");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : fields.entrySet()) {
            Object value = entry.getValue();
            if ((value instanceof Map) && (map2 = (Map) value) != null) {
                if (map2.containsKey("$t")) {
                    linkedHashMap.put(entry.getKey(), LIZ(new C1252630iao(map2), map2, map));
                } else {
                    linkedHashMap.put(entry.getKey(), LIZJ(map2, map));
                }
                if (Unit.INSTANCE == null) {
                }
            }
            linkedHashMap.put(entry.getKey(), entry.getValue());
        }
        return LynxConvertUtils.LJI(0, linkedHashMap);
    }

    public final Object LIZIZ(String optionStr, Map<String, ? extends Object> map) {
        Object objCreateFailure;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(optionStr, "optionStr");
        try {
            Gson gson = C0N5Q.LIZ;
            objCreateFailure = (C319520CXr) C0N5Q.LIZ(optionStr, C319520CXr.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.sol3.car.exe4.par18", "hop", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            String str = this.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("optionStr parse failed: optionStr: ");
            sb.append(optionStr);
            hybridLogger.e(str, StringBuilderCache.release(sb), null, null);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        C319520CXr c319520CXr = (C319520CXr) objCreateFailure;
        if (c319520CXr == null) {
            return new Object();
        }
        if (c319520CXr.LIZJ() == null) {
            return new Object();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : c319520CXr.LIZJ()) {
            if (obj instanceof Map) {
                Map<String, ? extends Object> map2 = (Map) obj;
                if (map2 != null) {
                    arrayList.add(LIZ(new C1252630iao(map2), map2, map));
                }
            } else {
                arrayList.add(obj);
            }
        }
        C319520CXr c319520CXrLIZ = C319520CXr.LIZ(c319520CXr, arrayList);
        try {
            this.LIZJ.getClass();
            objCreateFailure2 = C1251420iYr.LIZ(c319520CXrLIZ);
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            String str2 = this.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("CalcExecutor calc result: finalOption: ");
            sb2.append(c319520CXrLIZ);
            sb2.append(", result: ");
            sb2.append(objCreateFailure2);
            hybridLogger2.i(str2, StringBuilderCache.release(sb2), null, null);
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ann1.sol3.car.exe4.par18", "hop", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
            HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
            String str3 = this.LIZIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("CalcExecutor calc failure... option is ");
            sb3.append(c319520CXrLIZ);
            hybridLogger3.e(str3, StringBuilderCache.release(sb3), null, null);
        }
        if (Result.m1872isFailureimpl(objCreateFailure2)) {
            return null;
        }
        return objCreateFailure2;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e3 A[PHI: r0
      0x00e3: PHI (r0v17 java.lang.Object) = (r0v14 java.lang.Object), (r0v24 java.lang.Object), (r0v30 java.lang.Object) binds: [B:51:0x00c1, B:41:0x0095, B:33:0x007b] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1252630iao r10, java.util.Map<java.lang.String, ? extends java.lang.Object> r11, java.util.Map<java.lang.String, ? extends java.lang.Object> r12) {
        /*
            r9 = this;
            java.lang.String r4 = "substring(...)"
            r8 = 7
            r7 = 2
            r6 = 0
            r5 = 0
            if (r12 == 0) goto L2f
            java.lang.String r1 = r10.LIZJ
            if (r1 == 0) goto L20
            java.lang.String r0 = "$.this"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r6, r7, r5)
            if (r0 == 0) goto L20
            java.lang.String r0 = r1.substring(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.lang.Object r0 = X.C02R9.LIZ(r12, r0)
            return r0
        L20:
            java.lang.String r1 = r10.LIZIZ
            if (r1 == 0) goto L2f
            boolean r0 = r12.containsKey(r1)
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r12.get(r1)
            return r0
        L2f:
            java.lang.Object r2 = r10.LIZLLL
            boolean r0 = r2 instanceof java.util.Map
            if (r0 == 0) goto L4b
            if (r2 == 0) goto L4b
            java.lang.String r1 = "d"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r2)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            com.lynx.react.bridge.JavaOnlyMap r0 = r9.LIZJ(r0, r12)
            java.lang.Object r2 = r0.get(r1)
            if (r2 != 0) goto L4d
        L4b:
            java.lang.Object r2 = r10.LIZLLL
        L4d:
            java.lang.String r1 = r10.LIZ
            if (r1 == 0) goto Le4
            int r3 = r1.hashCode()
            r0 = 109(0x6d, float:1.53E-43)
            if (r3 == r0) goto L98
            r0 = 112(0x70, float:1.57E-43)
            if (r3 == r0) goto L7e
            r0 = 3553(0xde1, float:4.979E-42)
            if (r3 != r0) goto Le4
            java.lang.String r0 = "op"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le4
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>(r11)
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            java.lang.String r0 = "JSONObject(mapParam).toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r0 = r9.LIZIZ(r1, r12)
            if (r0 != 0) goto Le3
            return r2
        L7e:
            java.lang.String r0 = "p"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le4
            java.lang.String r1 = r10.LIZIZ
            if (r1 != 0) goto L8b
            return r5
        L8b:
            X.0pW7 r0 = r9.LIZ
            X.0iap r0 = r0.LIZJ
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r0.LIZJ
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto Le3
            return r2
        L98:
            java.lang.String r0 = "m"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Le4
            java.lang.String r1 = r10.LIZJ
            if (r1 != 0) goto La5
            return r5
        La5:
            X.0pW7 r0 = r9.LIZ
            X.0iap r3 = r0.LIZJ
            r3.getClass()
            java.lang.String r0 = "$.data"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r6, r7, r5)
            if (r0 == 0) goto Lc4
            java.lang.String r1 = r1.substring(r8)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3.LIZ
            java.lang.Object r0 = X.C02R9.LIZ(r0, r1)
        Lc1:
            if (r0 != 0) goto Le3
            return r2
        Lc4:
            java.lang.String r0 = "$.globalProps"
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r1, r0, r6, r7, r5)
            if (r0 == 0) goto Ldc
            r0 = 14
            java.lang.String r1 = r1.substring(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r3.LIZIZ
            java.lang.Object r0 = X.C02R9.LIZ(r0, r1)
            goto Lc1
        Ldc:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r3.LIZJ
            java.lang.Object r0 = X.C02R9.LIZ(r0, r1)
            goto Lc1
        Le3:
            return r0
        Le4:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1252620ian.LIZ(X.0iao, java.util.Map, java.util.Map):java.lang.Object");
    }
}
