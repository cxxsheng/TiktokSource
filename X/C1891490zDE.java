package X;

import android.util.Pair;
import com.facebook.net.FrescoTTNetFetcher;
import java.io.InputStream;

/* renamed from: X.0zDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891490zDE implements FrescoTTNetFetcher.FetcherInterceptor {
    public final C0HP3 LIZ = new C0HP3();

    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    @Override // com.facebook.net.FrescoTTNetFetcher.FetcherInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String intercepterUrl(java.lang.String r6) {
        /*
            r5 = this;
            X.0HP3 r0 = r5.LIZ     // Catch: java.lang.Throwable -> L87
            java.lang.String r3 = r0.LIZJ(r6)     // Catch: java.lang.Throwable -> L87
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.image.experiment.ABFrescoUseInternalNetworkRequest.LIZ     // Catch: java.lang.Throwable -> L87
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L87
            java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> L87
            boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L86
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L87
            if (r0 != 0) goto L51
            android.net.Uri r2 = android.net.Uri.parse(r3)     // Catch: java.lang.Throwable -> L87
            com.ss.android.ugc.aweme.image.experiment.ABReplaceImageHost r0 = com.ss.android.ugc.aweme.image.experiment.ABReplaceImageHost.LIZ     // Catch: java.lang.Throwable -> L87
            r0.getClass()     // Catch: java.lang.Throwable -> L87
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.image.experiment.ABReplaceImageHost.LIZJ     // Catch: java.lang.Throwable -> L87
            java.lang.Object r1 = r0.getValue()     // Catch: java.lang.Throwable -> L87
            com.ss.android.ugc.aweme.image.experiment.ReplaceImageHostConfig r1 = (com.ss.android.ugc.aweme.image.experiment.ReplaceImageHostConfig) r1     // Catch: java.lang.Throwable -> L87
            boolean r0 = r1.LIZ()     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L51
            java.lang.String r2 = r2.getAuthority()     // Catch: java.lang.Throwable -> L87
            java.util.Map r1 = r1.LIZIZ()     // Catch: java.lang.Throwable -> L87
            if (r1 == 0) goto L51
            boolean r0 = r1.isEmpty()     // Catch: java.lang.Throwable -> L87
            if (r0 != 0) goto L51
            java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L87
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L87
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L87
            if (r0 != 0) goto L51
            java.lang.String r3 = r3.replace(r2, r1)     // Catch: java.lang.Throwable -> L87
        L51:
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L87
            if (r0 != 0) goto L86
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()     // Catch: java.lang.Throwable -> L87
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: java.lang.Throwable -> L87
            X.0Fgr r0 = X.C686802fP.LIZ(r1)     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L71
            boolean r1 = r0.LIZ()     // Catch: java.lang.Throwable -> L87
            r0 = 1
            if (r1 != r0) goto L71
        L6d:
            com.bytedance.common.utility.Logger.debug()     // Catch: java.lang.Throwable -> L87
            goto L73
        L71:
            r0 = 0
            goto L6d
        L73:
            if (r0 == 0) goto L86
            java.lang.String r1 = "http://"
            boolean r0 = r3.startsWith(r1)     // Catch: java.lang.Throwable -> L87
            if (r0 == 0) goto L86
            java.lang.String r0 = "https://"
            java.lang.String r3 = r3.replaceFirst(r1, r0)     // Catch: java.lang.Throwable -> L87
            com.bytedance.common.utility.Logger.debug()     // Catch: java.lang.Throwable -> L87
        L86:
            return r3
        L87:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ima.fre30"
            java.lang.String r2 = "int32ur"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1891490zDE.intercepterUrl(java.lang.String):java.lang.String");
    }

    @Override // com.facebook.net.FrescoTTNetFetcher.FetcherInterceptor
    public final Pair<InputStream, Long> intercepterStream(InputStream inputStream, String str, long j) {
        return this.LIZ.LIZIZ(inputStream, j, str);
    }
}
