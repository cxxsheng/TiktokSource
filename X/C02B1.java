package X;

import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02B1, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02B1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZIZ(Object obj) {
        if (obj instanceof List) {
            return ((List) obj).size();
        }
        if (obj instanceof Object[]) {
            return ((Object[]) obj).length;
        }
        if (obj instanceof Map) {
            return ((Map) obj).size();
        }
        if (obj instanceof String) {
            return ((String) obj).length();
        }
        return 0;
    }

    @JvmStatic
    public static final boolean LIZJ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if (obj instanceof String) {
            if (((String) obj).length() <= 0) {
                return false;
            }
            return true;
        }
        if (obj instanceof Number) {
            double dDoubleValue = ((Number) obj).doubleValue();
            if (dDoubleValue == 0.0d || Double.isNaN(dDoubleValue)) {
                return false;
            }
            return true;
        }
        if (obj instanceof Map) {
            if (((Map) obj).size() <= 0) {
                return false;
            }
            return true;
        }
        if (obj instanceof List) {
            if (((List) obj).size() <= 0) {
                return false;
            }
            return true;
        }
        if ((obj instanceof Object[]) && ((Object[]) obj).length <= 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0086  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float LIZ(java.lang.String r11, java.lang.String r12, java.lang.String r13) throws java.lang.NumberFormatException {
        /*
            r0 = 0
            java.lang.String r1 = "-"
            r8 = 0
            r5 = 2
            r6 = r11
            boolean r0 = kotlin.text.StringsKt.contains$default(r6, r1, r8, r5, r0)
            r3 = 44
            if (r0 == 0) goto La6
            java.lang.String[] r7 = new java.lang.String[]{r1}
            r10 = 6
            r11 = 0
            r9 = r8
            java.util.List r0 = kotlin.text.StringsKt.split$default(r6, r7, r8, r9, r10, r11)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r4 = r0.iterator()
        L22:
            boolean r0 = r4.hasNext()
            r2 = 1
            if (r0 == 0) goto L3b
            java.lang.Object r1 = r4.next()
            r0 = r1
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            r2 = r2 ^ r0
            if (r2 == 0) goto L22
            r6.add(r1)
            goto L22
        L3b:
            int r0 = r6.size()
            if (r0 != r5) goto L89
            java.lang.Object r0 = r6.get(r8)
            java.lang.String r0 = (java.lang.String) r0
            float r3 = java.lang.Float.parseFloat(r0)
            java.lang.Object r2 = r6.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            int r1 = r2.hashCode()
            r0 = -1378088671(0xffffffffaddc0921, float:-2.5015158E-11)
            if (r1 == r0) goto L7b
            r0 = 3633(0xe31, float:5.091E-42)
            if (r1 == r0) goto L6f
            r0 = 92909918(0x589b15e, float:1.2948572E-35)
            if (r1 != r0) goto L86
            java.lang.String r0 = "alpha"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L86
            r0 = -1090519040(0xffffffffbf000000, float:-0.5)
        L6d:
            float r3 = r3 + r0
            return r3
        L6f:
            java.lang.String r0 = "rc"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L86
            r0 = -1098907648(0xffffffffbe800000, float:-0.25)
            goto L6d
        L7b:
            java.lang.String r0 = "bugfix"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L86
            r0 = 1048576000(0x3e800000, float:0.25)
            goto L6d
        L86:
            r0 = -1086324736(0xffffffffbf400000, float:-0.75)
            goto L6d
        L89:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "the version format is illegal,params:"
            r1.append(r0)
            r1.append(r12)
            r1.append(r3)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        La6:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "params is string but don't  include '-',params:"
            r1.append(r0)
            r1.append(r12)
            r1.append(r3)
            r1.append(r13)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02B1.LIZ(java.lang.String, java.lang.String, java.lang.String):float");
    }
}
