package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.1HeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2366831HeA extends AbstractC2367081HeZ<Float> {
    public static final Float LJI = Float.valueOf(0.0f);
    public static final Float LJII = Float.valueOf(1.0f);
    public static final Float LJIIIIZZ = Float.valueOf(30.0f);
    public static final Float LJIIIZ = Float.valueOf(35.0f);
    public static final Float LJIIJ = Float.valueOf(60.0f);
    public static final Float LJIIJJI = Float.valueOf(90.0f);
    public static final Float LJIIL = Float.valueOf(100.0f);
    public static final Float LJIILIIL = Float.valueOf(180.0f);
    public static final Float LJIILJJIL = Float.valueOf(197.0f);

    public C2366831HeA(List<C2367131Hee<Float>> list) {
        super(list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC2367101Heb
    public final Object LJFF(C2367131Hee c2367131Hee, float f) {
        if (c2367131Hee.LIZIZ != 0 && c2367131Hee.LIZJ != 0) {
            C2367701HfZ<A> c2367701HfZ = this.LJ;
            if (c2367701HfZ != 0) {
                c2367131Hee.LJFF.floatValue();
                T t2 = c2367131Hee.LIZIZ;
                T t3 = c2367131Hee.LIZJ;
                LIZLLL();
                Object objLIZ = c2367701HfZ.LIZ(t2, t3);
                if (objLIZ != null) {
                    return objLIZ;
                }
            }
            float fFloatValue = ((Float) c2367131Hee.LIZIZ).floatValue();
            float fFloatValue2 = fFloatValue + (f * (((Float) c2367131Hee.LIZJ).floatValue() - fFloatValue));
            if (fFloatValue2 == 0.0f) {
                return LJI;
            }
            if (fFloatValue2 == 1.0f) {
                return LJII;
            }
            if (fFloatValue2 == 30.0f) {
                return LJIIIIZZ;
            }
            if (fFloatValue2 == 35.0f) {
                return LJIIIZ;
            }
            if (fFloatValue2 == 60.0f) {
                return LJIIJ;
            }
            if (fFloatValue2 == 90.0f) {
                return LJIIJJI;
            }
            if (fFloatValue2 == 100.0f) {
                return LJIIL;
            }
            if (fFloatValue2 == 180.0f) {
                return LJIILIIL;
            }
            if (fFloatValue2 == 197.0f) {
                return LJIILJJIL;
            }
            return Float.valueOf(fFloatValue2);
        }
        if (c2367131Hee.LIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Missing values for keyframe. and ");
            sb.append(c2367131Hee.toString());
            sb.append(".Composition is");
            sb.append(c2367131Hee.LIZ.toString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Missing values for keyframe. and ");
        sb2.append(c2367131Hee.toString());
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }
}
