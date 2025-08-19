package X;

import Y.AObjectS521S0100000_43;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.16fw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20876516fw extends C20876016fr {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final InterfaceC20896516jA f;
    public final InterfaceC1487320ohL g;
    public final InterfaceC20901816k1 h;
    public int i;
    public final C951570alE j;
    public final C951570alE k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C20942416qZ f4302m;
    public final UnexpectedFrameMonitor n;

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, o[1]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.j.LIZ(this, o[0]);
    }

    public final C20925316no dl1() {
        return (C20925316no) this.l.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C20876516fw.class, "forbidInvite", "getForbidInvite()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C20876516fw.class, "forbidApply", "getForbidApply()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        o = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C20876516fw(InterfaceC20896516jA interfaceC20896516jA, InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC20901816k1 interfaceC20901816k1) {
        super(interfaceC20901816k1);
        this.f = interfaceC20896516jA;
        this.g = interfaceC1487320ohL;
        this.h = interfaceC20901816k1;
        Boolean bool = Boolean.FALSE;
        this.j = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 186));
        this.f4302m = new C20942416qZ(interfaceC20901816k1);
        this.n = new UnexpectedFrameMonitor(interfaceC20896516jA, interfaceC1487320ohL, interfaceC20901816k1);
    }
}
