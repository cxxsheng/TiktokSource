package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.ad.download.AppDownloadServiceDelegate;

/* renamed from: X.12Fh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19766612Fh {
    public static final AdDownloadModel LIZ(C19766412Ff c19766412Ff) {
        long j;
        String str;
        if (c19766412Ff != null) {
            try {
                str = c19766412Ff.LIZJ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad_.ut.dow71", "con1dowmod", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (str != null) {
                j = Long.parseLong(str);
            } else {
                j = 0;
            }
            return AppDownloadServiceDelegate.LJIIL().getDownloadDepend().LJIIIIZZ(j, c19766412Ff.LJIILL, c19766412Ff.LJFF, c19766412Ff.LJII, c19766412Ff.LJI, c19766412Ff.LJIILIIL, c19766412Ff.LJIIJJI, c19766412Ff.LJIIL, c19766412Ff.LJIJ, c19766412Ff.LJIJI);
        }
        return null;
    }
}
