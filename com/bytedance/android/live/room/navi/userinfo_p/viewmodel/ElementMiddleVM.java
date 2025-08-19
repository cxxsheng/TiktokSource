package com.bytedance.android.live.room.navi.userinfo_p.viewmodel;

import X.AbstractC1606500rnZ;
import X.C1606420rnR;
import X.C1606450rnU;
import X.C1611980rwP;
import X.C1688206cX;
import X.C1697206dz;
import X.C1697306e0;
import X.C1697406e1;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1616790s4A;
import X.InterfaceC1697506e2;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class ElementMiddleVM extends AbstractC1606500rnZ {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final C951570alE b = C1606420rnR.LIZ(this, Float.valueOf(0.0f), AFLambdaS390S0000000_32.get$arr$(63));
    public final C951570alE c = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(57));
    public final C951570alE d = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(58));
    public final C951570alE e = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(59));
    public final C951570alE f = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(60));
    public final C951570alE g = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(62));
    public final C951570alE h = C1606420rnR.LIZ(this, -1, AFLambdaS390S0000000_32.get$arr$(61));
    public final C951570alE i = C1606420rnR.LIZ(this, -1, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE j = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(54));
    public final C951570alE k = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(56));
    public final C951570alE l = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(64));

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f6170m = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(55));

    public final InterfaceC1616790s4A<C1611980rwP> Zk1() {
        return (InterfaceC1616790s4A) this.f.LIZ(this, n[4]);
    }

    public final InterfaceC1162204Zt<Integer> al1() {
        return (InterfaceC1162204Zt) this.h.LIZ(this, n[6]);
    }

    public final InterfaceC1162204Zt<Integer> bl1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, n[5]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ElementMiddleVM.class, "userNameLayoutRightMarginDP", "getUserNameLayoutRightMarginDP()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ElementMiddleVM.class, "onFollowCanceled", "getOnFollowCanceled()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ElementMiddleVM.class, "onFollowSuccess", "getOnFollowSuccess()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ElementMiddleVM.class, "renderEmpty", "getRenderEmpty()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(ElementMiddleVM.class, "showProfileViewAnim", "getShowProfileViewAnim()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(ElementMiddleVM.class, "userNameLayoutMaxWidthPx", "getUserNameLayoutMaxWidthPx()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(ElementMiddleVM.class, "userNameLayoutCurWidthPx", "getUserNameLayoutCurWidthPx()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(ElementMiddleVM.class, "dslLabelWidth", "getDslLabelWidth()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(ElementMiddleVM.class, "appointmentMessage", "getAppointmentMessage()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(ElementMiddleVM.class, "isAppointmentShowing", "isAppointmentShowing()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(ElementMiddleVM.class, "userNameViewVisibility", "getUserNameViewVisibility()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(ElementMiddleVM.class, "changeHeightWhenEmpty", "getChangeHeightWhenEmpty()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl12);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12};
    }

    public final void cl1(InterfaceC1697506e2 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C1697206dz) {
            if (!((C1697206dz) action).LIZ && !C1688206cX.LIZ()) {
                ((InterfaceC1162304Zu) this.l.LIZ(this, n[10])).setValue(0);
            }
            ((InterfaceC1162304Zu) this.b.LIZ(this, n[0])).setValue(Float.valueOf(4.0f));
        }
        if (action instanceof C1697306e0) {
            ((InterfaceC1616790s4A) this.c.LIZ(this, n[1])).LIZ(Unit.INSTANCE);
        }
        if (action instanceof C1697406e1) {
            ((InterfaceC1616790s4A) this.d.LIZ(this, n[2])).LIZ(Unit.INSTANCE);
        }
    }
}
