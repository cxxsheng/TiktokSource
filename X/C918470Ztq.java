package X;

/* renamed from: X.0Ztq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C918470Ztq {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(long r12) {
        /*
            java.util.Date r3 = new java.util.Date
            r3.<init>(r12)
            java.util.Date r13 = new java.util.Date
            r13.<init>()
            long r4 = r13.getTime()
            long r0 = r3.getTime()
            long r4 = r4 - r0
            r0 = 3600000(0x36ee80, float:5.044674E-39)
            long r0 = (long) r0
            long r4 = r4 / r0
            long r6 = r13.getTime()
            long r0 = r3.getTime()
            long r6 = r6 - r0
            r0 = 60000(0xea60, float:8.4078E-41)
            long r0 = (long) r0
            long r6 = r6 / r0
            java.util.Calendar r12 = java.util.Calendar.getInstance()
            r12.setTime(r3)
            r2 = 5
            int r11 = r12.get(r2)
            r1 = 2
            int r0 = r12.get(r1)
            r9 = 1
            int r10 = r0 + 1
            int r8 = r12.get(r9)
            r12.setTime(r13)
            int r2 = r12.get(r2)
            int r0 = r12.get(r1)
            int r1 = r0 + 1
            int r0 = r12.get(r9)
            if (r8 != r0) goto L5f
            r8 = 1
            if (r10 != r1) goto L60
            if (r11 != r2) goto L60
        L56:
            r1 = 1
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 >= 0) goto L62
            java.lang.String r0 = "刚刚"
            return r0
        L5f:
            r8 = 0
        L60:
            r9 = 0
            goto L56
        L62:
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L77
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.String r0 = "分钟前"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L77:
            if (r9 == 0) goto La0
            r1 = 5
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 > 0) goto L90
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            java.lang.String r0 = "小时前"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L90:
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.lang.String r1 = "HH:mm"
            java.util.Locale r0 = java.util.Locale.getDefault()
            r2.<init>(r1, r0)
            java.lang.String r0 = r2.format(r3)
            return r0
        La0:
            if (r8 == 0) goto Lb2
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.lang.String r1 = "M月d日"
            java.util.Locale r0 = java.util.Locale.getDefault()
            r2.<init>(r1, r0)
            java.lang.String r0 = r2.format(r3)
            return r0
        Lb2:
            java.text.SimpleDateFormat r2 = new java.text.SimpleDateFormat
            java.lang.String r1 = "yyyy-MM-dd"
            java.util.Locale r0 = java.util.Locale.getDefault()
            r2.<init>(r1, r0)
            java.lang.String r0 = r2.format(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C918470Ztq.LIZ(long):java.lang.String");
    }
}
