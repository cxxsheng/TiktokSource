package Y;

import X.AbstractC970140bFB;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.viewmodel.NearbyDiamondVM;
import com.facebook.datasource.DataSource;
import com.ss.android.ugc.aweme.bizmodule.c2feed.preload.NearbyC2FeedPreloadManager;
import io.reactivex.functions.Action;
import org.json.JSONException;

/* loaded from: classes17.dex */
public class AActionS586S0100000_23 implements Action {
    public final int $t;
    public Object l0;

    @Override // io.reactivex.functions.Action
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
        }
    }

    public static final void run$0(AActionS586S0100000_23 aActionS586S0100000_23) {
        ((DataSource) aActionS586S0100000_23.l0).close();
    }

    public static final void run$2(AActionS586S0100000_23 aActionS586S0100000_23) {
        ((NearbyDiamondVM) aActionS586S0100000_23.l0).U10(new IllegalStateException("request callable execute cancelled"));
    }

    public static final void run$3(AActionS586S0100000_23 aActionS586S0100000_23) throws JSONException {
        NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager = (NearbyC2FeedPreloadManager) aActionS586S0100000_23.l0;
        nearbyC2FeedPreloadManager.LJIIJ("cancel by other request: ", nearbyC2FeedPreloadManager.B, false);
    }

    public static final void run$4(AActionS586S0100000_23 aActionS586S0100000_23) throws JSONException {
        NearbyC2FeedPreloadManager nearbyC2FeedPreloadManager = (NearbyC2FeedPreloadManager) aActionS586S0100000_23.l0;
        nearbyC2FeedPreloadManager.LJIIJ("cancel by other request: ", nearbyC2FeedPreloadManager.B, false);
    }

    public static final void run$1(AActionS586S0100000_23 aActionS586S0100000_23) {
        AbstractC970140bFB abstractC970140bFB = (AbstractC970140bFB) aActionS586S0100000_23.l0;
        abstractC970140bFB.LIZJ = false;
        abstractC970140bFB.LIZ.LIZIZ.invoke(abstractC970140bFB);
        abstractC970140bFB.LIZIZ = abstractC970140bFB.LIZ.LIZLLL;
    }

    public AActionS586S0100000_23(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
