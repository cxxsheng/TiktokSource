package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.ec.common.api.IListenerHandle;

/* renamed from: X.19BI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19BI {
    public final FragmentActivity LIZ;
    public final C19BM LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C1565240qj1 LJ;
    public int LJFF;
    public IListenerHandle LJI;
    public boolean LJII;
    public final float LJIIIIZZ;
    public final C19BJ LJIIIZ;
    public final C19BL LJIIJ;
    public final C19BK LJIIJJI;

    /* JADX WARN: Removed duplicated region for block: B:28:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b9  */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.19BJ] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.19BL] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.19BK] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C19BI(com.ss.android.ugc.aweme.feed.model.Aweme r6, androidx.fragment.app.FragmentActivity r7, X.C19KN r8) {
        /*
            r5 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "zoomCallback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r5.<init>()
            r5.LIZ = r7
            r5.LIZIZ = r8
            com.bytedance.commerce.base.util.ScreenUtil r0 = com.bytedance.commerce.base.util.ScreenUtil.INSTANCE
            int r0 = r0.getScreenHeight()
            float r1 = (float) r0
            r0 = 1060823368(0x3f3ae148, float:0.73)
            float r1 = r1 * r0
            r5.LJIIIIZZ = r1
            X.19BJ r0 = new X.19BJ
            r0.<init>()
            r5.LJIIIZ = r0
            X.19BL r0 = new X.19BL
            r0.<init>()
            r5.LJIIJ = r0
            X.19BK r0 = new X.19BK
            r0.<init>()
            r5.LJIIJJI = r0
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.pitaya.ab.HardAdConvertAB.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.0UPq r0 = (X.C776070UPq) r0
            boolean r0 = r0.isEnable()
            r2 = 1
            if (r0 == 0) goto L88
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
            if (r0 == 0) goto L86
            java.lang.String r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdDataSyncExtKt.LIZIZ(r0)
        L51:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L88
            r0 = 1
        L58:
            r5.LJII = r0
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
            if (r0 == 0) goto L64
            boolean r0 = r0.isHalfScreenLp
            if (r0 != 0) goto L84
        L64:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
            if (r0 == 0) goto L70
            boolean r0 = r0.isOpenLandingPageSheet()
            if (r0 != 0) goto L84
        L70:
            boolean r0 = r5.LJII
            if (r0 != 0) goto L84
            r0 = 0
        L75:
            r5.LIZJ = r0
            if (r0 == 0) goto Lc6
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r6)
            if (r0 == 0) goto Lb9
            java.lang.String r1 = r0.getOpenUrl()
            goto L8a
        L84:
            r0 = 1
            goto L75
        L86:
            r0 = 0
            goto L51
        L88:
            r0 = 0
            goto L58
        L8a:
            java.lang.String r0 = r0.getEcomSkuSchema()     // Catch: java.lang.Throwable -> La6
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto L95
            goto Lbb
        L95:
            android.net.Uri r0 = android.net.Uri.parse(r1)     // Catch: java.lang.Throwable -> La6
            java.lang.String r1 = r0.getHost()     // Catch: java.lang.Throwable -> La6
            java.lang.String r0 = "ec_goods_detail"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Throwable -> La6
            if (r0 == 0) goto Lb9
            goto Lbc
        La6:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.com1.f.zo.adv16"
            java.lang.String r2 = "gfesce"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lb9:
            r2 = 0
            goto Lbc
        Lbb:
            r2 = 2
        Lbc:
            r5.LJFF = r2
            androidx.fragment.app.FragmentActivity r0 = r5.LIZ
            X.0qj1 r0 = X.C1565230qj0.LIZ(r0)
            r5.LJ = r0
        Lc6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19BI.<init>(com.ss.android.ugc.aweme.feed.model.Aweme, androidx.fragment.app.FragmentActivity, X.19KN):void");
    }
}
