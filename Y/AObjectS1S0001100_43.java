package Y;

import X.C1442730nXQ;
import X.C1621630sBy;
import X.C20901916k2;
import X.C20903816kL;
import X.C20912616ll;
import X.C20924616nh;
import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public class AObjectS1S0001100_43 implements Function1 {
    public final int $t;
    public int i0;
    public long j1;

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

    public static final Object invoke$0(AObjectS1S0001100_43 aObjectS1S0001100_43, Object obj) throws JSONException {
        long j = aObjectS1S0001100_43.j1;
        int i = aObjectS1S0001100_43.i0;
        Throwable th = (Throwable) obj;
        C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
        if (c20924616nhLJIILLIIL != null) {
            C20924616nh.LJIIZILJ(c20924616nhLJIILLIIL, "battle/rivals/recommend", th, System.currentTimeMillis() - j, i, 0, null, 48);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS1S0001100_43 aObjectS1S0001100_43, Object obj) throws JSONException {
        long jLIZJ;
        int i = aObjectS1S0001100_43.i0;
        long j = aObjectS1S0001100_43.j1;
        Throwable th = (Throwable) obj;
        C20912616ll c20912616llLJJIJL = C20901916k2.LJJIJL();
        if (c20912616llLJJIJL != null) {
            C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
            if (c20903816kLLJIIIZ != null) {
                jLIZJ = c20903816kLLJIIIZ.LIZJ();
            } else {
                jLIZJ = 0;
            }
            c20912616llLJJIJL.LJIIL(jLIZJ, String.valueOf(i), th);
        }
        C20924616nh c20924616nhLJIILLIIL = C20901916k2.LJIILLIIL();
        if (c20924616nhLJIILLIIL != null) {
            C20924616nh.LJIIZILJ(c20924616nhLJIILLIIL, "linkmic/change_multi_pk_mode_tab", th, System.currentTimeMillis() - j, 0, 0, null, 56);
        }
        Context contextLJI = C1621630sBy.LJI();
        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
        C1442730nXQ.LIZ(contextLJI, th);
        return Unit.INSTANCE;
    }

    public AObjectS1S0001100_43(int i, long j, int i2) {
        this.$t = i2;
        this.i0 = i;
        this.j1 = j;
    }
}
