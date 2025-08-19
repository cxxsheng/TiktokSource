package X;

import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bbh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295700Bbh {
    public static boolean LIZ() {
        String str;
        IRoom value;
        Map<String, String> anchorABMap;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null) {
            str = anchorABMap.get("bigevent_disable_lynx_panel");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "2") && C295710Bbi.LIZ.getValue().LIZ) {
            if (C0BSO.LIZ.getValue().LIZ || LinkPanelUtilKt.LJIILIIL(null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZIZ() {
        String str;
        IRoom value;
        Map<String, String> anchorABMap;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null) {
            str = anchorABMap.get("bigevent_disable_lynx_panel");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "2") && C295710Bbi.LIZ.getValue().LIZ) {
            C0BSO c0bso = C0BSO.LIZ;
            if (c0bso.getValue().LIZ || c0bso.getValue().LJ || LinkPanelUtilKt.LJIILIIL(null)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LIZJ() {
        String str;
        IRoom value;
        Map<String, String> anchorABMap;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && (anchorABMap = value.getAnchorABMap()) != null) {
            str = anchorABMap.get("bigevent_disable_lynx_panel");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "2") && C295710Bbi.LIZ.getValue().LIZ) {
            if (C0BSO.LIZ.getValue().LJ || LinkPanelUtilKt.LJIILIIL(null)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
