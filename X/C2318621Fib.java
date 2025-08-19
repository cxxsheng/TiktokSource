package X;

import com.ss.ugc.android.davinciresource.jni.MapStringDouble;
import java.util.Map;

/* renamed from: X.1Fib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2318621Fib implements Map.Entry<String, Double> {
    public MapStringDouble.Iterator a;
    public final /* synthetic */ MapStringDouble b;

    @Override // java.util.Map.Entry
    public final String getKey() {
        return this.a.getKey();
    }

    @Override // java.util.Map.Entry
    public final Double getValue() {
        return Double.valueOf(this.a.getValue());
    }

    public C2318621Fib(MapStringDouble mapStringDouble) {
        this.b = mapStringDouble;
    }

    @Override // java.util.Map.Entry
    public final Double setValue(Double d) {
        Double dValueOf = Double.valueOf(this.a.getValue());
        this.a.setValue(d.doubleValue());
        return dValueOf;
    }
}
