package Y;

import X.C11NB;
import X.C11NV;
import X.C11PB;
import X.C11UO;
import X.C11XE;
import X.C11XF;
import X.C19536211Or;
import X.C19536311Os;
import X.C19550511Ue;
import X.RunnableC19538711Pq;
import android.text.TextUtils;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadlib.TTDownloader;

/* loaded from: classes35.dex */
public class ARunnableS52S1100000_39 implements Runnable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS52S1100000_39 aRunnableS52S1100000_39) {
        long jAbs;
        C19536311Os c19536311Os = (C19536311Os) aRunnableS52S1100000_39.l1;
        String str = aRunnableS52S1100000_39.s0;
        c19536311Os.getClass();
        TTDownloader tTDownloaderInst = TTDownloader.inst(C11NB.LIZ());
        if (TextUtils.isEmpty(str)) {
            jAbs = 0;
        } else {
            jAbs = Math.abs(str.hashCode());
        }
        tTDownloaderInst.action(str, jAbs, 2, c19536311Os.LIZ, new AdDownloadController.Builder().build());
    }

    public static final void run$1(ARunnableS52S1100000_39 aRunnableS52S1100000_39) {
        long jAbs;
        C19536211Or c19536211Or = (C19536211Or) aRunnableS52S1100000_39.l1;
        String str = aRunnableS52S1100000_39.s0;
        c19536211Or.getClass();
        C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(C11NV.LIZ());
        if (TextUtils.isEmpty(str)) {
            jAbs = 0;
        } else {
            jAbs = Math.abs(str.hashCode());
        }
        C11XF c11xf = c19536211Or.LIZ;
        C11XE c11xe = new C11PB().LIZ;
        c19550511UeLIZLLL.getClass();
        C11UO.LIZ(new RunnableC19538711Pq(c19550511UeLIZLLL, str, jAbs, c11xf, c11xe));
    }

    public ARunnableS52S1100000_39(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
