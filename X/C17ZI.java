package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17ZI, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ZI extends MVIState<C17ZI> {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public final ReadOnlyProperty LIZ;
    public final ReadOnlyProperty LIZIZ;
    public final ReadOnlyProperty LIZJ;
    public final ReadOnlyProperty LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C17ZI.class, "followIconState", "getFollowIconState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C17ZI.class, "singleEntranceState", "getSingleEntranceState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C17ZI.class, "doubleEntranceState", "getDoubleEntranceState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C17ZI.class, "tipState", "getTipState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        LJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public C17ZI() {
        C21116717da c21116717da = new C21116717da(new SubStatePropertyImpl(C17ZC.class, null, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = LJ;
        this.LIZ = c21116717da.LIZ(kPropertyArr[0]);
        this.LIZIZ = new C21116717da(new SubStatePropertyImpl(C17ZE.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.LIZJ = new C21116717da(new SubStatePropertyImpl(C17ZD.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.LIZLLL = new C21116717da(new SubStatePropertyImpl(C17Z5.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
    }
}
