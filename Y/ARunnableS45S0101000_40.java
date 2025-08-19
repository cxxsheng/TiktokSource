package Y;

import X.C20192413st;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.location.LocationService;
import com.ss.android.ugc.aweme.feed.service.ILocationService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.legoImp.inflate.X2CItemFeed;

/* loaded from: classes36.dex */
public class ARunnableS45S0101000_40 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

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

    public static final void run$0(ARunnableS45S0101000_40 aRunnableS45S0101000_40) {
        ILocationService iLocationServiceLIZIZ;
        C20192413st c20192413st = (C20192413st) aRunnableS45S0101000_40.l0;
        int i = aRunnableS45S0101000_40.i1;
        c20192413st.a.getClass();
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocationService.class, false);
        if (serviceFromMap != null) {
            iLocationServiceLIZIZ = (ILocationService) serviceFromMap;
        } else {
            iLocationServiceLIZIZ = LocationService.LIZIZ();
        }
        iLocationServiceLIZIZ.LIZ(i, TokenCert.with("bpea-follow_feed_tryToLocate_index"));
    }

    public static final void run$1(ARunnableS45S0101000_40 aRunnableS45S0101000_40) {
        X2CItemFeed x2CItemFeed = (X2CItemFeed) aRunnableS45S0101000_40.l0;
        int i = aRunnableS45S0101000_40.i1;
        x2CItemFeed.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("buildAdditionalCacheWorker run after ");
        sb.append(i);
        sb.append(", activity = ");
        sb.append(x2CItemFeed.a.get());
        CrashlyticsWrapper.log(6, "VHPreLoader", StringBuilderCache.release(sb));
        x2CItemFeed.buildAdditionalCacheWorker(x2CItemFeed.a.get());
        x2CItemFeed.doWork(false);
    }

    public ARunnableS45S0101000_40(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
