package X;

import com.bytedance.android.livesdk.chatroom.model.interact.ILinkScreenCastInfo;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0C24, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C24 extends C1627510sLS implements C0C2A {
    public static final C0C26 d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));

    public final InterfaceC1162704Zy<ILinkScreenCastInfo> Zk1() {
        return (InterfaceC1162704Zy) this.b.LIZ(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0C24.class, "mLinkCastInfo", "getMLinkCastInfo()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0C24.class, "mCurrentScreenType", "getMCurrentScreenType()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        d = new C0C26();
    }
}
