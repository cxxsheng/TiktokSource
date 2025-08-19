package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.1Het, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367281Het extends AbstractC2367241Hep<C2367601HfP, C2367601HfP> {
    @Override // X.InterfaceC2367231Heo
    public final AbstractC2367101Heb<C2367601HfP, C2367601HfP> LIZ() {
        final List<C2367131Hee<V>> list = this.LIZ;
        return new AbstractC2367081HeZ<C2367601HfP>(list) { // from class: X.1Heu
            public final C2367601HfP LJI;

            {
                super(list);
                C2367601HfP c2367601HfP = list.get(0).LIZIZ;
                int length = c2367601HfP != null ? c2367601HfP.LIZIZ.length : 0;
                this.LJI = new C2367601HfP(new int[length], new float[length]);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367101Heb
            public final Object LJFF(C2367131Hee c2367131Hee, float f) {
                C2367601HfP c2367601HfP = this.LJI;
                C2367601HfP c2367601HfP2 = (C2367601HfP) c2367131Hee.LIZIZ;
                C2367601HfP c2367601HfP3 = (C2367601HfP) c2367131Hee.LIZJ;
                c2367601HfP.getClass();
                if (c2367601HfP2.LIZIZ.length == c2367601HfP3.LIZIZ.length) {
                    int i = 0;
                    while (true) {
                        int[] iArr = c2367601HfP2.LIZIZ;
                        if (i < iArr.length) {
                            float[] fArr = c2367601HfP.LIZ;
                            float f2 = c2367601HfP2.LIZ[i];
                            fArr[i] = f2 + ((c2367601HfP3.LIZ[i] - f2) * f);
                            c2367601HfP.LIZIZ[i] = C2348261GpJ.LIZJ(f, iArr[i], c2367601HfP3.LIZIZ[i]);
                            i++;
                        } else {
                            return this.LJI;
                        }
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cannot interpolate between gradients. Lengths vary (");
                    sb.append(c2367601HfP2.LIZIZ.length);
                    sb.append(" vs ");
                    sb.append(c2367601HfP3.LIZIZ.length);
                    sb.append(")");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
        };
    }

    public C2367281Het(List<C2367131Hee<C2367601HfP>> list) {
        super((List) list);
    }
}
