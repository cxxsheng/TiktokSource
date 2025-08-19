package X;

import java.util.List;
import kotlin.Pair;

/* renamed from: X.0P6x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC643800P6x implements InterfaceC406280Fpf {
    public final Object a;

    public abstract void LIZIZ(int i, int i2, List<Pair<Integer, Integer>> list);

    @Override // X.InterfaceC406280Fpf
    public Object LIZ() {
        return this.a;
    }

    public AbstractC643800P6x() {
        Object objLJI;
        C0P6F factory = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory();
        this.a = (!InterfaceC631890Ojg.class.isAssignableFrom(factory.getClass()) || (objLJI = factory.LJI(this)) == null) ? new Object() : objLJI;
    }
}
