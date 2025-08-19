package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.room.api.messagewindow.monitor.CardAlogParamsBuilder;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.0sFY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623850sFY {
    public static InterfaceC1623860sFZ LIZ(DataCenter dataCenter) {
        InterfaceC1623860sFZ interfaceC1623860sFZ;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epLJIIJJI;
        Object obj;
        InterfaceC1623860sFZ interfaceC1623860sFZ2;
        Object objLJFF = C183P.LJFF(C1623840sFX.LIZ(dataCenter, "CardContextShared"));
        if (objLJFF instanceof InterfaceC1623860sFZ) {
            interfaceC1623860sFZ = (InterfaceC1623860sFZ) objLJFF;
            if (interfaceC1623860sFZ == null) {
            }
            return interfaceC1623860sFZ;
        }
        interfaceC1623860sFZ = null;
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, dataCenter);
        if (interfaceC1613830rzOLIZJ != null && (interfaceC1702406epLJIIJJI = interfaceC1613830rzOLIZJ.LJIIJJI()) != null && (obj = (ViewModel) interfaceC1702406epLJIIJJI.getValue()) != null && (obj instanceof InterfaceC1623860sFZ) && (interfaceC1623860sFZ2 = (InterfaceC1623860sFZ) obj) != null) {
            return interfaceC1623860sFZ2;
        }
        InterfaceC1623900sFd interfaceC1623900sFdLIZ = C1623960sFj.LIZ();
        if (interfaceC1623900sFdLIZ != null) {
            CardAlogParamsBuilder cardAlogParamsBuilder = new CardAlogParamsBuilder();
            cardAlogParamsBuilder.LIZLLL("CardContextShare");
            cardAlogParamsBuilder.LIZJ("the card context is null");
            cardAlogParamsBuilder.LIZJ(C07YC.LJI(null));
            interfaceC1623900sFdLIZ.LIZ(cardAlogParamsBuilder.LIZIZ());
            return interfaceC1623860sFZ;
        }
        return interfaceC1623860sFZ;
    }
}
