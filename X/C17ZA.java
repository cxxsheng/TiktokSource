package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mvistate.EntranceAnimState;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17ZA, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ZA extends MVIState<C17ZA> {
    public static final /* synthetic */ KProperty<Object>[] LJFF;
    public final ReadOnlyProperty LIZ;
    public final ReadOnlyProperty LIZIZ;
    public final ReadOnlyProperty LIZJ;
    public final ReadOnlyProperty LIZLLL;
    public final ReadOnlyProperty LJ;

    public final InterfaceC21118517ds<C17ZA, EntranceAnimState> LIZ() {
        return (InterfaceC21118517ds) this.LJ.getValue(this, LJFF[4]);
    }

    public final InterfaceC21118517ds<C17ZA, Integer> LIZIZ() {
        return (InterfaceC21118517ds) this.LIZLLL.getValue(this, LJFF[3]);
    }

    public final InterfaceC21118517ds<C17ZA, Integer> LIZJ() {
        return (InterfaceC21118517ds) this.LIZIZ.getValue(this, LJFF[1]);
    }

    public final InterfaceC21118517ds<C17ZA, Boolean> getShow() {
        return (InterfaceC21118517ds) this.LIZ.getValue(this, LJFF[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C17ZA.class, "show", "getShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C17ZA.class, "iconRes", "getIconRes()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C17ZA.class, "showIcon", "getShowIcon()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C17ZA.class, "backgroundRes", "getBackgroundRes()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C17ZA.class, "animState", "getAnimState()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        LJFF = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    public C17ZA() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(Boolean.FALSE, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = LJFF;
        this.LIZ = c21116717da.LIZ(kPropertyArr[0]);
        this.LIZIZ = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.LIZJ = new C21116717da(new C21117417dh(Boolean.TRUE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.LIZLLL = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.LJ = new C21116717da(new C21117417dh(EntranceAnimState.NONE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
    }
}
