package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.scene.Scene;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.1Fnz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2321961Fnz implements Interceptor {
    public final InterfaceC2321971Fo0 a;
    public boolean b;

    public abstract boolean LIZIZ();

    public abstract SsResponse<?> LJFF(Interceptor.Chain chain, String str, long j);

    public AbstractC2321961Fnz(InterfaceC2321971Fo0 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = true;
    }

    public final boolean LIZ(C2321981Fo1 data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Long l = data.LJFF;
        if (data.LIZLLL != null || data.LIZJ == null || l == null) {
            return false;
        }
        if (data.LJI >= 0) {
            if (System.currentTimeMillis() - l.longValue() >= data.LJI) {
                return false;
            }
            return true;
        }
        if (this.a.LJ() && System.currentTimeMillis() - l.longValue() >= this.a.getCacheValidTime()) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a8, code lost:
    
        r6 = "";
     */
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.retrofit2.SsResponse<?> intercept(com.bytedance.retrofit2.intercept.Interceptor.Chain r10) throws java.lang.Exception {
        /*
            r9 = this;
            if (r10 == 0) goto Le8
            long r2 = java.lang.System.currentTimeMillis()
            java.util.TreeMap r4 = new java.util.TreeMap
            r4.<init>()
            com.bytedance.retrofit2.client.Request r1 = r10.request()
            if (r1 == 0) goto L5b
            java.lang.Class<com.bytedance.retrofit2.Invocation> r0 = com.bytedance.retrofit2.Invocation.class
            java.lang.Object r0 = r1.tag(r0)
            com.bytedance.retrofit2.Invocation r0 = (com.bytedance.retrofit2.Invocation) r0
            if (r0 == 0) goto L5b
            java.util.List r0 = r0.arguments()
            if (r0 == 0) goto L5b
            java.util.Iterator r5 = r0.iterator()
        L25:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r1 = r5.next()
            boolean r0 = r1 instanceof java.util.Map
            if (r0 == 0) goto L3b
            r0 = r1
            java.util.Map r0 = (java.util.Map) r0
            if (r0 == 0) goto L3b
            r4.putAll(r0)
        L3b:
            boolean r0 = r1 instanceof X.C907903Zy
            if (r0 == 0) goto L4b
            r0 = r1
            X.03Zy r0 = (X.C907903Zy) r0
            if (r0 == 0) goto L4b
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.LIZ
            if (r0 == 0) goto L4b
            r4.putAll(r0)
        L4b:
            boolean r0 = r1 instanceof X.C1281420jLF
            if (r0 == 0) goto L25
            X.0jLF r1 = (X.C1281420jLF) r1
            if (r1 == 0) goto L25
            java.util.Map<java.lang.String, java.lang.String> r0 = r1.LIZ
            if (r0 == 0) goto L25
            r4.putAll(r0)
            goto L25
        L5b:
            com.ss.android.ugc.aweme.poi.settings.PoiSetting r0 = X.C16KL.LIZ()
            java.util.List r1 = r0.LJJJJ()
            if (r1 == 0) goto L6c
            java.util.Set r0 = r4.keySet()
            r0.removeAll(r1)
        L6c:
            X.02NN<X.1Fo1> r0 = com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager.LIZ
            java.util.Map r7 = r0.snapshot()
            java.util.Set r0 = r7.keySet()
            java.util.Iterator r8 = r0.iterator()
        L7a:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r6 = r8.next()
            java.lang.Object r5 = r7.get(r6)
            X.1Fo1 r5 = (X.C2321981Fo1) r5
            if (r5 == 0) goto L7a
            X.1Fo0 r0 = r5.LIZIZ
            X.0zWp r0 = r0.LIZIZ()
            java.lang.String r1 = r0.LIZ
            X.1Fo0 r0 = r5.LIZIZ
            X.0zWp r0 = r0.LIZIZ()
            java.util.Set<java.lang.String> r0 = r0.LIZIZ
            java.lang.String r0 = X.C1680330tie.LIZ(r1, r4, r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r6)
            if (r0 == 0) goto L7a
            if (r6 != 0) goto Laa
        La8:
            java.lang.String r6 = ""
        Laa:
            X.02NN<X.1Fo1> r0 = com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager.LIZ
            java.lang.Object r0 = r0.get(r6)
            X.1Fo1 r0 = (X.C2321981Fo1) r0
            if (r0 == 0) goto Lb8
            java.lang.String r5 = r0.LIZ
            if (r5 != 0) goto Lcc
        Lb8:
            X.1Fo0 r0 = r9.a
            X.0zWp r0 = r0.LIZIZ()
            java.lang.String r1 = r0.LIZ
            X.1Fo0 r0 = r9.a
            X.0zWp r0 = r0.LIZIZ()
            java.util.Set<java.lang.String> r0 = r0.LIZIZ
            java.lang.String r5 = X.C1680330tie.LIZ(r1, r4, r0)
        Lcc:
            java.util.Map<java.lang.String, java.lang.String> r4 = com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager.LIZIZ
            r0 = r4
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r5)
            if (r1 != 0) goto Lde
            java.lang.Object r1 = r4.put(r5, r5)
            if (r1 != 0) goto Lde
            r1 = r5
        Lde:
            monitor-enter(r1)
            com.bytedance.retrofit2.SsResponse r0 = r9.LJFF(r10, r5, r2)     // Catch: java.lang.Throwable -> Le5
            monitor-exit(r1)
            return r0
        Le5:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        Le8:
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2321961Fnz.intercept(com.bytedance.retrofit2.intercept.Interceptor$Chain):com.bytedance.retrofit2.SsResponse");
    }

    public final void LIZJ(String type, String msg) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!this.b) {
            return;
        }
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("type", type), TuplesKt.to(Scene.SCENE_SERVICE, this.a.getScene()), TuplesKt.to("preScene", this.a.LIZLLL()), TuplesKt.to("message", msg), TuplesKt.to("isPrefetch", String.valueOf(LIZIZ())));
        for (Object obj : this.a.getExtParams().keySet()) {
            if (!mapMutableMapOf.containsKey(obj)) {
                String str = this.a.getExtParams().get(obj);
                if (str == null) {
                    str = "";
                }
                mapMutableMapOf.put(obj, str);
            }
        }
        C1002310c54.LIZJ("PRE_REQUEST_EXCEPTION", mapMutableMapOf);
    }

    public final void LIZLLL(boolean z, boolean z2, long j, long j2, Long l, String str, String str2) {
        String str3;
        String str4;
        long jLongValue;
        String strLIZJ = str2;
        String strLIZLLL = str;
        if (!this.b) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("************");
        String str5 = "预";
        if (LIZIZ()) {
            str3 = "预";
        } else {
            str3 = "正式";
        }
        sb.append(str3);
        sb.append("请求耗时数据************");
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("场景: ");
        sb2.append(this.a.getScene());
        sb2.append("   ");
        if (LIZIZ()) {
            str4 = "预请求";
        } else {
            str4 = "正式请求";
        }
        sb2.append(str4);
        StringBuilderCache.release(sb2);
        Pair[] pairArr = new Pair[5];
        pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, this.a.getScene());
        if (strLIZLLL == null) {
            strLIZLLL = this.a.LIZLLL();
        }
        pairArr[1] = TuplesKt.to("preScene", strLIZLLL);
        if (strLIZJ == null) {
            strLIZJ = this.a.LIZJ();
        }
        pairArr[2] = TuplesKt.to("preMethod", strLIZJ);
        pairArr[3] = TuplesKt.to("isSuccess", String.valueOf(z));
        pairArr[4] = TuplesKt.to("isPrefetch", String.valueOf(LIZIZ()));
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (!LIZIZ()) {
            mapMutableMapOf.put("hasFocus", String.valueOf(z2));
            if (z2 && z) {
                mapMutableMapOf.put("intervalTime", String.valueOf(j2));
            }
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0L, jLongValue);
            mapMutableMapOf.put("freeTime", String.valueOf(jCoerceAtLeast));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("空闲时间: ");
            sb3.append(jCoerceAtLeast);
            StringBuilderCache.release(sb3);
        }
        if (z) {
            mapMutableMapOf.put("requestTime", String.valueOf(j));
        }
        C1002310c54.LIZJ("PRE_REQUEST_MOB", mapMutableMapOf);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("************");
        if (!LIZIZ()) {
            str5 = "正式";
        }
        sb4.append(str5);
        sb4.append("请求耗时数据************");
        StringBuilderCache.release(sb4);
    }
}
