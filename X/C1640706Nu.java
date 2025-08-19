package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.06Nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1640706Nu extends C1627510sLS {
    public static final C1629006Jh c;
    public static final /* synthetic */ KProperty<Object>[] d;
    public final C951570alE b = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<Boolean> Zk1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1640706Nu.class, "castScreenPlaying", "getCastScreenPlaying()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
        c = new C1629006Jh();
    }

    public C1640706Nu() {
        C183Q.LIZ("CastScreenConnectDataContext", this);
    }

    public final boolean al1(DataCenter dataCenter) {
        Boolean value;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        C1641006Nx.h.getClass();
        C1641006Nx c1641006NxLIZIZ = C06HH.LIZIZ(dataCenter);
        if (c1641006NxLIZIZ != null && (interfaceC1162204ZtZk1 = c1641006NxLIZIZ.Zk1()) != null) {
            value = interfaceC1162204ZtZk1.getValue();
        } else {
            value = null;
        }
        boolean zBooleanValue = Zk1().getValue().booleanValue();
        if (Intrinsics.areEqual(value, Boolean.TRUE) && !zBooleanValue) {
            return true;
        }
        return false;
    }
}
