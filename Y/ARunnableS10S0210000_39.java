package Y;

import X.C12XN;
import android.content.Context;
import com.ss.android.ugc.aweme.miniapp.ad.MiniAppAdOpenUtils;
import com.ss.android.ugc.aweme.rewarded_ad.model.AdInfo;

/* loaded from: classes35.dex */
public class ARunnableS10S0210000_39 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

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

    public static final void run$0(ARunnableS10S0210000_39 aRunnableS10S0210000_39) {
        MiniAppAdOpenUtils.LIZJ((Context) aRunnableS10S0210000_39.l0, (AdInfo) aRunnableS10S0210000_39.l1, Boolean.valueOf(aRunnableS10S0210000_39.z2));
    }

    public static final void run$1(ARunnableS10S0210000_39 aRunnableS10S0210000_39) {
        C12XN.LIZJ((Context) aRunnableS10S0210000_39.l0, (AdInfo) aRunnableS10S0210000_39.l1, Boolean.valueOf(aRunnableS10S0210000_39.z2));
    }

    public ARunnableS10S0210000_39(Context context, AdInfo adInfo, boolean z, int i) {
        this.$t = i;
        this.l0 = context;
        this.l1 = adInfo;
        this.z2 = z;
    }
}
