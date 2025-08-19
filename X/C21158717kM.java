package X;

import com.bytedance.android.live.recharge.panel.aio.PanelMode;
import com.bytedance.android.live.recharge.panel.aio.PanelProperties;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17kM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C21158717kM implements InterfaceC2401701ItJ {
    public static final /* synthetic */ KProperty<Object>[] LJIIIIZZ;
    public final InterfaceC21157517kA LIZ;
    public final BehaviorSubject<PanelProperties> LIZIZ;
    public final C21158817kN LIZJ;
    public final C21158817kN LIZLLL;
    public final C21158817kN LJ;
    public final C21158817kN LJFF;
    public final C21158817kN LJI;
    public final C21158817kN LJII;

    @Override // X.InterfaceC2401701ItJ
    public Long getCustomPrice() {
        return (Long) this.LJ.LIZ(LJIIIIZZ[2]);
    }

    @Override // X.InterfaceC2401701ItJ
    public final Boolean isCombinedPaySelected() {
        return (Boolean) this.LIZLLL.LIZ(LJIIIIZZ[1]);
    }

    @Override // X.InterfaceC2401701ItJ
    public final Boolean isHidePanel() {
        return (Boolean) this.LJFF.LIZ(LJIIIIZZ[3]);
    }

    @Override // X.InterfaceC2401701ItJ
    public Boolean isRechargeAgreementAccepted() {
        return (Boolean) this.LIZJ.LIZ(LJIIIIZZ[0]);
    }

    @Override // X.InterfaceC2401701ItJ
    public final Boolean isShowCenterLoading() {
        return (Boolean) this.LJI.LIZ(LJIIIIZZ[4]);
    }

    @Override // X.InterfaceC2401701ItJ
    public final int getPanelMode() {
        return ((Number) this.LJII.LIZ(LJIIIIZZ[5])).intValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C21158717kM.class, "isRechargeAgreementAccepted", "isRechargeAgreementAccepted()Ljava/lang/Boolean;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C21158717kM.class, "isCombinedPaySelected", "isCombinedPaySelected()Ljava/lang/Boolean;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C21158717kM.class, "customPrice", "getCustomPrice()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(C21158717kM.class, "isHidePanel", "isHidePanel()Ljava/lang/Boolean;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(C21158717kM.class, "isShowCenterLoading", "isShowCenterLoading()Ljava/lang/Boolean;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(C21158717kM.class, "panelMode", "getPanelMode()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        LJIIIIZZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
    }

    public final C21158817kN LIZ(InterfaceC21159217kR interfaceC21159217kR) {
        Intrinsics.checkNotNullParameter(interfaceC21159217kR, "<this>");
        return new C21158817kN(this, interfaceC21159217kR);
    }

    @Override // X.InterfaceC2401701ItJ
    public final void setCombinedPaySelected(Boolean bool) {
        this.LIZLLL.LIZIZ(LJIIIIZZ[1], bool);
    }

    @Override // X.InterfaceC2401701ItJ
    public void setCustomPrice(Long l) {
        this.LJ.LIZIZ(LJIIIIZZ[2], l);
    }

    @Override // X.InterfaceC2401701ItJ
    public final void setHidePanel(Boolean bool) {
        this.LJFF.LIZIZ(LJIIIIZZ[3], bool);
    }

    @Override // X.InterfaceC2401701ItJ
    public final void setPanelMode(int i) {
        this.LJII.LIZIZ(LJIIIIZZ[5], Integer.valueOf(i));
    }

    @Override // X.InterfaceC2401701ItJ
    public void setRechargeAgreementAccepted(Boolean bool) {
        this.LIZJ.LIZIZ(LJIIIIZZ[0], bool);
    }

    @Override // X.InterfaceC2401701ItJ
    public final void setShowCenterLoading(Boolean bool) {
        this.LJI.LIZIZ(LJIIIIZZ[4], bool);
    }

    public C21158717kM(InterfaceC21157517kA panelContext) {
        int mode;
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        this.LIZ = panelContext;
        BehaviorSubject<PanelProperties> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.LIZIZ = behaviorSubjectCreate;
        Boolean bool = Boolean.FALSE;
        C21158117kG c21158117kG = new C21158117kG(bool);
        C21158117kG c21158117kG2 = new C21158117kG(0L);
        C21158117kG c21158117kG3 = new C21158117kG(bool);
        C21158117kG c21158117kG4 = new C21158117kG(bool);
        C21155217jn entranceParams = panelContext.LIZ();
        Intrinsics.checkNotNullParameter(entranceParams, "entranceParams");
        if (C21160317kc.LJFF(C21163017l3.LIZIZ()).LJJJLL(entranceParams)) {
            mode = PanelMode.NO_PASSWD_MODE.getMode();
        } else {
            mode = PanelMode.NORMAL_MODE.getMode();
        }
        C21158117kG c21158117kG5 = new C21158117kG(Integer.valueOf(mode));
        KProperty<Object>[] kPropertyArr = LJIIIIZZ;
        this.LIZJ = LIZ(c21158117kG);
        this.LIZLLL = LIZ(C21158317kI.LIZ);
        this.LJ = LIZ(c21158117kG2);
        this.LJFF = LIZ(c21158117kG3);
        this.LJI = LIZ(c21158117kG4);
        this.LJII = LIZ(c21158117kG5);
    }
}
