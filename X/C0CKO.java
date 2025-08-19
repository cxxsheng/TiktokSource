package X;

import com.bytedance.android.live.liveinteract.animation.InteractAnimationController;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0CKO, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CKO extends C1627510sLS {
    public static final C0CKP c;
    public static final /* synthetic */ KProperty<Object>[] d;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));

    public final InterfaceC1702406ep<InteractAnimationController> Zk1() {
        return (InterfaceC1702406ep) this.b.LIZ(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0CKO.class, "controller", "getController()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
        c = new C0CKP();
    }
}
