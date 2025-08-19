package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0soM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645430soM {
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.bytedance.ies.sdk.widgets.DataCenter r4) {
        /*
            java.lang.Class<X.16ps> r0 = X.InterfaceC20938116ps.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.16ps r0 = (X.InterfaceC20938116ps) r0
            X.0sn7 r3 = r0.dO0()
            r2 = 0
            if (r4 == 0) goto L31
            r3.LJI()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            java.lang.String r0 = "data_link_state"
            java.lang.Object r0 = r4.get(r0, r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L31
            int r2 = r0.intValue()
        L24:
            java.lang.Class<X.16ps> r0 = X.InterfaceC20938116ps.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.16ps r0 = (X.InterfaceC20938116ps) r0
            java.lang.String r0 = r0.changeMode2String(r2)
            return r0
        L31:
            r3.LJI()
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1645430soM.LIZ(com.bytedance.ies.sdk.widgets.DataCenter):java.lang.String");
    }

    public static final List<Integer> LIZIZ(List<? extends PluginInfo> list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<? extends PluginInfo> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) it.next().getPluginId()));
            }
            return arrayList;
        }
        return null;
    }

    public static final String LIZJ(String str) {
        String anchorId;
        IRoom iRoomK6;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || (anchorId = iRoomK6.getAnchorId()) == null) {
            anchorId = "";
        }
        if (!Intrinsics.areEqual(str, anchorId) && C1641980sin.LIZLLL() != ReceiverType.Anchor) {
            if (LIZLLL(4, str)) {
                return "3";
            }
            if (LIZLLL(2, str)) {
                return "4";
            }
            LIZLLL(1024, str);
            return ProfileManager.VERSION;
        }
        return "2";
    }

    public static final boolean LIZLLL(int i, String str) {
        Object objLJFF;
        List<IBaseUser> listEmptyList;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftReceiverRepoService.class);
        } else {
            objLJFF = null;
        }
        GiftReceiverRepoService giftReceiverRepoService = (GiftReceiverRepoService) objLJFF;
        if (giftReceiverRepoService == null || (listEmptyList = giftReceiverRepoService.LJIIIZ(i).LIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<IBaseUser> it = listEmptyList.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getIdString(), str)) {
                return true;
            }
        }
        return false;
    }
}
