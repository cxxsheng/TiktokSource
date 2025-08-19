package X;

import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06Xs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1666506Xs extends C1627510sLS implements C04WA {
    public static final C1556005wJ i;
    public static final /* synthetic */ KProperty<Object>[] j;
    public final C951570alE b;
    public final InterfaceC1162704Zy<? extends InterfaceC1117404In> c;
    public final InterfaceC1162204Zt<? extends Boolean> d;
    public final C951570alE e;
    public final InterfaceC1616790s4A<Long> f;
    public final C951570alE g;
    public final InterfaceC1616790s4A<Long> h;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1666506Xs.class, "_roomListener", "get_roomListener()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1666506Xs.class, "_isHideViewsOnClearScreen", "get_isHideViewsOnClearScreen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1666506Xs.class, "_onRoomForegroundEvent", "get_onRoomForegroundEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1666506Xs.class, "_onRoomBackgroundEvent", "get_onRoomBackgroundEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        i = new C1556005wJ();
    }

    public C1666506Xs() {
        C951570alE c951570alELIZIZ = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.b = c951570alELIZIZ;
        KProperty<?>[] kPropertyArr = j;
        this.c = (InterfaceC1162704Zy) c951570alELIZIZ.LIZ(this, kPropertyArr[0]);
        this.d = (InterfaceC1162204Zt) C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332)).LIZ(this, kPropertyArr[1]);
        C951570alE c951570alELIZ = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.e = c951570alELIZ;
        this.f = (InterfaceC1616790s4A) c951570alELIZ.LIZ(this, kPropertyArr[2]);
        C951570alE c951570alELIZ2 = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.g = c951570alELIZ2;
        this.h = (InterfaceC1616790s4A) c951570alELIZ2.LIZ(this, kPropertyArr[3]);
    }

    @Override // X.C04WA
    public final void ey(InterfaceC1117404In listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((InterfaceC1162304Zu) this.b.LIZ(this, j[0])).setValue(listener);
    }
}
