package Y;

import X.C0YU2;
import X.ViewOnAttachStateChangeListenerC868360XvD;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;

/* loaded from: classes15.dex */
public class AObjectS312S0100000_21 implements Function1 {
    public final int $t;
    public Object l0;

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

    public AObjectS312S0100000_21(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS312S0100000_21 aObjectS312S0100000_21, Object obj) {
        C0YU2 c0yu2 = (C0YU2) aObjectS312S0100000_21.l0;
        CallScope callScope = (CallScope) obj;
        c0yu2.getClass();
        callScope.on(3, new ARunnableS357S0100000_21(c0yu2, 7));
        return callScope.onDefault(new ARunnableS357S0100000_21(c0yu2, 8));
    }

    public static final Object invoke$1(AObjectS312S0100000_21 aObjectS312S0100000_21, Object obj) {
        ViewOnAttachStateChangeListenerC868360XvD viewOnAttachStateChangeListenerC868360XvD = (ViewOnAttachStateChangeListenerC868360XvD) aObjectS312S0100000_21.l0;
        viewOnAttachStateChangeListenerC868360XvD.H0.LIZ(viewOnAttachStateChangeListenerC868360XvD.b, new AObjectS501S0100000_21(viewOnAttachStateChangeListenerC868360XvD, 5));
        return null;
    }
}
