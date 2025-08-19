package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.random.Random;

/* renamed from: X.0EWU, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EWU {
    public Random LIZ = Random.Default;
    public final Map<Integer, Float> LIZIZ = new LinkedHashMap();

    public final float LIZ() {
        return (((float) Math.sqrt((-2) * ((float) Math.log(this.LIZ.nextFloat())))) * ((float) Math.cos(this.LIZ.nextFloat() * 6.283185307179586d))) + 1;
    }

    public final float LIZJ(float f) {
        int i = (int) f;
        return C0ESY.LIZ(LIZIZ(i), LIZIZ(i + 1), f - i);
    }

    public final float LIZIZ(int i) {
        Float f = (Float) ((LinkedHashMap) this.LIZIZ).get(Integer.valueOf(i));
        if (f != null) {
            return f.floatValue();
        }
        float fNextFloat = (this.LIZ.nextFloat() * 2) - 1;
        this.LIZIZ.put(Integer.valueOf(i), Float.valueOf(fNextFloat));
        return fNextFloat;
    }
}
