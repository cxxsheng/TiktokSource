package X;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0nv9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457440nv9 extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE e;
    public final C951570alE b = C1606420rnR.LIZ(this, CollectionsKt__CollectionsKt.emptyList(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606420rnR.LIZ(this, CollectionsKt__CollectionsKt.emptyList(), AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE f = C1606420rnR.LIZ(this, 0, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<Integer> Zk1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, g[4]);
    }

    public final InterfaceC1162204Zt<List<AbstractC1587520rIx<?>>> al1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, g[0]);
    }

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, g[2]);
    }

    public final InterfaceC1162204Zt<Integer> getState() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, g[3]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1457440nv9.class, "uniMsgList", "getUniMsgList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1457440nv9.class, "giftMsgList", "getGiftMsgList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1457440nv9.class, "isRemindShow", "isRemindShow()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1457440nv9.class, "state", "getState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C1457440nv9.class, "panelMaxHeight", "getPanelMaxHeight()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public C1457440nv9(int i) {
        this.e = C1606420rnR.LIZ(this, Integer.valueOf(i), AFLambdaS390S0000000_32.get$arr$(332));
    }
}
