package Y;

import X.C1029920cnb;
import X.ViewOnClickListenerC1072750dug;
import android.view.View;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public class AObjectS192S0200000_24 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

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

    public static final Object invoke$0(AObjectS192S0200000_24 aObjectS192S0200000_24, Object obj) {
        return Boolean.valueOf(((ViewOnClickListenerC1072750dug) aObjectS192S0200000_24.l0).LIZ((View) aObjectS192S0200000_24.l1));
    }

    public static final Object invoke$1(AObjectS192S0200000_24 aObjectS192S0200000_24, Object obj) {
        C1029920cnb c1029920cnb = (C1029920cnb) aObjectS192S0200000_24.l0;
        JSONObject jSONObject = (JSONObject) aObjectS192S0200000_24.l1;
        CallScope callScope = (CallScope) obj;
        c1029920cnb.getClass();
        callScope.on(3, new ARunnableS360S0100000_24(jSONObject, 7));
        callScope.on(2, new ARunnableS360S0100000_24(c1029920cnb, 8));
        return callScope.onDefault(new ARunnableS360S0100000_24(jSONObject, 9));
    }

    public AObjectS192S0200000_24(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
