package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06Xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1666406Xr extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C951570alE b = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE c = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final Map<String, Boolean> d = new LinkedHashMap();
    public final C951570alE e = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1616790s4A<String> Zk1() {
        return (InterfaceC1616790s4A) this.c.LIZ(this, f[1]);
    }

    public final InterfaceC1616790s4A<C1665706Xk> al1() {
        return (InterfaceC1616790s4A) this.b.LIZ(this, f[0]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, f[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1666406Xr.class, "mShowPlayerTipEvent", "getMShowPlayerTipEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1666406Xr.class, "mHidePlayerTipEvent", "getMHidePlayerTipEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1666406Xr.class, "isTipsShowing", "isTipsShowing()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final boolean bl1() {
        Iterator it = ((LinkedHashMap) this.d).entrySet().iterator();
        while (it.hasNext()) {
            if (((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
