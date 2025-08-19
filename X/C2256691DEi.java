package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.main.landing.LandingStrategyType;
import com.ss.android.ugc.aweme.main.landing.SplashAdAvoidType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2256691DEi implements C1BSF {
    public C1DEU LIZ;
    public String LIZIZ = "";

    @Override // X.C1BSF
    public final SplashAdAvoidType LIZIZ() {
        return SplashAdAvoidType.ShowSplashAd;
    }

    @Override // X.C1BSI
    public final LandingStrategyType LJII() {
        return LandingStrategyType.HomePageBootLandingInterceptor;
    }

    @Override // X.C1BSF
    public final void onClear() {
        C1DEU c1deu = this.LIZ;
        if (c1deu != null) {
            c1deu.onClear();
        }
        this.LIZ = null;
    }

    @Override // X.C1BSF
    public final void LIZLLL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1DEU c1deu = new C1DEU(activity);
        this.LIZ = c1deu;
        c1deu.LIZ(this.LIZIZ, new IRouteListener() { // from class: X.1DEj
            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
            public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(type, "type");
            }

            /* JADX WARN: Removed duplicated region for block: B:17:0x007b A[Catch: Exception -> 0x008d, TryCatch #0 {Exception -> 0x008d, blocks: (B:3:0x0012, B:5:0x001f, B:7:0x0031, B:8:0x0037, B:10:0x0060, B:12:0x006e, B:14:0x0074, B:18:0x0082, B:19:0x0087, B:17:0x007b), top: B:24:0x0012 }] */
            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(java.lang.String r12, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener.SuccessType r13) {
                /*
                    r11 = this;
                    java.lang.String r0 = "tabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                    java.lang.String r0 = "type"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    java.lang.String r6 = "cold_landing_sum_counts_in_all"
                    java.lang.String r8 = "first_day_index"
                    java.lang.String r2 = "version"
                    java.lang.String r7 = "cold_landing_sum_counts_in_period"
                    X.1DEl[] r0 = com.ss.android.ugc.aweme.main.landing.exper.LandingTabExperiment.LIZ()     // Catch: java.lang.Exception -> L8d
                    r5 = 0
                    r0 = r0[r5]     // Catch: java.lang.Exception -> L8d
                    java.lang.String r1 = r0.LIZ()     // Catch: java.lang.Exception -> L8d
                    if (r1 == 0) goto L99
                    java.lang.String r0 = "cold_landing_config"
                    com.bytedance.keva.Keva r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r0, r5)     // Catch: java.lang.Exception -> L8d
                    java.lang.String r0 = ""
                    java.lang.String r0 = r4.getString(r2, r0)     // Catch: java.lang.Exception -> L8d
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)     // Catch: java.lang.Exception -> L8d
                    if (r0 != 0) goto L37
                    r4.clear()     // Catch: java.lang.Exception -> L8d
                    r4.storeString(r2, r1)     // Catch: java.lang.Exception -> L8d
                L37:
                    long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> L8d
                    double r2 = (double) r0     // Catch: java.lang.Exception -> L8d
                    r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
                    double r2 = r2 / r0
                    r0 = 1000(0x3e8, float:1.401E-42)
                    double r0 = (double) r0     // Catch: java.lang.Exception -> L8d
                    double r2 = r2 / r0
                    r0 = 60
                    double r0 = (double) r0     // Catch: java.lang.Exception -> L8d
                    double r2 = r2 / r0
                    double r2 = r2 / r0
                    r0 = 24
                    double r0 = (double) r0     // Catch: java.lang.Exception -> L8d
                    double r2 = r2 / r0
                    double r0 = java.lang.Math.floor(r2)     // Catch: java.lang.Exception -> L8d
                    int r10 = (int) r0     // Catch: java.lang.Exception -> L8d
                    int r0 = r4.getInt(r8, r5)     // Catch: java.lang.Exception -> L8d
                    int r9 = r4.getInt(r7, r5)     // Catch: java.lang.Exception -> L8d
                    int r3 = r4.getInt(r6, r5)     // Catch: java.lang.Exception -> L8d
                    r2 = 1
                    if (r0 == 0) goto L7b
                    int r1 = r10 - r0
                    X.1DEl[] r0 = com.ss.android.ugc.aweme.main.landing.exper.LandingTabExperiment.LIZ()     // Catch: java.lang.Exception -> L8d
                    r0 = r0[r5]     // Catch: java.lang.Exception -> L8d
                    X.1DEk r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L8d
                    if (r0 == 0) goto L78
                    java.lang.Integer r0 = r0.LIZJ()     // Catch: java.lang.Exception -> L8d
                    if (r0 == 0) goto L78
                    int r5 = r0.intValue()     // Catch: java.lang.Exception -> L8d
                L78:
                    if (r1 >= r5) goto L7b
                    goto L82
                L7b:
                    r4.storeInt(r8, r10)     // Catch: java.lang.Exception -> L8d
                    r4.storeInt(r7, r2)     // Catch: java.lang.Exception -> L8d
                    goto L87
                L82:
                    int r0 = r9 + 1
                    r4.storeInt(r7, r0)     // Catch: java.lang.Exception -> L8d
                L87:
                    int r0 = r3 + 1
                    r4.storeInt(r6, r0)     // Catch: java.lang.Exception -> L8d
                    return
                L8d:
                    r4 = move-exception
                    java.lang.String r3 = "java/lang/Exception"
                    java.lang.String r2 = "1"
                    java.lang.String r1 = "c.s.a.u.aw.ho.lan20.ro.col31"
                    java.lang.String r0 = "acol3lancou"
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                L99:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2256701DEj.onSuccess(java.lang.String, com.ss.android.ugc.aweme.homepage.land.router.IRouteListener$SuccessType):void");
            }

            @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
            public final void Lx(Bundle bundle, String str, String str2) {
                C1013620cNJ.LIZ(str, str2, bundle);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c5  */
    @Override // X.C1BSI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService r12, X.C1DEZ r13) {
        /*
            r11 = this;
            java.lang.String r5 = ""
            java.lang.String r0 = "landingService"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            X.1DEl[] r0 = com.ss.android.ugc.aweme.main.landing.exper.LandingTabExperiment.LIZ()
            int r0 = r0.length
            r10 = 1
            r7 = 0
            if (r0 != 0) goto L15
            r0 = 1
        L11:
            r9 = 0
            if (r0 == 0) goto L17
            return r9
        L15:
            r0 = 0
            goto L11
        L17:
            X.1DEl[] r0 = com.ss.android.ugc.aweme.main.landing.exper.LandingTabExperiment.LIZ()
            r6 = r0[r7]
            java.lang.String r0 = "landingType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = r6.LIZ()
            if (r0 == 0) goto L4a
            int r0 = r0.length()
            if (r0 == 0) goto L4a
            r0 = 0
        L2f:
            if (r0 != 0) goto L48
            java.lang.String r0 = r6.LIZJ()
            if (r0 == 0) goto L46
            int r0 = r0.length()
            if (r0 == 0) goto L46
            r0 = 0
        L3e:
            if (r0 != 0) goto L48
            r0 = 1
        L41:
            if (r0 == 0) goto Ld3
            java.lang.String r8 = "version"
            goto L4c
        L46:
            r0 = 1
            goto L3e
        L48:
            r0 = 0
            goto L41
        L4a:
            r0 = 1
            goto L2f
        L4c:
            X.1DEl[] r0 = com.ss.android.ugc.aweme.main.landing.exper.LandingTabExperiment.LIZ()     // Catch: java.lang.Exception -> Lb6
            r0 = r0[r7]     // Catch: java.lang.Exception -> Lb6
            java.lang.String r1 = r0.LIZ()     // Catch: java.lang.Exception -> Lb6
            if (r1 == 0) goto Lc2
            X.1DEl[] r0 = com.ss.android.ugc.aweme.main.landing.exper.LandingTabExperiment.LIZ()     // Catch: java.lang.Exception -> Lb6
            r0 = r0[r7]     // Catch: java.lang.Exception -> Lb6
            X.1DEk r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto L69
            java.lang.Integer r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb6
            goto L6a
        L69:
            r0 = r9
        L6a:
            if (r0 == 0) goto L6d
            goto L6f
        L6d:
            r4 = 0
            goto L73
        L6f:
            int r4 = r0.intValue()     // Catch: java.lang.Exception -> Lb6
        L73:
            X.1DEl[] r0 = com.ss.android.ugc.aweme.main.landing.exper.LandingTabExperiment.LIZ()     // Catch: java.lang.Exception -> Lb6
            r0 = r0[r7]     // Catch: java.lang.Exception -> Lb6
            X.1DEk r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lb6
            if (r0 == 0) goto L84
            java.lang.Integer r0 = r0.LIZ()     // Catch: java.lang.Exception -> Lb6
            goto L85
        L84:
            r0 = r9
        L85:
            if (r0 == 0) goto L88
            goto L8a
        L88:
            r3 = 0
            goto L8e
        L8a:
            int r3 = r0.intValue()     // Catch: java.lang.Exception -> Lb6
        L8e:
            java.lang.String r0 = "cold_landing_config"
            com.bytedance.keva.Keva r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(r0, r7)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r0 = r2.getString(r8, r5)     // Catch: java.lang.Exception -> Lb6
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)     // Catch: java.lang.Exception -> Lb6
            if (r0 != 0) goto La5
            r2.clear()     // Catch: java.lang.Exception -> Lb6
            r2.storeString(r8, r1)     // Catch: java.lang.Exception -> Lb6
            goto Lc3
        La5:
            java.lang.String r0 = "cold_landing_sum_counts_in_period"
            int r1 = r2.getInt(r0, r7)     // Catch: java.lang.Exception -> Lb6
            java.lang.String r0 = "cold_landing_sum_counts_in_all"
            int r0 = r2.getInt(r0, r7)     // Catch: java.lang.Exception -> Lb6
            if (r4 <= r1) goto Lc2
            if (r3 <= r0) goto Lc2
            goto Lc3
        Lb6:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ho.lan20.ro.col31"
            java.lang.String r0 = "cancol3lad"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        Lc2:
            r10 = 0
        Lc3:
            if (r10 == 0) goto Ld3
            java.lang.String r0 = r6.LIZJ()
            if (r0 == 0) goto Lcc
            r5 = r0
        Lcc:
            r11.LIZIZ = r5
            java.lang.String r0 = r6.LIZJ()
            return r0
        Ld3:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2256691DEi.LIZ(com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService, X.1DEZ):java.lang.String");
    }
}
