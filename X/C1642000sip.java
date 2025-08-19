package X;

import android.view.View;
import com.bytedance.android.livesdk.gift.platform.core.GiftServiceKt;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642000sip extends AbstractC1934707bC implements C07VH {
    public final InterfaceC1642330sjM b;

    @Override // X.InterfaceC1933107aw
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final boolean showRedDot() {
        return C1649330sue.LJIILLIIL();
    }

    @Override // X.C07VH
    public final void onStart() {
        IRoomAuthStatus roomAuthStatus = this.b.k6().getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.enableInteractionGift()) {
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).ok1().LIZ(RevToolbarButton.InteractGift, this);
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        IRoomAuthStatus roomAuthStatus = this.b.k6().getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.enableInteractionGift()) {
            ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).ok1().LIZLLL(RevToolbarButton.InteractGift, this);
        }
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final void LJIIJJI(C1644060sm9 button) {
        Intrinsics.checkNotNullParameter(button, "button");
    }

    public C1642000sip(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.b = roomDataService;
    }

    @Override // X.InterfaceC1933107aw
    public final void onClick(View view) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        ((GiftServiceKt) C1486800ogV.LIZ(GiftServiceKt.class)).openInteractGiftDialog(null, 2, null, "anchor_panel", null, null);
        C1641710siM c1641710siM = C1641710siM.LIZ;
        IRoom room = this.b.k6();
        boolean zLJIILLIIL = C1649330sue.LJIILLIIL();
        c1641710siM.getClass();
        Intrinsics.checkNotNullParameter(room, "room");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", room.getAnchorId());
        linkedHashMap.put("room_id", String.valueOf(room.getRoomId()));
        linkedHashMap.put("event_page", "live");
        if (zLJIILLIIL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_notice", str);
        C1641710siM.LIZJ("livesdk_interactive_gift_anchor_set_panel_click", linkedHashMap);
        C1649330sue.LJLJLJ.setValue(null, C1649330sue.LIZ[85], Boolean.FALSE);
    }

    @Override // X.InterfaceC1933107aw
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        C1641710siM c1641710siM = C1641710siM.LIZ;
        IRoom room = this.b.k6();
        boolean zLJIILLIIL = C1649330sue.LJIILLIIL();
        c1641710siM.getClass();
        Intrinsics.checkNotNullParameter(room, "room");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("anchor_id", room.getAnchorId());
        linkedHashMap.put("room_id", String.valueOf(room.getRoomId()));
        linkedHashMap.put("event_page", "live");
        if (zLJIILLIIL) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("is_notice", str);
        C1641710siM.LIZJ("livesdk_interactive_gift_anchor_set_panel_show", linkedHashMap);
    }
}
