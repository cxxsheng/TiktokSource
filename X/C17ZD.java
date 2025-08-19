package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17ZD, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ZD extends MVIState<C17ZD> {
    public static final /* synthetic */ KProperty<Object>[] LJI;
    public final ReadOnlyProperty LIZ;
    public final ReadOnlyProperty LIZIZ;
    public final ReadOnlyProperty LIZJ;
    public final ReadOnlyProperty LIZLLL;
    public final ReadOnlyProperty LJ;
    public final ReadOnlyProperty LJFF;

    public final InterfaceC21118517ds<C17ZD, Boolean> getShow() {
        return (InterfaceC21118517ds) this.LIZ.getValue(this, LJI[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C17ZD.class, "show", "getShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C17ZD.class, "showLog", "getShowLog()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C17ZD.class, "leftLiveFansClubIconState", "getLeftLiveFansClubIconState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C17ZD.class, "leftEcomFansClubIconState", "getLeftEcomFansClubIconState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C17ZD.class, "rightVipIconState", "getRightVipIconState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C17ZD.class, "rightCommonVipIconState", "getRightCommonVipIconState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        LJI = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public C17ZD() {
        Boolean bool = Boolean.FALSE;
        C21116717da c21116717da = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = LJI;
        this.LIZ = c21116717da.LIZ(kPropertyArr[0]);
        this.LIZIZ = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.LIZJ = new C21116717da(new SubStatePropertyImpl(C17Z9.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.LIZLLL = new C21116717da(new SubStatePropertyImpl(C17Z8.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.LJ = new C21116717da(new SubStatePropertyImpl(C17ZA.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.LJFF = new C21116717da(new SubStatePropertyImpl(C17ZF.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
    }
}
