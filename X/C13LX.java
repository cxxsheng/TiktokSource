package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.13LX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13LX {
    public static Integer LIZ = null;
    public static Integer LIZIZ = null;
    public static C822350W7q LIZJ = null;
    public static C822350W7q LIZLLL = null;
    public static C822350W7q LJ = null;
    public static C822350W7q LJFF = null;
    public static C2076807y7 LJI = null;
    public static Boolean LJII = null;
    public static int LJIIIIZZ = -2;
    public static int LJIIIZ = -2;
    public static int LJIIJ = -2;
    public static int LJIIJJI = -2;
    public static int LJIIL = -2;
    public static int LJIILIIL = -2;
    public static int LJIILJJIL = -2;
    public static int LJIILL = -2;
    public static float LJIILLIIL = -2.0f;
    public static int LJIIZILJ = -1;
    public static int LJIJ = -1;

    public static Boolean LIZ() {
        if (LJII == null) {
            LJII = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "danmu_degrade_enable", 31744, false));
        }
        return LJII;
    }

    public static int LIZJ() {
        if (LJIIJJI == -2) {
            LJIIJJI = ABManager.getInstance().getIntValue(true, "power_save_mode_with_oem", 31744, 0);
        }
        return LJIIJJI;
    }

    public static C822350W7q LIZLLL() {
        if (LIZLLL == null) {
            if (C13LY.LJ()) {
                C13LY.LIZIZ();
                LIZLLL = C13LY.LIZIZ.get("super_power_save_degrade_config");
            } else {
                LIZLLL = (C822350W7q) ABManager.getInstance().getValueSafely(true, "super_power_mode_degrade_config", 31744, C822350W7q.class, null);
            }
        }
        return LIZLLL;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C822350W7q LIZIZ() {
        /*
            X.0W7q r0 = X.C13LX.LIZJ
            if (r0 != 0) goto La8
            boolean r0 = X.C13LY.LJ()
            if (r0 == 0) goto L5f
            X.C13LY.LIZIZ()
            java.util.HashMap<java.lang.String, X.0W7q> r1 = X.C13LY.LIZIZ
            java.lang.String r0 = "power_save_degrade_config"
            java.lang.Object r6 = r1.get(r0)
            X.0W7q r6 = (X.C822350W7q) r6
            if (r6 != 0) goto L21
            X.0W7q r6 = new X.0W7q
            r6.<init>()
            r1.put(r0, r6)
        L21:
            boolean r0 = X.C13LY.LIZJ
            if (r0 != 0) goto La6
            java.util.List<X.13LZ> r5 = r6.LIZJ
            r7 = 13
            r9 = 12
            r11 = 11
            r10 = 1
            if (r5 == 0) goto L55
            java.util.Iterator r8 = r5.iterator()
            r4 = 1
            r3 = 1
            r2 = 1
        L37:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r1 = r8.next()
            X.13LZ r1 = (X.C13LZ) r1
            if (r1 == 0) goto L37
            int r0 = r1.LIZ
            if (r0 != r11) goto L4a
            r4 = 0
        L4a:
            int r0 = r1.LIZ
            if (r0 != r9) goto L4f
            r3 = 0
        L4f:
            int r0 = r1.LIZ
            if (r0 != r7) goto L37
            r2 = 0
            goto L37
        L55:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r6.LIZJ = r5
            r3 = 1
            r2 = 1
            goto L76
        L5f:
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 1
            java.lang.String r2 = "power_mode_degrade_config"
            r3 = 31744(0x7c00, float:4.4483E-41)
            java.lang.Class<X.0W7q> r4 = X.C822350W7q.class
            r5 = 0
            java.lang.Object r0 = r0.getValueSafely(r1, r2, r3, r4, r5)
            X.0W7q r0 = (X.C822350W7q) r0
            X.C13LX.LIZJ = r0
            goto La8
        L74:
            if (r4 == 0) goto L84
        L76:
            X.13LZ r1 = new X.13LZ
            r1.<init>()
            r1.LIZ = r11
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.LIZJ = r0
            r5.add(r1)
        L84:
            if (r3 == 0) goto L94
            X.13LZ r1 = new X.13LZ
            r1.<init>()
            r1.LIZ = r9
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.LIZJ = r0
            r5.add(r1)
        L94:
            if (r2 == 0) goto La4
            X.13LZ r1 = new X.13LZ
            r1.<init>()
            r1.LIZ = r7
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.LIZJ = r0
            r5.add(r1)
        La4:
            X.C13LY.LIZJ = r10
        La6:
            X.C13LX.LIZJ = r6
        La8:
            X.0W7q r0 = X.C13LX.LIZJ
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C13LX.LIZIZ():X.0W7q");
    }
}
