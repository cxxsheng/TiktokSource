package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0dQy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054330dQy {
    public static final /* synthetic */ int LIZIZ = 0;
    public final Map<String, C1054350dR0> LIZ = new LinkedHashMap();

    public static String LIZ(String str, String str2) {
        String strRelease;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        if (str2 != null && StringExtKt.isNotNullOrEmpty(str2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(':');
            sb2.append(str2);
            strRelease = StringBuilderCache.release(sb2);
        } else {
            strRelease = "";
        }
        sb.append(strRelease);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r7, java.lang.String r8, boolean r9) {
        /*
            r6 = this;
            r5 = 1
            if (r7 == 0) goto L7d
            int r0 = r7.length()
            if (r0 == 0) goto L7d
            java.lang.String r4 = LIZ(r7, r8)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setPasteBehavior(before): "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", "
            r1.append(r0)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "ffxxxx"
            com.bytedance.android.ug.Log.i(r3, r0)
            java.util.Map<java.lang.String, X.0dR0> r0 = r6.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r2 = r0.get(r4)
            X.0dR0 r2 = (X.C1054350dR0) r2
            if (r2 != 0) goto L5f
            if (r9 == 0) goto L74
            java.util.Map<java.lang.String, X.0dR0> r2 = r6.LIZ
            X.0dR0 r1 = new X.0dR0
            r0 = 6
            r1.<init>(r5, r0)
            r2.put(r4, r1)
        L43:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setPasteBehavior(after): "
            r1.append(r0)
            java.util.Map<java.lang.String, X.0dR0> r0 = r6.LIZ
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r4)
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.ug.Log.i(r3, r0)
            return
        L5f:
            if (r9 == 0) goto L7a
            if (r2 == 0) goto L43
            java.lang.Boolean r1 = r2.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L7a
            r0 = 0
            r2.LIZIZ = r0
        L70:
            r2.LIZ = r9
        L72:
            if (r9 != 0) goto L43
        L74:
            java.util.Map<java.lang.String, X.0dR0> r0 = r6.LIZ
            r0.remove(r4)
            goto L43
        L7a:
            if (r2 == 0) goto L72
            goto L70
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1054330dQy.LIZIZ(java.lang.String, java.lang.String, boolean):void");
    }
}
