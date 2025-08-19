package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.business.keepalive.AppKeepAliveConfig;
import kotlin.Result;
import kotlin.ResultKt;

@SettingsKey("forbidden_keep_alive")
/* renamed from: X.02HZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HZ {

    @Group(isDefault = true)
    public static final AppKeepAliveConfig LIZ;
    public static final boolean LIZIZ;

    public static AppKeepAliveConfig LIZ() {
        AppKeepAliveConfig appKeepAliveConfig;
        try {
            appKeepAliveConfig = (AppKeepAliveConfig) SettingsManager.getInstance().getValueSafely("forbidden_keep_alive", AppKeepAliveConfig.class, LIZ);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com6.bu.kee.for41", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (appKeepAliveConfig != null) {
            return appKeepAliveConfig;
        }
        Result.m1866constructorimpl(null);
        return LIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0082  */
    static {
        /*
            X.02HZ r0 = new X.02HZ
            java.lang.String r0 = "forbidden_keep_alive"
            com.bytedance.keva.Keva r3 = com.bytedance.keva.Keva.getRepo(r0)
            com.ss.android.ugc.aweme.compliance.business.keepalive.AppKeepAliveConfig r5 = new com.ss.android.ugc.aweme.compliance.business.keepalive.AppKeepAliveConfig
            r6 = 0
            r12 = 0
            r14 = 255(0xff, float:3.57E-43)
            r7 = r6
            r8 = r6
            r9 = r6
            r10 = r6
            r11 = r6
            r13 = r12
            r15 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            X.C02HZ.LIZ = r5
            boolean r0 = X.C337401Cn.LIZ()
            java.lang.String r4 = "is_google_brand"
            if (r0 == 0) goto L2f
            boolean r0 = r3.contains(r4)
            if (r0 == 0) goto L2f
            boolean r6 = r3.getBoolean(r4, r6)
        L2c:
            X.C02HZ.LIZIZ = r6
            return
        L2f:
            java.lang.String r1 = "google"
            java.lang.String r0 = "android"
            java.lang.String[] r0 = new java.lang.String[]{r1, r0}
            java.util.List r5 = kotlin.collections.CollectionsKt.mutableListOf(r0)
            java.lang.String r2 = android.os.Build.BRAND
            if (r2 == 0) goto L80
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r2.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L50:
            boolean r0 = kotlin.collections.CollectionsKt.contains(r5, r1)
            if (r0 != 0) goto L82
            java.lang.String r2 = android.os.Build.MANUFACTURER
            java.lang.String r0 = "MANUFACTURER"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r0 = "getDefault(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r1 = r2.toUpperCase(r1)
            java.lang.String r0 = "toUpperCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r5.contains(r1)
            if (r0 != 0) goto L82
            boolean r0 = X.C337401Cn.LIZ()
            if (r0 == 0) goto L2c
            r3.storeBoolean(r4, r6)
            goto L2c
        L80:
            r1 = 0
            goto L50
        L82:
            boolean r0 = X.C337401Cn.LIZ()
            r6 = 1
            if (r0 == 0) goto L2c
            r3.storeBoolean(r4, r6)
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C02HZ.<clinit>():void");
    }
}
