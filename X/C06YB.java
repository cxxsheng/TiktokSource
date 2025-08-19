package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06YB, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06YB extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] l;
    public boolean b = true;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final List<C06YQ> f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;

    public final InterfaceC1616790s4A<Boolean> Zk1() {
        return (InterfaceC1616790s4A) this.i.LIZ(this, l[5]);
    }

    public final InterfaceC1162204Zt<Long> al1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, l[6]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, l[7]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, l[1]);
    }

    public final InterfaceC1162204Zt<Boolean> dl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, l[2]);
    }

    public final InterfaceC1616790s4A<Unit> el1() {
        return (InterfaceC1616790s4A) this.g.LIZ(this, l[3]);
    }

    public final InterfaceC1162204Zt<Boolean> fl1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, l[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C06YB.class, "isLocked", "isLocked()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C06YB.class, "playerViewVisible", "getPlayerViewVisible()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C06YB.class, "playerViewVisibleTriggeredByUser", "getPlayerViewVisibleTriggeredByUser()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C06YB.class, "resetHideTaskEvent", "getResetHideTaskEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C06YB.class, "autoHideTaskEnable", "getAutoHideTaskEnable()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C06YB.class, "controlAnimEndEvent", "getControlAnimEndEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C06YB.class, "customAnimDuration", "getCustomAnimDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C06YB.class, "playerViewIsInZoom", "getPlayerViewIsInZoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8};
    }

    public C06YB() {
        Boolean bool = Boolean.FALSE;
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        Boolean bool2 = Boolean.TRUE;
        this.d = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.e = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = new ArrayList();
        this.g = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.h = C1606420rnR.LIZ(this, bool2, AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.j = C1606420rnR.LIZ(this, -1L, AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }
}
