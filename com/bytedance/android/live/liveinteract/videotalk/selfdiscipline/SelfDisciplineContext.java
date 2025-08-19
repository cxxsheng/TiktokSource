package com.bytedance.android.live.liveinteract.videotalk.selfdiscipline;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C311330C2e;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC300090Bim;
import com.bytedance.live.datacontext.ConstantKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes52.dex */
public final class SelfDisciplineContext extends C1627510sLS implements InterfaceC300090Bim {
    public static final C311330C2e i;
    public static final /* synthetic */ KProperty<Object>[] j;
    public static boolean k;
    public static String l;
    public final C951570alE b = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
    public final C951570alE c = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE e = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(10));
    public final C951570alE g = C1606420rnR.LIZ(this, 600L, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE h = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<String> Zk1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, j[1]);
    }

    public final InterfaceC1162204Zt<Long> al1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, j[4]);
    }

    public final InterfaceC1162204Zt<Integer> bl1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, j[2]);
    }

    public final InterfaceC1162204Zt<Boolean> cl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, j[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SelfDisciplineContext.class, "service", "getService()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SelfDisciplineContext.class, "currentTarget", "getCurrentTarget()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SelfDisciplineContext.class, "status", "getStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(SelfDisciplineContext.class, "isLeaving", "isLeaving()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(SelfDisciplineContext.class, "currentTargetDuration", "getCurrentTargetDuration()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(SelfDisciplineContext.class, "lastPunchStatus", "getLastPunchStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
        i = new C311330C2e();
        l = "null";
    }
}
