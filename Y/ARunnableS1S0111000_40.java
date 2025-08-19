package Y;

import X.C138Z;
import X.C13ZJ;
import X.C200039138o;
import X.InterfaceC200037138m;
import X.InterfaceC20097713dc;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes36.dex */
public class ARunnableS1S0111000_40 implements Runnable {
    public final int $t;
    public int i2;
    public Object l0;
    public boolean z1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS1S0111000_40 aRunnableS1S0111000_40) {
        String str;
        C13ZJ c13zj = (C13ZJ) aRunnableS1S0111000_40.l0;
        boolean z = aRunnableS1S0111000_40.z1;
        int i = aRunnableS1S0111000_40.i2;
        InterfaceC20097713dc interfaceC20097713dc = c13zj.f4101t;
        if (z) {
            str = c13zj.f;
        } else {
            str = c13zj.e;
        }
        interfaceC20097713dc.LIZ(i, str);
    }

    public static final void run$1(ARunnableS1S0111000_40 aRunnableS1S0111000_40) {
        C138Z c138z = (C138Z) aRunnableS1S0111000_40.l0;
        boolean z = aRunnableS1S0111000_40.z1;
        int i = aRunnableS1S0111000_40.i2;
        if (!c138z.LJFF.isEmpty()) {
            if (C200039138o.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HARService.onPredictResultChanged real in success:");
                sb.append(z);
                sb.append(" errCode:");
                sb.append(i);
                sb.append(" lastResult:");
                sb.append(c138z.LJII());
                StringBuilderCache.release(sb);
            }
            synchronized (c138z.LJFF) {
                for (int i2 = 0; i2 < c138z.LJFF.size(); i2++) {
                    InterfaceC200037138m interfaceC200037138m = c138z.LJFF.get(i2);
                    if (interfaceC200037138m != null) {
                        interfaceC200037138m.LIZ(i, c138z.LJII(), z);
                    }
                }
            }
        }
    }

    public ARunnableS1S0111000_40(Object obj, boolean z, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.z1 = z;
        this.i2 = i;
    }
}
