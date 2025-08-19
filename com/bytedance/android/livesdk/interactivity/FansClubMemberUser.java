package com.bytedance.android.livesdk.interactivity;

import X.C1486650ogG;
import X.C1635900sYz;
import X.C17XG;
import X.InterfaceC1162204Zt;
import X.InterfaceC1576830r1i;
import X.InterfaceC1614080rzn;
import X.InterfaceC1702306eo;
import X.InterfaceC1931707ai;
import com.bytedance.android.livesdk.interactivity.service.textrender.inject.IFansClubMemberUser;

/* loaded from: classes27.dex */
public class FansClubMemberUser implements IFansClubMemberUser {
    @Override // com.bytedance.android.livesdk.interactivity.service.textrender.inject.IFansClubMemberUser
    public boolean enableEcomFansClubReverse() {
        return ((InterfaceC1931707ai) C1486650ogG.LIZJ(InterfaceC1931707ai.class)).enableEcomFansClubReverse();
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.textrender.inject.IFansClubMemberUser
    public boolean canShowVipSingleBadge() {
        InterfaceC1702306eo<Boolean> interfaceC1702306eoSh0;
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI != null && (interfaceC1702306eoSh0 = interfaceC1576830r1iLJIIJJI.sh0()) != null) {
            return interfaceC1702306eoSh0.getValue().booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.interactivity.service.textrender.inject.IFansClubMemberUser
    public boolean isShopFansClubUser() {
        InterfaceC1162204Zt<? extends C17XG> interfaceC1162204ZtJj;
        C17XG value;
        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
        if (interfaceC1614080rznLIZJ != null && (interfaceC1162204ZtJj = interfaceC1614080rznLIZJ.Jj()) != null && (value = interfaceC1162204ZtJj.getValue()) != null && value.LIZ != null) {
            return true;
        }
        return false;
    }
}
