package Y;

import com.bytedance.android.ad.sdk.impl.gecko.AdGeckoManager;
import com.ss.android.ugc.aweme.utils.GeckoUtils;

/* loaded from: classes26.dex */
public class ARunnableS158S0000000_31 implements Runnable {
    public final int $t;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                GeckoUtils.lambda$initGeckoGlobal$1();
                break;
            case 1:
                GeckoUtils.lambda$initGeckoGlobal$2();
                break;
            case 2:
                GeckoUtils.lambda$initGeckoGlobal$3();
                break;
            case 3:
                AdGeckoManager.LIZ();
                break;
            case 4:
                AdGeckoManager.LIZ();
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public ARunnableS158S0000000_31(int i) {
        this.$t = i;
    }
}
