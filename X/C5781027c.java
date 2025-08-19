package X;

import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.027c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5781027c implements C027W {
    public long LIZ;
    public final HashSet<String> LIZIZ;
    public final C027W LIZJ;
    public final Map<String, ?> LIZLLL;
    public final Map<String, Func> LJ;

    @Override // X.C027W
    public final Operator LIZ(String str) {
        return AnonymousClass0279.LIZIZ.LIZ(str);
    }

    @Override // X.C027W
    public final Func getFunc(String str) {
        long jNanoTime = System.nanoTime();
        Func func = this.LIZJ.getFunc(str);
        if (func != null) {
            this.LIZIZ.add(str);
        } else {
            func = this.LJ.get(str);
        }
        this.LIZ += System.nanoTime() - jNanoTime;
        return func;
    }

    @Override // X.C027W
    public final Object getValue(String str) {
        long jNanoTime = System.nanoTime();
        Object value = this.LIZJ.getValue(str);
        HashMap<String, Object> map = null;
        if (value != null) {
            this.LIZIZ.add(str);
        } else {
            value = this.LIZLLL.get(str);
            if (value instanceof C025X) {
                value = ((C025X) value).getValue();
                C027W c027w = this.LIZJ;
                if (c027w instanceof C02AP) {
                    map = ((C02AP) c027w).LIZ;
                }
                if (map instanceof HashMap) {
                    map.put(str, value);
                }
            }
        }
        this.LIZ += System.nanoTime() - jNanoTime;
        return value;
    }

    public /* synthetic */ C5781027c(C02AP c02ap, Map map) {
        this(c02ap, map, MapsKt__MapsKt.emptyMap());
    }

    public C5781027c(C02AP c02ap, Map map, Map map2) {
        this.LIZJ = c02ap;
        this.LIZLLL = map;
        this.LJ = map2;
        this.LIZIZ = new HashSet<>();
    }
}
