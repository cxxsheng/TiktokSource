package X;

import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0rwk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612190rwk extends AbstractC1606500rnZ {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C951570alE b = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final C951570alE d;
    public final InterfaceC1162204Zt<? extends C1612540rxJ> e;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1612190rwk.class, "showProfile", "getShowProfile()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1612190rwk.class, "containerContentDescription", "getContainerContentDescription()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1612190rwk.class, "_anchorContentDesc", "get_anchorContentDesc()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public C1612190rwk() {
        C951570alE c951570alELIZ = C1606420rnR.LIZ(this, new C1612540rxJ(), AFLambdaS390S0000000_32.get$arr$(332));
        this.d = c951570alELIZ;
        this.e = (InterfaceC1162204Zt) c951570alELIZ.LIZ(this, f[2]);
    }

    public static void Zk1(C1612190rwk c1612190rwk, String str, String str2, int i) {
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        C951570alE c951570alE = c1612190rwk.d;
        KProperty<?>[] kPropertyArr = f;
        C1612540rxJ c1612540rxJ = (C1612540rxJ) ((InterfaceC1162304Zu) c951570alE.LIZ(c1612190rwk, kPropertyArr[2])).getValue();
        if (str != null && str.length() > 0) {
            c1612540rxJ.getClass();
            c1612540rxJ.LIZ = str;
        }
        if (str2 != null && str2.length() > 0) {
            c1612540rxJ.getClass();
            c1612540rxJ.LIZIZ = str2;
        }
        ((InterfaceC1162304Zu) c1612190rwk.d.LIZ(c1612190rwk, kPropertyArr[2])).setValue(c1612540rxJ);
    }
}
