package X;

import com.ss.android.ugc.campaign.coin.alienation.core.business.BusinessStateManager;

/* renamed from: X.03tM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1028103tM {
    public static void LIZIZ(InterfaceC1033303uC interfaceC1033303uC) {
        BusinessStateManager.LIZ().tryRequestBusinessReplace(interfaceC1033303uC.priority());
    }

    public static InterfaceC1033303uC LIZ(int i) {
        Object objFindOwnerByPriority = BusinessStateManager.LIZ().findOwnerByPriority(i);
        if (objFindOwnerByPriority instanceof InterfaceC1033303uC) {
            return (InterfaceC1033303uC) objFindOwnerByPriority;
        }
        return null;
    }
}
