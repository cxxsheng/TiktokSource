package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0VRQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRQ {
    public final boolean LIZ;
    public final C801210VOi LIZIZ;
    public final C801250VOm LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    public C0VRQ(C801210VOi c801210VOi, C801250VOm c801250VOm) {
        this.LIZIZ = c801210VOi;
        this.LIZJ = c801250VOm;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C0VRX.LIZ();
        if (C0VRX.LJIILIIL) {
            try {
                String lowerCase = Uri.parse(c801210VOi.LIZ).getPath().toLowerCase();
                if (!TextUtils.isEmpty(lowerCase) && C0VRX.LIZJ(lowerCase, C0VRX.LIZJ, C0VRX.LIZLLL, C0VRX.LJ)) {
                    this.LIZ = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.ac.im.AccountApiMonitor", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (this.LIZ) {
            this.LIZLLL = jCurrentTimeMillis;
        }
    }
}
