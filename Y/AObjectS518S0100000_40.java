package Y;

import X.C14EZ;
import X.C20274214En;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.feedtabguide.model.AwemeFeedTabGuideModel;
import com.ss.android.ugc.aweme.follow.service.FollowFeedServiceImpl;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes36.dex */
public class AObjectS518S0100000_40 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public final void LIZ$0() {
        for (AwemeFeedTabGuideModel awemeFeedTabGuideModel : (List) this.l0) {
            C14EZ c14ez = awemeFeedTabGuideModel.LIZIZ;
            if (c14ez != null) {
                c14ez.LIZ(AwemeFeedTabGuideModel.State.AFTER_CHECK);
            }
            C20274214En c20274214En = awemeFeedTabGuideModel.LIZJ;
            if (c20274214En != null) {
                c20274214En.LIZ(AwemeFeedTabGuideModel.State.AFTER_CHECK);
            }
        }
    }

    public static final /* bridge */ /* synthetic */ Object invoke$1(AObjectS518S0100000_40 aObjectS518S0100000_40) {
        aObjectS518S0100000_40.LIZ$0();
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS518S0100000_40 aObjectS518S0100000_40) {
        return ((FollowFeedServiceImpl) aObjectS518S0100000_40.l0).LJI();
    }

    public AObjectS518S0100000_40(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
