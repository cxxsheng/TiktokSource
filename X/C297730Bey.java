package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Bey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C297730Bey extends C1627510sLS implements InterfaceC294680Ba3 {
    public static final C0BZ6 h;
    public static final /* synthetic */ KProperty<Object>[] i;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;

    public final InterfaceC1162204Zt<Integer> Zk1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, i[5]);
    }

    @Override // X.InterfaceC294680Ba3
    public final InterfaceC1162204Zt<Integer> ae1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, i[6]);
    }

    public final InterfaceC1702406ep<InterfaceC294910BaQ> al1() {
        return (InterfaceC1702406ep) this.b.LIZ(this, i[0]);
    }

    @Override // X.InterfaceC294680Ba3
    public final InterfaceC1162204Zt<Boolean> dR() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, i[1]);
    }

    @Override // X.InterfaceC294680Ba3
    public final IImageModel HA0() {
        return (IImageModel) ((InterfaceC1162304Zu) this.e.LIZ(this, i[3])).getValue();
    }

    @Override // X.InterfaceC294680Ba3
    public final InterfaceC294910BaQ getWidget() {
        InterfaceC1702406ep<InterfaceC294910BaQ> interfaceC1702406epAl1;
        h.getClass();
        C297730Bey c297730BeyLIZ = C0BZ6.LIZ();
        if (c297730BeyLIZ != null && (interfaceC1702406epAl1 = c297730BeyLIZ.al1()) != null) {
            return interfaceC1702406epAl1.getValue();
        }
        return null;
    }

    public C297730Bey() {
        Boolean bool = Boolean.FALSE;
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.e = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C297730Bey.class, "widget", "getWidget()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C297730Bey.class, "refreshWaitingUserList", "getRefreshWaitingUserList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C297730Bey.class, "isAnonymous", "isAnonymous()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C297730Bey.class, "anonymousGuestImageModel", "getAnonymousGuestImageModel()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C297730Bey.class, "lastSize", "getLastSize()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C297730Bey.class, "discountMode", "getDiscountMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C297730Bey.class, "paidQueueState", "getPaidQueueState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
        h = new C0BZ6();
    }

    @Override // X.InterfaceC294680Ba3
    public final void bv(int i2) {
        ae1().setValue(Integer.valueOf(i2));
    }
}
