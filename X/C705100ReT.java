package X;

import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("enable_default_open_hd_video_switch")
/* renamed from: X.0ReT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705100ReT {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0051  */
    /* JADX WARN: Type inference failed for: r0v16, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            com.ss.aweme.paas.CallScope r8 = new com.ss.aweme.paas.CallScope
            r8.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r8.getHasMatched()
            if (r0 != 0) goto L74
            com.ss.aweme.paas.CallResult r6 = r8.getCallResult()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.VideoQualitySetting.LIZ
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r7 = "enable_default_open_hd_video_switch"
            r0 = 0
            boolean r0 = r1.getBooleanValue(r7, r0)
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r0)
            com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy r0 = com.ss.android.ugc.aweme.property.VideoQualitySetting.LIZ()
            if (r0 == 0) goto L81
            boolean r0 = r0.enableDefaultOpenHdVideo()
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)
            if (r4 == 0) goto L82
            r3 = r4
        L34:
            X.0GHI r2 = X.C0GHI.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "\n key: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " \n libraValue: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " \n byteBenchValue: "
            r1.append(r0)
            if (r4 != 0) goto L53
            java.lang.String r4 = "null"
        L53:
            r1.append(r4)
            java.lang.String r0 = " \n FinalValue: "
            r1.append(r0)
            r1.append(r3)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            boolean r0 = r3.booleanValue()
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r6.value = r0
        L74:
            com.ss.aweme.paas.CallResult r0 = r8.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            return r0
        L81:
            r4 = 0
        L82:
            r3 = r5
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C705100ReT.LIZ():boolean");
    }
}
