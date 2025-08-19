package Y;

import com.ss.android.ugc.aweme.tools.external.parse.PublishVideoJumpActivity;
import com.ss.android.ugc.dynamic.ui.DynamicRecordPermissionActivity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class AObjectS327S0200000_12 implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object invoke$0(AObjectS327S0200000_12 aObjectS327S0200000_12) {
        ((PublishVideoJumpActivity) aObjectS327S0200000_12.l1).q4((List) aObjectS327S0200000_12.l0);
        return null;
    }

    public static final Object invoke$1(AObjectS327S0200000_12 aObjectS327S0200000_12) {
        ((DynamicRecordPermissionActivity) aObjectS327S0200000_12.l0).w4((List) aObjectS327S0200000_12.l1);
        return Unit.INSTANCE;
    }

    public AObjectS327S0200000_12(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }
}
