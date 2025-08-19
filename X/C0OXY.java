package X;

import android.os.Bundle;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartIcons;
import com.bytedance.android.ec.adapter.api.message.model.RoomCartState;
import com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo;
import com.bytedance.android.ec.adapter.api.message.wrapper.LiveShoppingMessageWrapper;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OXY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OXY {
    public static boolean LJ() {
        InterfaceC1162704Zy<C2347221Gnd> interfaceC1162704ZyBl1;
        C2347221Gnd value;
        RoomCartIcons roomCartIcons;
        String str;
        RoomCartIcons roomCartIcons2 = C2347221Gnd.LIZLLL;
        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyBl1 = c2346411GmKLJIILLIIL.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null && (roomCartIcons = value.LIZJ) != null && (str = roomCartIcons.animatedIconUrl) != null) {
            return StringUtilsKt.isNonNullOrEmpty(str);
        }
        return false;
    }

    @JvmStatic
    public static C2347221Gnd LIZIZ(LiveShoppingMessageWrapper message) {
        UpdatedCartInfo.RoomCartStateVertical roomCartStateVertical;
        Intrinsics.checkNotNullParameter(message, "message");
        UpdatedCartInfo updatedCartInfo = message.getUpdatedCartInfo();
        UpdatedCartInfo.RoomCartStateHorizontal roomCartStateHorizontal = null;
        if (updatedCartInfo != null) {
            roomCartStateVertical = updatedCartInfo.vertical;
        } else {
            roomCartStateVertical = null;
        }
        UpdatedCartInfo updatedCartInfo2 = message.getUpdatedCartInfo();
        if (updatedCartInfo2 != null) {
            roomCartStateHorizontal = updatedCartInfo2.horizontal;
        }
        return new C2347221Gnd(roomCartStateVertical, roomCartStateHorizontal);
    }

    @JvmStatic
    public static C2347221Gnd LIZJ(Bundle extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new C2347221Gnd(RoomCartState.parseFromMap((Map) extra.get("EXTRA_MAP_CART_VERTICAL")), RoomCartState.parseFromMap((Map) extra.get("EXTRA_MAP_CART_HORIZONTAL")));
    }

    @JvmStatic
    public static boolean LIZ(ECRoomState roomState) {
        InterfaceC1162704Zy<C2347221Gnd> interfaceC1162704ZyBl1;
        C2347221Gnd value;
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        if (!roomState.isAnchor() && !roomState.isPortrait()) {
            C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(roomState.getRoomId(), roomState.getRoomUniqueKey()).LJIILLIIL();
            if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyBl1 = c2346411GmKLJIILLIIL.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null) {
                if (roomState.isPortrait()) {
                    RoomCartState roomCartState = value.LIZ;
                    if (roomCartState != null) {
                        return roomCartState.allowShowCart;
                    }
                    return false;
                }
                RoomCartState roomCartState2 = value.LIZIZ;
                if (roomCartState2 != null) {
                    return roomCartState2.allowShowCart;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @JvmStatic
    public static void LJFF(C2347221Gnd config, C0OV6 roomContextController) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
        if (roomContextController.LJIL()) {
            C2346411GmK c2346411GmKLJIILLIIL = roomContextController.LJIILLIIL();
            if (c2346411GmKLJIILLIIL != null) {
                c2346411GmKLJIILLIIL.bl1().setValue(config);
                return;
            }
            return;
        }
        C2346411GmK c2346411GmKLJIILLIIL2 = ControllerCenter.LIZLLL(null, null).LJIILLIIL();
        if (c2346411GmKLJIILLIIL2 == null) {
            return;
        }
        c2346411GmKLJIILLIIL2.bl1().setValue(config);
    }

    @JvmStatic
    public static String LIZLLL(ECRoomState roomState, boolean z) {
        InterfaceC1162704Zy<C2347221Gnd> interfaceC1162704ZyBl1;
        C2347221Gnd value;
        String strRelease;
        Intrinsics.checkNotNullParameter(roomState, "roomState");
        C2346411GmK c2346411GmKLJIILLIIL = ControllerCenter.LIZLLL(roomState.getRoomId(), roomState.getRoomUniqueKey()).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1162704ZyBl1 = c2346411GmKLJIILLIIL.bl1()) != null && (value = interfaceC1162704ZyBl1.getValue()) != null) {
            Boolean boolValueOf = null;
            if (roomState.isPortrait()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" vertical;isShow=");
                sb.append(z);
                sb.append(";allowShow=");
                RoomCartState roomCartState = value.LIZ;
                if (roomCartState != null) {
                    boolValueOf = Boolean.valueOf(roomCartState.allowShowCart);
                }
                sb.append(boolValueOf);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" horizontal;isShow=");
                sb2.append(z);
                sb2.append(";allowShow=");
                RoomCartState roomCartState2 = value.LIZIZ;
                if (roomCartState2 != null) {
                    boolValueOf = Boolean.valueOf(roomCartState2.allowShowCart);
                }
                sb2.append(boolValueOf);
                strRelease = StringBuilderCache.release(sb2);
            }
            if (strRelease != null) {
                return strRelease;
            }
        }
        return "";
    }
}
