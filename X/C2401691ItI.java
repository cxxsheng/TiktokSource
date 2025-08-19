package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ItI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2401691ItI {
    public static final void LIZ(InterfaceC2401701ItJ interfaceC2401701ItJ, InterfaceC2401701ItJ source) {
        Intrinsics.checkNotNullParameter(interfaceC2401701ItJ, "<this>");
        Intrinsics.checkNotNullParameter(source, "source");
        interfaceC2401701ItJ.setRechargeAgreementAccepted(source.isRechargeAgreementAccepted());
        interfaceC2401701ItJ.setCombinedPaySelected(source.isCombinedPaySelected());
        interfaceC2401701ItJ.setCustomPrice(source.getCustomPrice());
        interfaceC2401701ItJ.setHidePanel(source.isHidePanel());
        interfaceC2401701ItJ.setShowCenterLoading(source.isShowCenterLoading());
        interfaceC2401701ItJ.setPanelMode(source.getPanelMode());
    }
}
