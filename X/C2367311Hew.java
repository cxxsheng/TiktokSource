package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.1Hew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2367311Hew extends AbstractC2367251Heq<C2367591HfO, C2367591HfO> {
    @Override // X.InterfaceC2367221Hen
    public final AbstractC2367111Hec<C2367591HfO, C2367591HfO> LIZ() {
        final List<C2367121Hed<V>> list = this.LIZ;
        return new AbstractC2367091Hea<C2367591HfO>(list) { // from class: X.1Hev
            public final C2367591HfO LJIIJ;

            {
                super(list);
                C2367591HfO c2367591HfO = list.get(0).LIZIZ;
                int length = c2367591HfO != null ? c2367591HfO.LIZIZ.length : 0;
                this.LJIIJ = new C2367591HfO(new int[length], new float[length]);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2367111Hec
            public final Object LJII(C2367121Hed c2367121Hed, float f) {
                C2367591HfO c2367591HfO = this.LJIIJ;
                C2367591HfO c2367591HfO2 = (C2367591HfO) c2367121Hed.LIZIZ;
                C2367591HfO c2367591HfO3 = (C2367591HfO) c2367121Hed.LIZJ;
                c2367591HfO.getClass();
                if (c2367591HfO2.LIZIZ.length == c2367591HfO3.LIZIZ.length) {
                    int i = 0;
                    while (true) {
                        int[] iArr = c2367591HfO2.LIZIZ;
                        if (i < iArr.length) {
                            float[] fArr = c2367591HfO.LIZ;
                            float f2 = c2367591HfO2.LIZ[i];
                            fArr[i] = f2 + ((c2367591HfO3.LIZ[i] - f2) * f);
                            c2367591HfO.LIZIZ[i] = C1905020zZ3.LIZJ(f, iArr[i], c2367591HfO3.LIZIZ[i]);
                            i++;
                        } else {
                            return this.LJIIJ;
                        }
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Cannot interpolate between gradients. Lengths vary (");
                    sb.append(c2367591HfO2.LIZIZ.length);
                    sb.append(" vs ");
                    sb.append(c2367591HfO3.LIZIZ.length);
                    sb.append(")");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            }
        };
    }

    public C2367311Hew(List<C2367121Hed<C2367591HfO>> list) {
        super((List) list);
    }
}
