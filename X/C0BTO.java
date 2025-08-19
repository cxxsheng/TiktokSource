package X;

import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.livesdk.config.VIDEO_ANCHOR_APPLY_REASON_ENABLE;
import com.bytedance.android.livesdk.config.VIDEO_AUDIENCE_APPLY_REASON_ENABLE;
import com.bytedance.android.livesdk.config.VOICE_ANCHOR_APPLY_REASON_ENABLE;
import com.bytedance.android.livesdk.config.VOICE_AUDIENCE_APPLY_REASON_ENABLE;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import java.util.Map;

/* renamed from: X.0BTO, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BTO {
    public static final /* synthetic */ int LIZ = 0;

    static {
        VIDEO_ANCHOR_APPLY_REASON_ENABLE.INSTANCE.getValue();
        VOICE_ANCHOR_APPLY_REASON_ENABLE.INSTANCE.getValue();
        VOICE_AUDIENCE_APPLY_REASON_ENABLE.INSTANCE.getValue();
        VIDEO_AUDIENCE_APPLY_REASON_ENABLE.INSTANCE.getValue();
    }

    public static final boolean LIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        int iLIZLLL;
        IRoom value;
        Map<String, String> anchorABMap;
        C0CCE value2;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value2.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(4)) {
            z = true;
        } else {
            z = false;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null) {
            anchorABMap.get("live_anchor_enable_custom_position");
        }
        int iLIZLLL2 = LinkPanelUtilKt.LIZLLL();
        if (C0BTN.LIZ.getValue().booleanValue() && ((iLIZLLL = LinkPanelUtilKt.LIZLLL()) == 11 || iLIZLLL == 12 || iLIZLLL == 3)) {
            z = false;
        }
        int iLIZJ = LinkPanelUtilKt.LIZJ();
        if (iLIZJ == 8 && (iLIZLLL2 == 102 || iLIZLLL2 == 103)) {
            z2 = true;
        } else {
            z2 = false;
            if (iLIZJ != 8 && iLIZJ != 12 && iLIZJ != 5 && iLIZJ != 16) {
                z3 = false;
            }
            if (z && z3 && !z2) {
                return true;
            }
            return false;
        }
        z3 = true;
        return z ? false : false;
    }

    public static final boolean LIZIZ(IRoom iRoom) {
        Map<String, String> anchorABMap;
        String str;
        if (iRoom == null || (anchorABMap = iRoom.getAnchorABMap()) == null || (str = anchorABMap.get("ktv_auto_mute_self")) == null || Integer.parseInt(str) != 1) {
            return false;
        }
        return true;
    }
}
