package Y;

import com.ss.android.ugc.aweme.poi.service.DCardProvideParam;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import kotlin.jvm.functions.Function1;

/* loaded from: classes17.dex */
public class AObjectS1S0010000_23 implements Function1 {
    public final int $t;
    public boolean z0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public AObjectS1S0010000_23(boolean z, int i) {
        this.$t = i;
        this.z0 = z;
    }

    public static final Object invoke$0(AObjectS1S0010000_23 aObjectS1S0010000_23, Object obj) {
        return ((IPoiDCardService) obj).LIZIZ(DCardProvideParam.RECOMMEND_FEED_API_PARAM_ACCEPT, aObjectS1S0010000_23.z0);
    }

    public static final Object invoke$1(AObjectS1S0010000_23 aObjectS1S0010000_23, Object obj) {
        return ((IPoiDCardService) obj).LIZIZ(DCardProvideParam.RECOMMEND_FEED_API_PARAM_UNEXPOSED, aObjectS1S0010000_23.z0);
    }
}
