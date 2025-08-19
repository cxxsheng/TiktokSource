package Y;

import X.C1662600tG3;
import X.C1662670tGA;
import X.C1664120tIV;
import X.InterfaceC20091213cZ;
import androidx.lifecycle.Observer;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.Unit;

/* loaded from: classes28.dex */
public class AObserverS101S0101000_33 implements Observer {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS101S0101000_33 aObserverS101S0101000_33, Object obj) {
        int iHashCode;
        InterfaceC20091213cZ interfaceC20091213cZ;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH-");
        WeakReference<InterfaceC20091213cZ> weakReference = ((C1662600tG3) aObserverS101S0101000_33.l0).n.o;
        if (weakReference != null && (interfaceC20091213cZ = weakReference.get()) != null) {
            iHashCode = interfaceC20091213cZ.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append("  renderFirstFrame, position: ");
        sb.append(aObserverS101S0101000_33.i1);
        sb.append(", videoId: ");
        sb.append(((C1662600tG3) aObserverS101S0101000_33.l0).LJI());
        c1664120tIV.LIZ("horizon_video", StringBuilderCache.release(sb));
        C1662670tGA.bl1(((C1662600tG3) aObserverS101S0101000_33.l0).n, Unit.INSTANCE);
    }

    public static final void onChanged$1(AObserverS101S0101000_33 aObserverS101S0101000_33, Object obj) {
        int iHashCode;
        InterfaceC20091213cZ interfaceC20091213cZ;
        C1664120tIV c1664120tIV = C1664120tIV.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH-");
        WeakReference<InterfaceC20091213cZ> weakReference = ((C1662600tG3) aObserverS101S0101000_33.l0).n.o;
        if (weakReference != null && (interfaceC20091213cZ = weakReference.get()) != null) {
            iHashCode = interfaceC20091213cZ.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(" startPlay, position: ");
        sb.append(aObserverS101S0101000_33.i1);
        sb.append(", videoId: ");
        sb.append(((C1662600tG3) aObserverS101S0101000_33.l0).LJI());
        c1664120tIV.LIZ("horizon_video", StringBuilderCache.release(sb));
        C1662670tGA.cl1(((C1662600tG3) aObserverS101S0101000_33.l0).n, Unit.INSTANCE);
    }

    public AObserverS101S0101000_33(C1662600tG3 c1662600tG3, int i, int i2) {
        this.$t = i2;
        this.l0 = c1662600tG3;
        this.i1 = i;
    }
}
