package X;

import com.bytedance.live.datacontext.ConstantKt;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Q1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C667990Q1y extends C1627510sLS implements C0Q32 {
    public static final C668000Q1z h;
    public static final /* synthetic */ KProperty<Object>[] i;
    public final C951570alE b = ConstantKt.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(328));
    public final C951570alE c = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE d = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public C667900Q1p e;
    public int f;
    public List<C0Q36> g;

    public final InterfaceC1702406ep<InterfaceC314510CEk> Zk1() {
        return (InterfaceC1702406ep) this.c.LIZ(this, i[1]);
    }

    public final InterfaceC1162704Zy<InterfaceC314510CEk> al1() {
        return (InterfaceC1162704Zy) this.d.LIZ(this, i[2]);
    }

    public final InterfaceC1702306eo<Boolean> bl1() {
        return (InterfaceC1702306eo) this.b.LIZ(this, i[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C667990Q1y.class, "isFeed", "isFeed()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C667990Q1y.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C667990Q1y.class, "serviceMutable", "getServiceMutable()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        h = new C668000Q1z();
    }
}
