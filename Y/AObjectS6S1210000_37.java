package Y;

import X.C1917460zt7;
import X.C1917470zt8;
import X.C1917650ztQ;
import com.bytedance.ies.ugc.aweme.dito.plugin.DitoLocatePlugin;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public class AObjectS6S1210000_37 implements Observer {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS6S1210000_37 aObjectS6S1210000_37, Object obj) {
        Integer num = (Integer) obj;
        if (aObjectS6S1210000_37.z3 && num != null && num.intValue() == 0) {
            Function1 function1 = (Function1) aObjectS6S1210000_37.l1;
            if (function1 != null) {
                function1.invoke(C1917470zt8.LIZIZ(aObjectS6S1210000_37.s0, new LinkedHashMap()));
            }
            ((DitoLocatePlugin) aObjectS6S1210000_37.l2).LJ().g.LJJJJLL().removeObserver(aObjectS6S1210000_37);
            return;
        }
        aObjectS6S1210000_37.z3 = true;
    }

    public static final void onChanged$1(AObjectS6S1210000_37 aObjectS6S1210000_37, Object obj) {
        Integer num = (Integer) obj;
        if (aObjectS6S1210000_37.z3 && num != null && num.intValue() == 0) {
            Function1 function1 = (Function1) aObjectS6S1210000_37.l1;
            if (function1 != null) {
                function1.invoke(C1917460zt7.LIZIZ(aObjectS6S1210000_37.s0, new LinkedHashMap()));
            }
            ((com.bytedance.locallife.dito.common.plugin.DitoLocatePlugin) aObjectS6S1210000_37.l2).LJI().g.LJJJJZ().removeObserver(aObjectS6S1210000_37);
            return;
        }
        aObjectS6S1210000_37.z3 = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS6S1210000_37(Object obj, Function1<? super C1917650ztQ<Object>, Unit> function1, String str, DitoLocatePlugin ditoLocatePlugin) {
        this.$t = ditoLocatePlugin;
        this.l1 = obj;
        this.s0 = function1;
        this.l2 = str;
    }
}
