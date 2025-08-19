package Y;

import X.C0N4C;
import X.C5643021u;
import com.bytedance.android.shopping.mall.homepage.card.headercard.model.ToolVO;
import com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolListAdapter;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS62S0301000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class ACallableS17S0301000_14 implements Callable {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS17S0301000_14 aCallableS17S0301000_14) {
        C0N4C c0n4c = ((ToolListAdapter) aCallableS17S0301000_14.l0).d;
        int i = aCallableS17S0301000_14.i3;
        ToolVO toolVO = (ToolVO) aCallableS17S0301000_14.l1;
        Map globalProps = (Map) aCallableS17S0301000_14.l2;
        c0n4c.getClass();
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        C5643021u.LIZIZ(new ALambdaS62S0301000_14(toolVO, (ToolVO) c0n4c, (C0N4C) i, (int) globalProps, (Map<String, ? extends Object>) 2));
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS17S0301000_14 aCallableS17S0301000_14) {
        C0N4C c0n4c = ((ToolListAdapter) aCallableS17S0301000_14.l0).d;
        int i = aCallableS17S0301000_14.i3;
        ToolVO toolVO = (ToolVO) aCallableS17S0301000_14.l1;
        Map globalProps = (Map) aCallableS17S0301000_14.l2;
        c0n4c.getClass();
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        C5643021u.LIZIZ(new ALambdaS62S0301000_14(toolVO, (ToolVO) c0n4c, (C0N4C) i, (int) globalProps, (Map<String, ? extends Object>) 2));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACallableS17S0301000_14(ToolListAdapter toolListAdapter, ToolListAdapter toolListAdapter2, int i, ToolVO toolVO, Map<String, ? extends Object> map) {
        this.$t = map;
        this.l0 = toolListAdapter;
        this.i3 = toolListAdapter2;
        this.l1 = i;
        this.l2 = toolVO;
    }
}
