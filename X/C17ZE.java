package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17ZE, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ZE extends MVIState<C17ZE> {
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public final ReadOnlyProperty LIZ;
    public final ReadOnlyProperty LIZIZ;
    public final ReadOnlyProperty LIZJ;
    public final ReadOnlyProperty LIZLLL;
    public final ReadOnlyProperty LJ;
    public final ReadOnlyProperty LJFF;

    public final InterfaceC21118517ds<C17ZE, Boolean> getShow() {
        return (InterfaceC21118517ds) this.LIZ.getValue(this, LJI[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C17ZE.class, "show", "getShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C17ZE.class, "showLog", "getShowLog()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C17ZE.class, "liveFansClubIconState", "getLiveFansClubIconState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C17ZE.class, "ecomFansClubIconState", "getEcomFansClubIconState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C17ZE.class, "singleVipIconState", "getSingleVipIconState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C17ZE.class, "singleCommonVipState", "getSingleCommonVipState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        LJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public C17ZE() {
        Boolean bool = Boolean.FALSE;
        C21116717da c21116717da = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = LJI;
        this.LIZ = c21116717da.LIZ(kPropertyArr[0]);
        this.LIZIZ = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.LIZJ = new C21116717da(new SubStatePropertyImpl(C17Z7.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.LIZLLL = new C21116717da(new SubStatePropertyImpl(C17Z6.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.LJ = new C21116717da(new SubStatePropertyImpl(C17ZB.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.LJFF = new C21116717da(new SubStatePropertyImpl(C17ZG.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
    }
}
