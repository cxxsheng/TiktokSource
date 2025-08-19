package X;

import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0BV6, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BV6 extends C1627510sLS {
    public static final C0BSZ e;
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, C294920BaR.LJII(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, C294920BaR.LJIIJ(), AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<C294900BaP> Zk1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, f[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0BV6.class, "multiService", "getMultiService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0BV6.class, "paidInteractAudienceConfig", "getPaidInteractAudienceConfig()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C0BV6.class, "paidVideoTalkConfig", "getPaidVideoTalkConfig()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        e = new C0BSZ();
    }
}
