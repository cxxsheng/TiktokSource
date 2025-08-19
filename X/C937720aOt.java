package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0aOt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937720aOt {
    public static double LIZIZ(double d, String str) {
        try {
            return Double.parseDouble(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.v2.h.ConvertHelper", "safeConvertDouble", "java/lang/Exception", ProfileManager.VERSION);
            C937090aNs.LIZ("ConvertHelper", e);
            return d;
        }
    }

    public static float LIZJ(float f, String str) {
        try {
            return Float.parseFloat(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.set.v2.h.ConvertHelper", "safeConvertFloat", "java/lang/Exception", ProfileManager.VERSION);
            C937090aNs.LIZ("ConvertHelper", e);
            return f;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.Object r4, boolean r5) {
        /*
            if (r4 == 0) goto L6a
            boolean r0 = r4 instanceof java.lang.Boolean
            if (r0 == 0) goto L10
            r0 = r4
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L9:
            if (r0 == 0) goto L2d
            boolean r0 = r0.booleanValue()
            return r0
        L10:
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L2d
            r1 = r4
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r0 = "true"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L22
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            goto L9
        L22:
            java.lang.String r0 = "false"
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 == 0) goto L2d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            goto L9
        L2d:
            boolean r0 = r4 instanceof java.lang.Integer
            if (r0 == 0) goto L3d
            java.lang.Integer r4 = (java.lang.Integer) r4
        L33:
            if (r4 == 0) goto L6a
            int r0 = r4.intValue()
            if (r0 == 0) goto L5c
            r0 = 1
            return r0
        L3d:
            boolean r0 = r4 instanceof java.lang.Number
            if (r0 == 0) goto L4c
            java.lang.Number r4 = (java.lang.Number) r4
            int r0 = r4.intValue()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            goto L33
        L4c:
            boolean r0 = r4 instanceof java.lang.String
            if (r0 == 0) goto L6a
            java.lang.String r4 = (java.lang.String) r4     // Catch: java.lang.NumberFormatException -> L5e
            double r1 = java.lang.Double.parseDouble(r4)     // Catch: java.lang.NumberFormatException -> L5e
            int r0 = (int) r1     // Catch: java.lang.NumberFormatException -> L5e
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.NumberFormatException -> L5e
            goto L33
        L5c:
            r0 = 0
            return r0
        L5e:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.co.set.v2.h.ConvertHelper"
            java.lang.String r2 = "tint20"
            java.lang.String r1 = "java/lang/NumberFormatException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L6a:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C937720aOt.LIZ(java.lang.Object, boolean):boolean");
    }
}
