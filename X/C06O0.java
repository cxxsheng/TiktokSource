package X;

import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06O0, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06O0 extends C1627510sLS {
    public static final C06O1 d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1702406ep<InterfaceC1526405rX> Zk1() {
        return (InterfaceC1702406ep) this.b.LIZ(this, e[0]);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.06O1] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C06O0.class, "commentService", "getCommentService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C06O0.class, "interactionRootView", "getInteractionRootView()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        d = new Object() { // from class: X.06O1
        };
    }
}
