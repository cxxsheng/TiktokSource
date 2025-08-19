package X;

import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftGroupCardDataStore;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651170sxc implements InterfaceC1651200sxf, C07VH {
    public final GiftGroupCardDataStore a;
    public final C1645770sou b;
    public final GiftDialogStateDataStore c;
    public final C1643770slg d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1651200sxf
    public final void sendLog(String eventName, Map<String, String> params) {
        long id;
        boolean z;
        Object next;
        int iIntValue;
        String value;
        int iIntValue2;
        InterfaceC1162704Zy<Integer> interfaceC1162704ZyDl1;
        Integer value2;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        C1645770sou c1645770sou = this.b;
        IGift iGiftLJIIJ = this.c.LJIIJ();
        if (iGiftLJIIJ != null) {
            id = iGiftLJIIJ.getId();
        } else {
            id = 0;
        }
        int iLJIILIIL = this.c.LJIILIIL();
        Iterator it = ((LinkedHashMap) this.d.d).keySet().iterator();
        while (true) {
            z = false;
            if (it.hasNext()) {
                next = it.next();
                Integer num = (Integer) ((LinkedHashMap) this.d.d).get(Integer.valueOf(((Number) next).intValue()));
                int iLJIILIIL2 = this.c.LJIILIIL();
                if (num != null && num.intValue() == iLJIILIIL2) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Integer num2 = (Integer) next;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        c1645770sou.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(params);
        linkedHashMap.put("gift_id", String.valueOf(id));
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
            value = "";
        }
        linkedHashMap.put("gift_dialog_request_id", value);
        linkedHashMap.put("tab_location", String.valueOf(iIntValue + 1));
        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ2 != null && (interfaceC1162704ZyDl1 = giftContextLIZIZ2.dl1()) != null && (value2 = interfaceC1162704ZyDl1.getValue()) != null) {
            iIntValue2 = value2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i = 8;
        int i2 = (iIntValue2 + 1) % 8;
        if (i2 != 0) {
            z = true;
        }
        int[] iArr = c1645770sou.s;
        if (z) {
            i = i2;
        }
        linkedHashMap.put("gift_location", String.valueOf(iArr[i]));
        linkedHashMap.put("tab_name", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(iLJIILIIL));
        c1645770sou.LJJLI(eventName, linkedHashMap, true);
    }

    @Override // X.InterfaceC1651200sxf
    public final void selectGroupCard(int i, String str, long j) {
        GiftGroupCardDataStore giftGroupCardDataStore = this.a;
        C1651190sxe c1651190sxe = new C1651190sxe();
        c1651190sxe.LIZJ(i);
        c1651190sxe.LIZLLL(str);
        c1651190sxe.LJ(j);
        giftGroupCardDataStore.LJIIJ(c1651190sxe);
    }

    public C1651170sxc(GiftGroupCardDataStore groupCardDataStore, C1645770sou giftPanelLogService, GiftDialogStateDataStore giftDialogStateDataStore, C1643770slg giftListService) {
        Intrinsics.checkNotNullParameter(groupCardDataStore, "groupCardDataStore");
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        Intrinsics.checkNotNullParameter(giftListService, "giftListService");
        this.a = groupCardDataStore;
        this.b = giftPanelLogService;
        this.c = giftDialogStateDataStore;
        this.d = giftListService;
    }
}
