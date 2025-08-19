package X;

import android.util.ArrayMap;
import android.util.Pair;
import java.util.LinkedHashMap;

/* renamed from: X.13LJ, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C13LJ {
    public static final Pair<Integer, Object> i = new Pair<>(-1, null);
    public int a;
    public String b;
    public final ArrayMap<Integer, Integer> c = new ArrayMap<>();
    public int d = -1;
    public Object e = null;
    public final LinkedHashMap<Integer, Object> f = new LinkedHashMap<>();
    public Integer g = -1;
    public Object h = null;

    public abstract int LIZLLL(Object obj, Object obj2);

    public abstract String LJFF(Object obj);

    public abstract boolean LJIIIIZZ(Object obj);

    public void LJI(Integer num) {
        this.g = num;
    }

    public boolean LJII(Object obj) {
        if (this.h != null) {
            return true;
        }
        return false;
    }

    public void LJ(Object obj, boolean z) {
        this.h = obj;
    }
}
