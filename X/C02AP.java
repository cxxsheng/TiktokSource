package X;

import com.bytedance.express.func.FunctionManager;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import java.util.HashMap;

/* renamed from: X.02AP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02AP implements C027W {
    public final HashMap<String, Object> LIZ = new HashMap<>();

    @Override // X.C027W
    public final Operator LIZ(String str) {
        return AnonymousClass0279.LIZIZ.LIZ(str);
    }

    @Override // X.C027W
    public final Func getFunc(String str) {
        FunctionManager functionManager = FunctionManager.LIZIZ;
        return FunctionManager.LIZIZ.LIZ(str);
    }

    @Override // X.C027W
    public final Object getValue(String str) {
        if (this.LIZ.containsKey(str)) {
            return this.LIZ.get(str);
        }
        C025X<?> c025x = C5727025a.LIZ.get(str);
        if (c025x != null) {
            this.LIZ.put(str, c025x.getValue());
            return this.LIZ.get(str);
        }
        C025X<?> c025xLIZ = C02AQ.LIZ(str);
        if (c025xLIZ != null) {
            this.LIZ.put(str, c025xLIZ.getValue());
            return this.LIZ.get(str);
        }
        return null;
    }
}
