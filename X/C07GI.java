package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import java.util.Iterator;
import java.util.PriorityQueue;

/* renamed from: X.07GI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07GI extends C07GG {
    public final PropertyOwner<C1873007Fd> a;
    public final PropertyOwner b;
    public final PriorityQueue<C07GG> c;

    public C07GI() {
        PropertyOwner<C1873007Fd> propertyOwner = new PropertyOwner<>(new C1873007Fd(0, 6));
        this.a = propertyOwner;
        this.b = propertyOwner;
        this.c = new PriorityQueue<>();
    }

    @Override // X.C07GG
    public final C1873007Fd LIZIZ() {
        Iterator<C07GG> it = this.c.iterator();
        C1873007Fd c1873007Fd = null;
        while (it.hasNext()) {
            C1873007Fd c1873007FdLIZIZ = it.next().LIZIZ();
            int i = 0;
            if (c1873007FdLIZIZ.LIZ != 3 && !c1873007FdLIZIZ.LIZIZ()) {
                int i2 = c1873007FdLIZIZ.LIZ;
                if (c1873007Fd != null) {
                    i = c1873007Fd.LIZ;
                }
                if (i2 >= i) {
                    c1873007Fd = c1873007FdLIZIZ;
                }
            } else {
                return c1873007FdLIZIZ;
            }
        }
        if (c1873007Fd == null) {
            return C1873007Fd.LJ;
        }
        return c1873007Fd;
    }
}
