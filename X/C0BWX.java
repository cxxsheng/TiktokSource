package X;

import X.AbstractC293330BUy;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;

/* renamed from: X.0BWX, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BWX<V extends AbstractC293330BUy> extends C309550By2 {
    public final V LIZIZ;

    public final <R> InterfaceC1631180sRN<R> LIZJ() {
        C1634400sWZ c1634400sWZLIZJ = C1634400sWZ.LIZJ(this.LIZIZ.c.getLifecycleOwner(), Lifecycle.Event.ON_DESTROY);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        return C1634230sWI.LIZ(c1634400sWZLIZJ, new C945080aal());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0BWX(V v) {
        this.LIZIZ = v;
        this.LIZ = v;
    }
}
