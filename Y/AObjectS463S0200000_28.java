package Y;

import X.RunnableC1325870kUw;
import X.RunnableC1325880kUx;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivity;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import kotlin.jvm.functions.Function2;

/* loaded from: classes22.dex */
public class AObjectS463S0200000_28 implements Function2 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS463S0200000_28(UrgeDetailActivity urgeDetailActivity, RecordConfig.Builder builder, int i) {
        this.$t = i;
        this.l1 = urgeDetailActivity;
        this.l0 = builder;
    }

    public static final Object invoke$0(AObjectS463S0200000_28 aObjectS463S0200000_28, Object obj, Object obj2) {
        ((UrgeDetailActivity) aObjectS463S0200000_28.l1).o.post(new RunnableC1325870kUw(aObjectS463S0200000_28, (IExternalService) obj));
        return null;
    }

    public static final Object invoke$1(AObjectS463S0200000_28 aObjectS463S0200000_28, Object obj, Object obj2) {
        ((UrgeDetailActivity) aObjectS463S0200000_28.l1).o.post(new RunnableC1325880kUx(aObjectS463S0200000_28, (IExternalService) obj));
        return null;
    }
}
