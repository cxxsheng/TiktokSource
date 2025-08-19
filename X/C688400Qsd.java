package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C688400Qsd implements InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C688400Qsd(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    public final boolean LIZ(C0R00 recordLayout) {
        C694510R5y c694510R5yU7;
        InterfaceC685820QoT interfaceC685820QoTHj1;
        Intrinsics.checkNotNullParameter(recordLayout, "recordLayout");
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC697230RGk interfaceC697230RGk = (InterfaceC697230RGk) ((InterfaceC419010GOi) objLJII).B41(C0RHL.class);
        if (interfaceC697230RGk == null || (c694510R5yU7 = interfaceC697230RGk.U7()) == null || !Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE)) {
            return false;
        }
        recordLayout.setRecordOnStickerPanel(true);
        Object objLJII2 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII2, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC690730QwO interfaceC690730QwO = (InterfaceC690730QwO) ((InterfaceC419010GOi) objLJII2).B41(InterfaceC690730QwO.class);
        Object objLJII3 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII3, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC697230RGk interfaceC697230RGk2 = (InterfaceC697230RGk) ((InterfaceC419010GOi) objLJII3).B41(C0RHL.class);
        Object objLJII4 = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII4, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688390Qsc interfaceC688390Qsc = (InterfaceC688390Qsc) ((InterfaceC419010GOi) objLJII4).B41(InterfaceC688390Qsc.class);
        if (interfaceC690730QwO != null && (interfaceC685820QoTHj1 = interfaceC690730QwO.Hj1()) != null && interfaceC685820QoTHj1.LIZ()) {
            if (interfaceC688390Qsc != null) {
                interfaceC688390Qsc.KU0();
            }
            if (interfaceC697230RGk2 != null) {
                interfaceC697230RGk2.Jc("", false);
            }
        }
        return true;
    }
}
