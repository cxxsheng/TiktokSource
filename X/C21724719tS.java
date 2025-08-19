package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.deeplink.CallBackForAppLink;

/* renamed from: X.19tS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21724719tS implements C0HN2 {
    public final /* synthetic */ long LIZ;
    public final /* synthetic */ String LIZIZ;
    public final /* synthetic */ int LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ C21728119u0 LJ;
    public final /* synthetic */ CallBackForAppLink LJFF;

    public final void LIZ(int i, String str) {
        String queryParameter;
        C21721319su.LJFF(i, this.LIZJ, System.currentTimeMillis() - this.LIZ, this.LIZIZ, "ttnet");
        if (!TextUtils.isEmpty(str)) {
            try {
                queryParameter = Uri.parse(str).getQueryParameter("scheme");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.dee.res42.AppLinkResolver$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            queryParameter = "";
        }
        int iLIZLLL = C21723519tG.LIZLLL(i, queryParameter, str, this.LIZLLL);
        int i2 = 0;
        if (TextUtils.isEmpty(queryParameter)) {
            if (i >= 200 && i < 400) {
                i2 = 1;
            }
            C21724519tQ.LIZJ(i2, this.LIZIZ, this.LJ);
            C21721319su.LJI(iLIZLLL, this.LIZIZ, "ttnet");
            C21722019t1.LIZIZ(this.LJFF, queryParameter);
            return;
        }
        C21721319su.LJI(iLIZLLL, this.LIZIZ, "ttnet");
        C21724519tQ.LIZLLL(1, queryParameter, this.LJ);
        C21724519tQ.LIZIZ(0, queryParameter, this.LJ);
        C21722019t1.LIZIZ(this.LJFF, queryParameter);
    }

    public C21724719tS(long j, String str, int i, String str2, C21728119u0 c21728119u0, CallBackForAppLink callBackForAppLink) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = str2;
        this.LJ = c21728119u0;
        this.LJFF = callBackForAppLink;
    }
}
