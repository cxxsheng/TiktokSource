package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mvistate.EntranceAnimState;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17ZC, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ZC extends MVIState<C17ZC> {
    public static final /* synthetic */ KProperty<Object>[] LJII;
    public final ReadOnlyProperty LIZ;
    public final ReadOnlyProperty LIZIZ;
    public final ReadOnlyProperty LIZJ;
    public final ReadOnlyProperty LIZLLL;
    public final ReadOnlyProperty LJ;
    public final ReadOnlyProperty LJFF;
    public final ReadOnlyProperty LJI;

    public final InterfaceC21118517ds<C17ZC, EntranceAnimState> LIZ() {
        return (InterfaceC21118517ds) this.LJI.getValue(this, LJII[6]);
    }

    public final InterfaceC21118517ds<C17ZC, Boolean> LIZIZ() {
        return (InterfaceC21118517ds) this.LJFF.getValue(this, LJII[5]);
    }

    public final InterfaceC21118517ds<C17ZC, Boolean> LIZJ() {
        return (InterfaceC21118517ds) this.LJ.getValue(this, LJII[4]);
    }

    public final InterfaceC21118517ds<C17ZC, Boolean> getShow() {
        return (InterfaceC21118517ds) this.LIZ.getValue(this, LJII[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C17ZC.class, "show", "getShow()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C17ZC.class, "hasAddIcon", "getHasAddIcon()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C17ZC.class, "backgroundRes", "getBackgroundRes()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C17ZC.class, "textColor", "getTextColor()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C17ZC.class, "showText", "getShowText()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C17ZC.class, "showProgressBar", "getShowProgressBar()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C17ZC.class, "animState", "getAnimState()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl7);
        LJII = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
    }

    public C17ZC() {
        Boolean bool = Boolean.FALSE;
        C21116717da c21116717da = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = LJII;
        this.LIZ = c21116717da.LIZ(kPropertyArr[0]);
        this.LIZIZ = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.LIZJ = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.LIZLLL = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
        this.LJ = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[4]);
        this.LJFF = new C21116717da(new C21117417dh(bool, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[5]);
        this.LJI = new C21116717da(new C21117417dh(EntranceAnimState.NONE, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[6]);
    }
}
