package Y;

import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.base.BaseHybridComponent;
import com.bytedance.android.anniex.base.container.IContainer;
import com.lynx.tasm.LynxView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes26.dex */
public class AObjectS510S0100000_31 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS510S0100000_31 aObjectS510S0100000_31) {
        ((IContainer) aObjectS510S0100000_31.l0).close();
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS510S0100000_31 aObjectS510S0100000_31) {
        ((IContainer) aObjectS510S0100000_31.l0).reload(null);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS510S0100000_31 aObjectS510S0100000_31) {
        View hybridView = ((BaseHybridComponent) ((IHybridComponent) aObjectS510S0100000_31.l0)).getHybridView();
        if (!(hybridView instanceof LynxView)) {
            return null;
        }
        return hybridView;
    }

    public static final Object invoke$3(AObjectS510S0100000_31 aObjectS510S0100000_31) {
        return ((BaseHybridComponent) ((IHybridComponent) aObjectS510S0100000_31.l0)).getHybridView();
    }

    public AObjectS510S0100000_31(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
