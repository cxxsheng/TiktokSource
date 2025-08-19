package X;

import com.bytedance.android.live.liveinteract.voicechat.interactacting.InteractActingStatus;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0BTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293080BTz extends C1627510sLS implements InterfaceC293070BTy {
    public static final C293060BTx e;
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C951570alE b = C1606420rnR.LIZ(this, InteractActingStatus.UNKNOWN, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE d = C1606420rnR.LIZ(this, 0L, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<InteractActingStatus> Zk1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C293080BTz.class, "status", "getStatus()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C293080BTz.class, "openSource", "getOpenSource()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C293080BTz.class, "startTime", "getStartTime()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        e = new C293060BTx();
    }
}
