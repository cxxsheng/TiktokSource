package X;

import com.bytedance.live.datacontext.ConstantKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0Bib, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299980Bib extends C1627510sLS implements C0BS0 {
    public static final C299990Bic d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    @JvmStatic
    public static final C299980Bib Zk1() {
        d.getClass();
        return C299990Bic.LIZ();
    }

    @Override // X.C0BS0
    public final InterfaceC1162204Zt<Boolean> isOpen() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, e[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C299980Bib.class, "widget", "getWidget()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C299980Bib.class, "isOpen", "isOpen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        d = new C299990Bic();
    }
}
