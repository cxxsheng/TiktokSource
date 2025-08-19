package X;

import com.bytedance.apm.entity.TraceTimeEntity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0jSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286050jSi {
    public static volatile boolean LJFF = true;
    public long LIZ;
    public long LIZIZ;
    public final ConcurrentHashMap<String, TraceTimeEntity> LIZJ = new ConcurrentHashMap<>(4);
    public final String LIZLLL;
    public final String LJ;

    public final boolean LIZJ() {
        return "start_trace".equals(this.LIZLLL);
    }

    public C1286050jSi(String str, String str2) {
        if (!"start_trace".equals(str) && !"page_load_trace".equals(str)) {
            throw new IllegalStateException("Please add TraceServiceName support on TraceState#reportAsync");
        }
        this.LIZLLL = str;
        this.LJ = str2;
    }

    public final void LIZLLL(String str, String str2) {
        ConcurrentHashMap<String, TraceTimeEntity> concurrentHashMap = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("#");
        sb.append(str2);
        if (concurrentHashMap.get(StringBuilderCache.release(sb)) == null) {
            TraceTimeEntity traceTimeEntity = new TraceTimeEntity(System.currentTimeMillis());
            ConcurrentHashMap<String, TraceTimeEntity> concurrentHashMap2 = this.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("#");
            sb2.append(str2);
            concurrentHashMap2.put(StringBuilderCache.release(sb2), traceTimeEntity);
        }
    }

    public final void LIZ(String str, String str2) {
        ConcurrentHashMap<String, TraceTimeEntity> concurrentHashMap = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("#");
        sb.append(str2);
        TraceTimeEntity traceTimeEntity = concurrentHashMap.get(StringBuilderCache.release(sb));
        if (traceTimeEntity == null) {
            return;
        }
        traceTimeEntity.appendEndTimeAndThread(System.currentTimeMillis(), ThreadMethodProxy.currentThread().getName());
        ConcurrentHashMap<String, TraceTimeEntity> concurrentHashMap2 = this.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("#");
        sb2.append(str2);
        concurrentHashMap2.put(StringBuilderCache.release(sb2), traceTimeEntity);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:138|17|(2:154|18)|(4:148|19|(4:21|(6:150|23|142|24|171|170)(4:169|25|(3:161|27|177)(3:160|28|(3:164|30|176)(3:162|31|(3:165|33|175)(3:163|34|(3:167|36|174)(3:166|37|(5:168|39|140|40|173)(1:172)))))|170)|136|52)(0)|132)|53|(2:130|54)|(2:156|59)|128|62) */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01a5, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.apm.lau.LaunchPerfDataFetcher", "getLaunchTraceData", r5, com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026f  */
    /* JADX WARN: Removed duplicated region for block: B:178:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01f7  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v22 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v24 */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v5, types: [long[]] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final int r17, long r18, final java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1286050jSi.LIZIZ(int, long, java.lang.String):void");
    }
}
