package X;

import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.16fq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20875916fq extends C1627510sLS {
    public static final C20863516dq k;
    public static final /* synthetic */ KProperty<Object>[] l;
    public final InterfaceC20896516jA b;
    public final InterfaceC20901816k1 c;
    public int i;
    public final C951570alE d = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE e = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE f = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final long g = System.currentTimeMillis();
    public final C951570alE h = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE j = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    public final InterfaceC1702406ep<C20870516ey> Zk1() {
        return (InterfaceC1702406ep) this.h.LIZ(this, l[3]);
    }

    public final InterfaceC1702406ep<AnchorLinkUserCenterV2> al1() {
        return (InterfaceC1702406ep) this.e.LIZ(this, l[1]);
    }

    public final InterfaceC1702406ep<InterfaceC20887716hk> bl1() {
        return (InterfaceC1702406ep) this.d.LIZ(this, l[0]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, l[2]);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.16dq] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20875916fq.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20875916fq.class, "linkUserCenter", "getLinkUserCenter()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C20875916fq.class, "isAppBackground", "isAppBackground()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C20875916fq.class, "enterRoomLinkInfo", "getEnterRoomLinkInfo()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C20875916fq.class, "seiProvider", "getSeiProvider()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl5);
        l = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        k = new Object() { // from class: X.16dq
        };
    }

    public C20875916fq(InterfaceC20896516jA interfaceC20896516jA, InterfaceC20901816k1 interfaceC20901816k1) {
        this.b = interfaceC20896516jA;
        this.c = interfaceC20901816k1;
    }
}
