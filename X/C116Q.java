package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;

/* renamed from: X.116Q, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116Q {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZIZ(int i, Context context, Aweme aweme, boolean z, boolean z2) {
        if (context == null || aweme == null || !aweme.isAd()) {
            return false;
        }
        return LIZ(i, context, aweme, z, z2);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(final int r12, final android.content.Context r13, final com.ss.android.ugc.aweme.feed.model.Aweme r14, boolean r15, boolean r16) {
        /*
            r5 = 0
            r7 = r14
            if (r16 == 0) goto L1a
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.AwemeAdData r0 = r0.adData
            if (r0 == 0) goto L32
            java.lang.String r10 = r0.getImOpenUrl()
        L12:
            boolean r0 = X.C118E.LIZ(r10)
            r3 = 0
            if (r0 != 0) goto L34
            return r3
        L1a:
            if (r15 == 0) goto L27
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto L32
            java.lang.String r10 = r0.getPrivateLetterUrl()
            goto L12
        L27:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto L32
            java.lang.String r10 = r0.getOpenUrl()
            goto L12
        L32:
            r10 = r5
            goto L12
        L34:
            boolean r0 = X.C118E.LIZ(r10)
            if (r0 != 0) goto L7b
            r2 = r5
        L3b:
            com.ss.android.ugc.aweme.im.service.model.IMAdLog r9 = new com.ss.android.ugc.aweme.im.service.model.IMAdLog
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.getLogExtra()
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Long r0 = r0.getCreativeId()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r9.<init>(r1, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.abtest.IMPageEnterChatOptAb.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1 = 1
            r11 = r13
            r8 = r12
            if (r0 != r1) goto L86
            if (r7 == 0) goto L71
            java.lang.String r5 = r7.getAid()
        L71:
            r6 = r8
            r7 = r9
            r8 = r10
            r9 = r11
            r11 = r3
            r10 = r2
            LIZJ(r5, r6, r7, r8, r9, r10, r11)
            return r1
        L7b:
            android.net.Uri r1 = android.net.Uri.parse(r10)
            java.lang.String r0 = "uid"
            java.lang.String r2 = r1.getQueryParameter(r0)
            goto L3b
        L86:
            X.07vo r0 = com.ss.android.ugc.aweme.commercialize.abtest.AdJumpIMTimeCostOptimizeAb.LIZ
            if (r7 == 0) goto Lcb
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r7)
            if (r0 == 0) goto Lcb
            int r0 = r0.getRit()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            if (r4 == 0) goto Lcb
            r4.intValue()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.abtest.AdJumpIMTimeCostOptimizeAb.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.07vo r0 = (X.C2062507vo) r0
            java.util.List r0 = r0.LIZ()
            boolean r0 = r0.contains(r4)
            if (r0 == 0) goto Lcb
            if (r7 == 0) goto Lb5
            java.lang.String r5 = r7.getAid()
        Lb5:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.commercialize.abtest.AdJumpIMTimeCostOptimizeAb.LIZIZ
            java.lang.Object r0 = r0.getValue()
            X.07vo r0 = (X.C2062507vo) r0
            boolean r12 = r0.LIZJ()
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r2
            r6 = r5
            LIZJ(r6, r7, r8, r9, r10, r11, r12)
            return r1
        Lcb:
            long r5 = java.lang.System.currentTimeMillis()
            android.os.Looper r12 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            X.0hnQ r4 = new X.0hnQ
            r4.<init>(r12)
            java.lang.String r0 = "IMPage_handleImSchema_handler"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r4, r0)
            X.11Fk r0 = X.C19512111Fk.LIZIZ
            r0.queryProfileWithId(r4, r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C116Q.LIZ(int, android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, boolean, boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r82, int r83, com.ss.android.ugc.aweme.im.service.model.IMAdLog r84, java.lang.String r85, android.content.Context r86, java.lang.String r87, boolean r88) {
        /*
            Method dump skipped, instructions count: 347
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C116Q.LIZJ(java.lang.String, int, com.ss.android.ugc.aweme.im.service.model.IMAdLog, java.lang.String, android.content.Context, java.lang.String, boolean):void");
    }
}
