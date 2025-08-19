package X;

import android.view.ViewGroup;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QFP, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QFP extends C1627510sLS {
    public static final C0QFO f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE b;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;

    public final InterfaceC1162204Zt<Boolean> Zk1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, g[1]);
    }

    public final InterfaceC1162704Zy<ViewGroup> al1() {
        return (InterfaceC1162704Zy) this.d.LIZ(this, g[2]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0QFP.class, "xplayRunning", "getXplayRunning()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0QFP.class, "clearScreen", "getClearScreen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0QFP.class, "interactPlayContainer", "getInteractPlayContainer()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C0QFP.class, "openGameMoreDialog", "getOpenGameMoreDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C0QFP.class, "openPerfDetect", "getOpenPerfDetect()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        f = new C0QFO();
    }

    public C0QFP() {
        Boolean bool = Boolean.FALSE;
        this.b = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.c = C1606420rnR.LIZ(this, Boolean.TRUE, AFLambdaS390S0000000_32.get$arr$(332));
        this.d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }
}
