package X;

import com.bytedance.android.livesdk.chatroom.model.interact.EnlargeGuestInfo;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0BjS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300510BjS extends C1627510sLS {
    public static final C309300Bxd d;
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c = C1606420rnR.LIZ(this, C21248617yr.LIZLLL(EnlargeGuestInfo.class), AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<EnlargeGuestInfo> Zk1() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, e[1]);
    }

    public final InterfaceC1162204Zt<Boolean> al1() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C300510BjS.class, "isCPositionOpen", "isCPositionOpen()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C300510BjS.class, "enlargeGuestInfo", "getEnlargeGuestInfo()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        d = new C309300Bxd();
    }
}
