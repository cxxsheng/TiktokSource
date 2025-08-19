package X;

import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0C3T, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C3T extends C1627510sLS implements InterfaceC311660C3l {
    public static final C0C3S d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<Boolean> Zk1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, e[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0C3T.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0C3T.class, "isStageShowing", "isStageShowing()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        d = new C0C3S();
    }
}
