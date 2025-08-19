package X;

import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.auth.CertAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.11zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19724211zZ implements IAppDownloadInterceptor {
    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor
    public final boolean intercept(AppTaskBuilder appTaskBuilder) {
        Object bpeaToken;
        if (appTaskBuilder == null || (bpeaToken = appTaskBuilder.getBpeaToken()) == null || !(bpeaToken instanceof Cert)) {
            return false;
        }
        try {
            CertAuthEntry.Companion.checkSDKCert((Cert) bpeaToken, new String[]{"downloader"}, "AppDownloader", "download");
            return false;
        } catch (BPEAException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.do.DownloadComplianceChecker$appDownloadInterceptor$1", "int", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Downloader ");
            sb.append(bpeaToken);
            sb.append(" check failed ");
            sb.append(e.getErrorCode());
            sb.append(", ");
            sb.append(e.getErrorMsg());
            CrashlyticsWrapper.log(StringBuilderCache.release(sb));
            return true;
        }
    }
}
