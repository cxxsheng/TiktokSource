package Y;

import X.C0RK8;
import X.C1882840yzH;
import X.C1882850yzI;
import X.C1882860yzJ;
import X.C1882880yzL;
import X.C1882900yzN;
import X.C1G59;
import X.InterfaceC1882870yzK;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.monitor.ComponentLifecycle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.performance.ALSComponentMonitor;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AObjectS289S0000000_37 implements Function3 {
    public final int $t;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS289S0000000_37(int i) {
        this.$t = i;
    }

    public static final Object invoke$0(AObjectS289S0000000_37 aObjectS289S0000000_37, Object component, Object obj, Object obj2) {
        C1882840yzH c1882840yzH;
        ComponentLifecycle lifecycle = (ComponentLifecycle) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        HashMap map = (HashMap) ((ConcurrentHashMap) ALSComponentMonitor.LIZJ.getValue()).get(ALSComponentMonitor.LIZ);
        if (map != null) {
            String simpleName = component.getClass().getSimpleName();
            if (!map.containsKey(simpleName) || map.get(simpleName) == null || (c1882840yzH = (C1882840yzH) map.get(simpleName)) == null) {
                Intrinsics.checkNotNull(simpleName);
                c1882840yzH = new C1882840yzH(simpleName);
            }
            int i = C1882850yzI.LIZ[lifecycle.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && c1882840yzH.LJ < 0) {
                            c1882840yzH.LJ = jLongValue;
                            ALSComponentMonitor.LIZIZ.onNext(c1882840yzH);
                        }
                    } else if (c1882840yzH.LIZLLL < 0) {
                        c1882840yzH.LIZLLL = jLongValue;
                    }
                } else if (c1882840yzH.LIZJ < 0) {
                    c1882840yzH.LIZJ = jLongValue;
                }
            } else {
                if (c1882840yzH.LIZIZ < 0) {
                    c1882840yzH.LIZIZ = jLongValue;
                }
                C0RK8 c0rk8 = C0RK8.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ON_INIT componentName:");
                sb.append(simpleName);
                C1G59.LJIILJJIL(c0rk8, "ALSComponentMonitor", StringBuilderCache.release(sb));
            }
            map.put(simpleName, c1882840yzH);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS289S0000000_37 aObjectS289S0000000_37, Object obj, Object obj2, Object obj3) {
        LifecycleOwner component = (LogicComponent) obj;
        ComponentLifecycle lifecycle = (ComponentLifecycle) obj2;
        long jLongValue = ((Number) obj3).longValue();
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (component instanceof InterfaceC1882870yzK) {
            InterfaceC1882870yzK interfaceC1882870yzK = (InterfaceC1882870yzK) component;
            HashMap<String, C1882880yzL> map = C1882900yzN.LIZ.get(interfaceC1882870yzK.getForceMonitorScene());
            if (map != null) {
                C1882880yzL c1882880yzL = map.get(interfaceC1882870yzK.getForceComponentName());
                if (c1882880yzL == null) {
                    c1882880yzL = new C1882880yzL(0);
                    map.put(interfaceC1882870yzK.getForceComponentName(), c1882880yzL);
                }
                switch (C1882860yzJ.LIZ[lifecycle.ordinal()]) {
                    case 1:
                        c1882880yzL.LIZ = Long.valueOf(jLongValue);
                        break;
                    case 2:
                        c1882880yzL.LIZIZ = Long.valueOf(jLongValue);
                        break;
                    case 3:
                        c1882880yzL.LIZJ = Long.valueOf(jLongValue);
                        break;
                    case 4:
                        c1882880yzL.LIZLLL = Long.valueOf(jLongValue);
                        break;
                    case 5:
                        c1882880yzL.LJ = Long.valueOf(jLongValue);
                        break;
                    case 6:
                        c1882880yzL.LJFF = Long.valueOf(jLongValue);
                        break;
                    case 7:
                        c1882880yzL.LJI = Long.valueOf(jLongValue);
                        break;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            }
        }
        return Unit.INSTANCE;
    }
}
