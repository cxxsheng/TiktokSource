package X;

/* renamed from: X.14AS, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14AS {
    /* JADX WARN: Removed duplicated region for block: B:26:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b7 A[PHI: r4
      0x00b7: PHI (r4v1 int) = (r4v0 int), (r4v4 int) binds: [B:27:0x00b4, B:14:0x004b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final float LIZ(float r12, boolean r13) {
        /*
            if (r13 == 0) goto Ld5
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r1 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            X.14AQ r0 = r1.getVideoBrightConfig()
            boolean r0 = r0.LJJIFFI()
            if (r0 == 0) goto Ld5
            X.14AQ r0 = r1.getVideoBrightConfig()
            float r11 = r0.LIZJ()
        L16:
            double r3 = (double) r11
            r9 = 4607407598781385933(0x3ff0cccccccccccd, double:1.05)
            double r1 = r9 / r3
            r7 = 4587366580439587226(0x3fa999999999999a, double:0.05)
            double r1 = r1 - r7
            double r5 = (double) r12
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            r2 = 0
            if (r0 >= 0) goto Lc2
            r5 = 0
        L2b:
            if (r13 == 0) goto Laa
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r1 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            X.14AQ r0 = r1.getVideoBrightConfig()
            boolean r0 = r0.LJJIFFI()
            if (r0 == 0) goto Laa
            X.14AQ r0 = r1.getVideoBrightConfig()
            int r4 = r0.LIZ()
        L41:
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r1 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            X.14AQ r0 = r1.getVideoBrightConfig()
            boolean r0 = r0.LJJIFFI()
            if (r0 == 0) goto Lb7
            X.14AQ r0 = r1.getVideoBrightConfig()
            float r3 = r0.LIZIZ()
        L55:
            r0 = 2
            if (r4 != r0) goto L65
            int r1 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            r0 = 1
            if (r1 == 0) goto L60
            float r2 = (float) r0
            float r3 = r3 / r12
            float r2 = r2 - r3
        L60:
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L65
            r5 = r2
        L65:
            bytekn.foundation.logger.Log r4 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "after targetBrightness,alpha = "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "VideoMaskChecker"
            r4.d(r3, r0)
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r2 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            X.14AQ r0 = r2.getVideoBrightConfig()
            float r0 = r0.LJIILJJIL()
            float r1 = java.lang.Math.min(r5, r0)
            X.14AQ r0 = r2.getVideoBrightConfig()
            float r0 = r0.LJIIZILJ()
            float r2 = java.lang.Math.max(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "after limit,final alpha = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r4.d(r3, r0)
            return r2
        Laa:
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            X.14AQ r0 = r0.getVideoBrightConfig()
            int r4 = r0.LJIJJ()
            if (r13 == 0) goto Lb7
            goto L41
        Lb7:
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            X.14AQ r0 = r0.getVideoBrightConfig()
            float r3 = r0.LJIL()
            goto L55
        Lc2:
            double r5 = r5 + r7
            double r3 = r3 * r5
            double r3 = r3 - r9
            float r11 = r11 * r12
            double r0 = (double) r11
            double r3 = r3 / r0
            float r0 = (float) r3
            float r1 = java.lang.Math.max(r2, r0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r5 = java.lang.Math.min(r0, r1)
            goto L2b
        Ld5:
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            X.14AQ r0 = r0.getVideoBrightConfig()
            float r11 = r0.LJJ()
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14AS.LIZ(float, boolean):float");
    }
}
