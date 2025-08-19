package X;

import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0rwl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612200rwl extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final C951570alE b;
    public final InterfaceC1162204Zt<? extends C1612540rxJ> c;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1612200rwl.class, "_anchorContentDesc", "get_anchorContentDesc()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1612200rwl.class, "showProfile", "getShowProfile()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C1612200rwl() {
        C951570alE c951570alELIZ = C1606420rnR.LIZ(this, new C1612540rxJ(), AFLambdaS390S0000000_32.get$arr$(332));
        this.b = c951570alELIZ;
        this.c = (InterfaceC1162204Zt) c951570alELIZ.LIZ(this, d[0]);
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    }

    public static void Zk1(C1612200rwl c1612200rwl, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        C951570alE c951570alE = c1612200rwl.b;
        KProperty<?>[] kPropertyArr = d;
        C1612540rxJ c1612540rxJ = (C1612540rxJ) ((InterfaceC1162304Zu) c951570alE.LIZ(c1612200rwl, kPropertyArr[0])).getValue();
        if (str != null && str.length() > 0) {
            c1612540rxJ.getClass();
            c1612540rxJ.LIZ = str;
        }
        if (str2 != null && str2.length() > 0) {
            c1612540rxJ.getClass();
            c1612540rxJ.LIZIZ = str2;
        }
        ((InterfaceC1162304Zu) c1612200rwl.b.LIZ(c1612200rwl, kPropertyArr[0])).setValue(c1612540rxJ);
    }
}
