package X;

import com.bytedance.android.anya.MVIState;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17Z5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17Z5 extends MVIState<C17Z5> {
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public final ReadOnlyProperty LIZ;
    public final ReadOnlyProperty LIZIZ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C17Z5.class, "show", "getShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C17Z5.class, "tip", "getTip()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        LIZJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public C17Z5() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = LIZJ;
        this.LIZ = c21116717da.LIZ(kPropertyArr[0]);
        this.LIZIZ = new C21116717da(new C21117417dh(new C1637050saq("", ""), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
    }
}
