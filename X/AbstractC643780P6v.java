package X;

import java.util.Map;

/* renamed from: X.0P6v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC643780P6v implements InterfaceC406280Fpf {
    public final Object a;

    public abstract long LIZIZ(Map<String, ? extends InterfaceC627970OdM> map, int i);

    @Override // X.InterfaceC406280Fpf
    public Object LIZ() {
        return this.a;
    }

    public AbstractC643780P6v() {
        Object objLIZ;
        C0P6F factory = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory();
        this.a = (!InterfaceC631890Ojg.class.isAssignableFrom(factory.getClass()) || (objLIZ = factory.LIZ(this)) == null) ? new Object() : objLIZ;
    }
}
