package X;

import android.content.Context;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.profit.fansclub.FansClubUserStatus;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sxN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651020sxN implements InterfaceC1650600swh, C07VH {
    public final C1651030sxO a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1650600swh
    public final void openJoinFansClubPage() {
        FansClubEntranceParams.Page page;
        String str;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtKl1;
        InterfaceC957220auL interfaceC957220auLSD;
        C1651030sxO c1651030sxO = this.a;
        InterfaceC1614080rzn interfaceC1614080rzn = c1651030sxO.h;
        int iCp = 0;
        if (interfaceC1614080rzn != null && interfaceC1614080rzn.Cp() == FansClubUserStatus.Inactive.getValue() && C1419620mw9.LIZ(c1651030sxO.j.LIZLLL())) {
            InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
            Context contextLJI = C1621630sBy.LJI();
            Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
            interfaceC824070WEg.S(contextLJI, c1651030sxO.j.LIZLLL());
            return;
        }
        if (C1646450sq0.LIZJ()) {
            page = FansClubEntranceParams.Page.FansClub;
        } else {
            page = FansClubEntranceParams.Page.Default;
        }
        InterfaceC1614080rzn interfaceC1614080rzn2 = c1651030sxO.h;
        if (interfaceC1614080rzn2 != null && (interfaceC957220auLSD = interfaceC1614080rzn2.SD(new FansClubEntranceParams(page, false, "bar_guide", (String) null, (FansClubEntranceParams.Entrance) null, false, (String) null, 250))) != null) {
            interfaceC957220auLSD.show();
        }
        C1645770sou c1645770sou = c1651030sxO.e;
        String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1162204ZtKl1 = giftContextLIZIZ.Kl1()) != null && interfaceC1162204ZtKl1.getValue().booleanValue()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        InterfaceC1614080rzn interfaceC1614080rzn3 = c1651030sxO.h;
        if (interfaceC1614080rzn3 != null) {
            iCp = interfaceC1614080rzn3.Cp();
        }
        c1645770sou.LJJIJIIJI(iCp, currentUserId, str);
        C1647600srr.LIZJ(c1651030sxO.f, 0L, null, 3);
    }

    public C1651020sxN(C1651030sxO fansClubDataStore) {
        Intrinsics.checkNotNullParameter(fansClubDataStore, "fansClubDataStore");
        this.a = fansClubDataStore;
    }
}
