package com.bytedance.android.annie.service.preload;

import X.C1534400pvH;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class PreLoadUtils {
    public static final PreLoadUtils LIZ = new PreLoadUtils();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(43));
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"main", "all"});

    public static void LIZIZ(String src) {
        String str;
        Intrinsics.checkNotNullParameter(src, "src");
        C1534400pvH c1534400pvH = (C1534400pvH) LIZIZ.getValue();
        synchronized (c1534400pvH) {
            if (c1534400pvH.LIZIZ.size() >= c1534400pvH.LIZ && (str = (String) CollectionsKt___CollectionsKt.firstOrNull(c1534400pvH.LIZIZ)) != null) {
                c1534400pvH.LIZIZ.remove(str);
            }
            c1534400pvH.LIZIZ.add(src);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0133 A[Catch: all -> 0x0175, TryCatch #4 {all -> 0x0175, blocks: (B:39:0x0123, B:40:0x012d, B:42:0x0133, B:44:0x014b, B:45:0x0151, B:56:0x016f, B:57:0x0172, B:23:0x00a0), top: B:79:0x00a0, inners: #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair LIZ(X.C1538380q1h r26, java.lang.String r27, java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.preload.PreLoadUtils.LIZ(X.0q1h, java.lang.String, java.lang.String):kotlin.Pair");
    }

    public static void LIZJ(final int i, final Long l, final String str, final String str2, final String str3, final String str4) {
        Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.0nCc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str5;
                C1429820nCb c1429820nCb;
                int i2 = i;
                String str6 = str;
                String str7 = str2;
                Long l2 = l;
                String str8 = str3;
                String str9 = str4;
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error_code:");
                    sb.append(i2);
                    sb.append(" error_msg ");
                    sb.append(str6);
                    sb.append(" url ");
                    sb.append(str7);
                    sb.append(" version ");
                    sb.append(l2);
                    sb.append(" monitorID ");
                    sb.append(str8);
                    C1484260ocP.LIZIZ("preload", StringBuilderCache.release(sb), false);
                    InterfaceC1458630nx4 interfaceC1458630nx4LJZ = ((InterfaceC1482660oZp) Annie.LJIIIZ(InterfaceC1482660oZp.class, "host")).LJZ();
                    JSONObject jSONObject = new JSONObject();
                    if (str7 != null) {
                        jSONObject.put("url", str7);
                    }
                    if (str8 != null) {
                        jSONObject.put("container_trace_id", str8);
                    }
                    jSONObject.put("error_code", i2);
                    jSONObject.put("error_msg", str6);
                    if (l2 != null) {
                        jSONObject.put("package_version", l2.longValue());
                    }
                    JSONObject jSONObject2 = new JSONObject();
                    AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(str9);
                    if (annieBizConfig == null || (c1429820nCb = annieBizConfig.LIZIZ) == null || (str5 = c1429820nCb.LIZ) == null) {
                        str5 = "88888";
                    }
                    jSONObject2.put("virtual_aid", str5);
                    interfaceC1458630nx4LJZ.LIZIZ(null, "ttlive_container_preload_error", str7, jSONObject, null, null, jSONObject2, 0, str8);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.se.pre1.PreLoadUtils$reportError$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        });
    }
}
