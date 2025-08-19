package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147P, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147P implements AnonymousClass1475 {
    public static LruCache<String, Long> a;
    public static long b;
    public static boolean c;
    public static long d;
    public static long e;
    public static long f;
    public static long g;
    public static long h;

    public static void LIZLLL(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        LIZ("FeedShare_Operate", info);
    }

    public static void LIZJ(Object obj, String str) {
        if (obj != null) {
            LIZIZ(obj.getClass().getSimpleName(), str, "");
        }
    }

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(' ');
        sb.append(msg);
        CrashlyticsWrapper.logExcludePoorDevice(4, "FeedShare", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(java.lang.String r7, java.lang.String r8, java.lang.String r9) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            android.util.LruCache<java.lang.String, java.lang.Long> r0 = X.C147P.a
            if (r0 != 0) goto L10
            android.util.LruCache r1 = new android.util.LruCache
            r0 = 20
            r1.<init>(r0)
            X.C147P.a = r1
        L10:
            android.util.LruCache<java.lang.String, java.lang.Long> r1 = X.C147P.a
            if (r1 == 0) goto L3b
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r0.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.Object r0 = r1.get(r0)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto L3b
            long r0 = r0.longValue()
        L2e:
            long r5 = android.os.SystemClock.elapsedRealtime()
            long r3 = r5 - r0
            r1 = 11000(0x2af8, double:5.4347E-320)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L3e
            return
        L3b:
            r0 = 0
            goto L2e
        L3e:
            android.util.LruCache<java.lang.String, java.lang.Long> r2 = X.C147P.a
            if (r2 == 0) goto L57
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r7)
            r0.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r5)
            r2.put(r1, r0)
        L57:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r7)
            r0 = 32
            r1.append(r0)
            r1.append(r8)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = java.lang.String.valueOf(r9)
            LIZ(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C147P.LIZIZ(java.lang.String, java.lang.String, java.lang.String):void");
    }
}
