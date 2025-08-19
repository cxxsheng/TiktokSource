package X;

import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.17kK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21158517kK extends C21158717kM {
    public static final /* synthetic */ KProperty<Object>[] LJIIL;
    public final C21157217k7 LJIIIZ;
    public final C21158617kL LJIIJ;
    public final C21158617kL LJIIJJI;

    @Override // X.C21158717kM, X.InterfaceC2401701ItJ
    public final Long getCustomPrice() {
        C21158617kL c21158617kL = this.LJIIJJI;
        KProperty<Object> property = LJIIL[1];
        c21158617kL.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return (Long) c21158617kL.LIZ.getValue();
    }

    @Override // X.C21158717kM, X.InterfaceC2401701ItJ
    public final Boolean isRechargeAgreementAccepted() {
        C21158617kL c21158617kL = this.LJIIJ;
        KProperty<Object> property = LJIIL[0];
        c21158617kL.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        return (Boolean) c21158617kL.LIZ.getValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C21158517kK.class, "isRechargeAgreementAccepted", "isRechargeAgreementAccepted()Ljava/lang/Boolean;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C21158517kK.class, "customPrice", "getCustomPrice()Ljava/lang/Long;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        LJIIL = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2};
    }

    @Override // X.C21158717kM, X.InterfaceC2401701ItJ
    public final void setCustomPrice(Long l) {
        C21158617kL c21158617kL = this.LJIIJJI;
        KProperty<Object> property = LJIIL[1];
        c21158617kL.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        if (l != null) {
            c21158617kL.LIZ.LIZJ(l);
        }
    }

    @Override // X.C21158717kM, X.InterfaceC2401701ItJ
    public final void setRechargeAgreementAccepted(Boolean bool) {
        C21158617kL c21158617kL = this.LJIIJ;
        KProperty<Object> property = LJIIL[0];
        c21158617kL.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        if (bool != null) {
            c21158617kL.LIZ.LIZJ(bool);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21158517kK(C21157217k7 dialogContext) {
        super(dialogContext.F);
        Intrinsics.checkNotNullParameter(dialogContext, "dialogContext");
        this.LJIIIZ = dialogContext;
        PropertyOwner<Boolean> propertyOwner = dialogContext.A;
        KProperty<Object>[] kPropertyArr = LJIIL;
        Intrinsics.checkNotNullParameter(propertyOwner, "<this>");
        this.LJIIJ = new C21158617kL(this, propertyOwner);
        PropertyOwner<Long> propertyOwner2 = dialogContext.E;
        Intrinsics.checkNotNullParameter(propertyOwner2, "<this>");
        this.LJIIJJI = new C21158617kL(this, propertyOwner2);
    }
}
