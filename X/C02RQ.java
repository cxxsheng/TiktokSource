package X;

import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02RQ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02RQ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:29:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static long LIZIZ(java.lang.String r7) throws java.lang.NumberFormatException {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            r5 = -1
            if (r0 == 0) goto L9
            return r5
        L9:
            r4 = 0
            r3 = 0
            if (r7 == 0) goto L97
            kotlin.text.Regex r1 = new kotlin.text.Regex
            java.lang.String r0 = ":"
            r1.<init>(r0)
            java.util.List r2 = r1.split(r7, r3)
            if (r2 == 0) goto L97
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L92
            int r0 = r2.size()
            java.util.ListIterator r1 = r2.listIterator(r0)
        L28:
            boolean r0 = r1.hasPrevious()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r1.previous()
            java.lang.String r0 = (java.lang.String) r0
            int r0 = r0.length()
            if (r0 == 0) goto L28
            int r0 = r1.nextIndex()
            int r0 = r0 + 1
            java.util.List r1 = kotlin.collections.CollectionsKt.take(r2, r0)
        L44:
            if (r1 == 0) goto L97
            java.lang.String[] r0 = new java.lang.String[r3]
            java.lang.Object[] r2 = r1.toArray(r0)
            java.lang.String[] r2 = (java.lang.String[]) r2
            if (r2 == 0) goto L97
            int r1 = r2.length
            r0 = 4
            if (r1 != r0) goto L97
            r0 = 2
            r0 = r2[r0]
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            r0 = 3
            r0 = r2[r0]
            java.lang.Long r2 = java.lang.Long.valueOf(r0)
            X.0xTV r0 = com.bytedance.android.xr.business.user.XrUserManager.LIZ()
            if (r0 == 0) goto L76
            java.lang.String r0 = r0.LJI()
            if (r0 == 0) goto L76
            long r0 = java.lang.Long.parseLong(r0)
            java.lang.Long r4 = java.lang.Long.valueOf(r0)
        L76:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
            if (r0 == 0) goto L84
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            long r5 = r2.longValue()
        L83:
            return r5
        L84:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r2)
            if (r0 == 0) goto L83
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            long r5 = r3.longValue()
            return r5
        L92:
            java.util.List r1 = kotlin.collections.CollectionsKt.emptyList()
            goto L44
        L97:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02RQ.LIZIZ(java.lang.String):long");
    }

    public static String LIZ(long j, long j2) {
        int i;
        boolean zContains = C02D0.LIZ.contains(Long.valueOf(j));
        StringBuilder sb = new StringBuilder();
        if (zContains) {
            i = 99;
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append(":1:");
        if (j2 < j) {
            sb.append(j2);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(j);
        } else {
            sb.append(j);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(j2);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
