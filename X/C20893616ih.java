package X;

import Y.AObjectS134S0000000_43;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.16ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20893616ih extends C1627510sLS implements InterfaceC20971916vK, InterfaceC20974216vh {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C951570alE b = C1606420rnR.LIZIZ(this, new AObjectS134S0000000_43(288));
    public final C951570alE c = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, Boolean.TRUE, new AObjectS134S0000000_43(289));
    public final C951570alE e = C1606450rnU.LIZ(this, new AObjectS134S0000000_43(290));

    @Override // X.InterfaceC20974216vh
    public final void Kd() {
    }

    @Override // X.InterfaceC20971916vK
    public final InterfaceC1616790s4A<Integer> Bt0() {
        return (InterfaceC1616790s4A) this.e.LIZ(this, f[3]);
    }

    @Override // X.InterfaceC20971916vK
    public final InterfaceC1162204Zt<Boolean> La() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, f[2]);
    }

    @Override // X.InterfaceC20971916vK
    public final InterfaceC1162704Zy<C20971816vJ> cd() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, f[0]);
    }

    @Override // X.InterfaceC20971916vK
    public final InterfaceC1162204Zt<Long> getChannelId() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, f[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20893616ih.class, "windowStatus", "getWindowStatus()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20893616ih.class, "channelId", "getChannelId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20893616ih.class, "changeScreenEvent", "getChangeScreenEvent()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20893616ih.class, "refreshWidgetEvent", "getRefreshWidgetEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }
}
