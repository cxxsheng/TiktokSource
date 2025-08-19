package X;

import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.android.xr.business.manager.xr.RoomInfoUtils;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.statemachine.RoomState;
import com.bytedance.android.xr.utils.toast.ToastType;
import com.bytedance.android.xr.utils.toast.XrToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814360xCp {
    public static final C1824720xTX<InterfaceC1814370xCq> LIZ = new C1824720xTX<>();

    public static void LIZ(String str) {
        XrToast.LIZLLL(XrToast.a, str, R.string.__res_0x7f11bb8f, ToastType.TYPE_END, null, 8);
    }

    public static void LJ(String str) {
        XrToast.LIZLLL(XrToast.a, str, R.string.__res_0x7f11bb46, ToastType.TYPE_SHOW_GLOBAL, null, 8);
    }

    public static void LIZIZ(String str, boolean z) {
        if (z) {
            XrToast.LIZLLL(XrToast.a, str, R.string.__res_0x7f11bb96, ToastType.TYPE_END, null, 8);
        } else {
            XrToast.LIZLLL(XrToast.a, str, R.string.__res_0x7f11bb95, ToastType.TYPE_END, null, 8);
        }
    }

    public static void LIZJ(String str, boolean z) {
        if (z) {
            XrToast.LIZLLL(XrToast.a, str, R.string.__res_0x7f11bb99, ToastType.TYPE_END, null, 8);
        } else {
            XrToast.LIZLLL(XrToast.a, str, R.string.__res_0x7f11bb97, ToastType.TYPE_END, null, 8);
        }
    }

    public static void LIZLLL(String str, boolean z) {
        if (z) {
            XrToast.LIZLLL(XrToast.a, str, R.string.__res_0x7f11bb99, ToastType.TYPE_END, null, 8);
        } else {
            XrToast.LIZLLL(XrToast.a, str, R.string.__res_0x7f11bb98, ToastType.TYPE_END, null, 8);
        }
    }

    public static void LJFF(XrRoomInfo xrRoomInfo, RoomState roomState, Object obj) {
        String roomId;
        boolean z;
        ServerRoom serverRoom;
        ServerRoom serverRoom2;
        String roomId2;
        ServerRoom serverRoom3;
        boolean z2 = obj instanceof C1814430xCw;
        RoomRole roomRole = null;
        if (z2) {
            Object obj2 = ((C1814430xCw) obj).LJ;
            if (obj2 instanceof Bundle) {
                boolean z3 = ((BaseBundle) obj2).getBoolean("chat_room_skip_state_change_toast", false);
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryShowProgressToast, room_id=");
                if (xrRoomInfo != null && (serverRoom3 = xrRoomInfo.LIZJ) != null) {
                    roomId2 = serverRoom3.getRoomId();
                } else {
                    roomId2 = null;
                }
                sb.append(roomId2);
                sb.append(", skipToast=");
                sb.append(z3);
                xrRtcLogger.LJI("XrToastHelper", StringBuilderCache.release(sb));
                if (z3) {
                }
            }
        }
        if (xrRoomInfo != null && (serverRoom2 = xrRoomInfo.LIZJ) != null) {
            roomId = serverRoom2.getRoomId();
        } else {
            roomId = null;
        }
        Iterator<InterfaceC1814370xCq> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(false);
        }
        if (xrRoomInfo != null) {
            ServerRoom serverRoom4 = xrRoomInfo.LIZJ;
            if (serverRoom4 != null && serverRoom4.isGroup().booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            int i = -1;
            if (z) {
                if (roomState != null && (i = C1814330xCm.LIZIZ[roomState.ordinal()]) == 1) {
                    if (xrRoomInfo != null) {
                        roomRole = xrRoomInfo.LIZ;
                    }
                    if (roomRole == RoomRole.CALLER) {
                        XrFeedShareSceneManager.a.getClass();
                        LIZJ(roomId, XrFeedShareSceneManager.LJJI());
                        return;
                    } else {
                        Lazy lazy = RoomInfoUtils.LIZ;
                        if (RoomInfoUtils.LIZJ()) {
                            return;
                        }
                        LIZ(roomId);
                        return;
                    }
                }
                if (i != 3) {
                    if (i != 5 || !z2) {
                        return;
                    }
                    int i2 = C1814330xCm.LIZ[((C1814430xCw) obj).LIZIZ.ordinal()];
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 != 4) {
                                return;
                            }
                            if (xrRoomInfo != null) {
                                roomRole = xrRoomInfo.LIZ;
                            }
                            if (roomRole == RoomRole.CALLER) {
                                XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb9b, ToastType.TYPE_END, null, 8);
                                return;
                            } else {
                                XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb92, ToastType.TYPE_END, null, 8);
                                return;
                            }
                        }
                        if (Intrinsics.areEqual(obj, "isInviteesRefuse")) {
                            return;
                        }
                        XrFeedShareSceneManager.a.getClass();
                        LIZLLL(roomId, XrFeedShareSceneManager.LJJI());
                        return;
                    }
                    if (xrRoomInfo != null) {
                        roomRole = xrRoomInfo.LIZ;
                    }
                    if (roomRole == RoomRole.CALLER) {
                        XrFeedShareSceneManager.a.getClass();
                        LIZJ(roomId, XrFeedShareSceneManager.LJJI());
                        return;
                    } else {
                        LIZ(roomId);
                        return;
                    }
                }
                if (Intrinsics.areEqual(obj, "isInviteesRefuse")) {
                    return;
                }
                XrFeedShareSceneManager.a.getClass();
                LIZLLL(roomId, XrFeedShareSceneManager.LJJI());
                return;
            }
            if (xrRoomInfo == null || (serverRoom = xrRoomInfo.LIZJ) == null || serverRoom.isGroup().booleanValue() || roomState == null) {
                return;
            }
            switch (C1814330xCm.LIZIZ[roomState.ordinal()]) {
                case 1:
                    if (xrRoomInfo != null) {
                        roomRole = xrRoomInfo.LIZ;
                    }
                    if (roomRole == RoomRole.CALLER) {
                        XrFeedShareSceneManager.a.getClass();
                        LIZJ(roomId, XrFeedShareSceneManager.LJJI());
                        break;
                    } else {
                        LIZ(roomId);
                        break;
                    }
                case 2:
                    if (xrRoomInfo != null) {
                        roomRole = xrRoomInfo.LIZ;
                    }
                    if (roomRole == RoomRole.CALLER) {
                        LIZIZ(roomId, false);
                        break;
                    }
                    break;
                case 3:
                    if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
                        XrFeedShareSceneManager.a.getClass();
                        LIZLLL(roomId, XrFeedShareSceneManager.LJJI());
                        break;
                    } else {
                        XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb91, ToastType.TYPE_END, null, 8);
                        break;
                    }
                case 4:
                    if (xrRoomInfo != null) {
                        roomRole = xrRoomInfo.LIZ;
                    }
                    if (roomRole == RoomRole.CALLER) {
                        LIZIZ(roomId, true);
                        break;
                    }
                    break;
                case 5:
                    if (z2) {
                        C1814430xCw c1814430xCw = (C1814430xCw) obj;
                        int i3 = C1814330xCm.LIZ[c1814430xCw.LIZIZ.ordinal()];
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 != 3) {
                                    if (i3 != 4) {
                                        if (i3 == 5) {
                                            if (xrRoomInfo != null) {
                                                roomRole = xrRoomInfo.LIZ;
                                            }
                                            if (roomRole == RoomRole.CALLER) {
                                                LIZIZ(roomId, true);
                                                break;
                                            }
                                        }
                                    } else {
                                        if (xrRoomInfo != null) {
                                            roomRole = xrRoomInfo.LIZ;
                                        }
                                        if (roomRole == RoomRole.CALLER) {
                                            XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb9b, ToastType.TYPE_END, null, 8);
                                            break;
                                        } else {
                                            XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb92, ToastType.TYPE_END, null, 8);
                                            break;
                                        }
                                    }
                                } else if (c1814430xCw.LIZ) {
                                    XrFeedShareSceneManager.a.getClass();
                                    LIZLLL(roomId, XrFeedShareSceneManager.LJJI());
                                    break;
                                } else {
                                    XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb91, ToastType.TYPE_END, null, 8);
                                    break;
                                }
                            } else {
                                if (xrRoomInfo != null) {
                                    roomRole = xrRoomInfo.LIZ;
                                }
                                if (roomRole == RoomRole.CALLER) {
                                    XrFeedShareSceneManager.a.getClass();
                                    LIZJ(roomId, XrFeedShareSceneManager.LJJI());
                                    break;
                                } else {
                                    LIZ(roomId);
                                    break;
                                }
                            }
                        } else {
                            if (xrRoomInfo != null) {
                                roomRole = xrRoomInfo.LIZ;
                            }
                            if (roomRole == RoomRole.CALLER) {
                                LIZIZ(roomId, false);
                                break;
                            } else {
                                XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb90, ToastType.TYPE_END, null, 8);
                                break;
                            }
                        }
                    }
                    break;
                case 6:
                    if (xrRoomInfo.LIZ == RoomRole.CALLER) {
                        if (!xrRoomInfo.LJI.getFlowerTaskModel().LJ() && !xrRoomInfo.LJI.isKefuCallV2()) {
                            XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb93, ToastType.TYPE_INSTANT, null, 8);
                            break;
                        }
                    } else {
                        XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb8d, ToastType.TYPE_INSTANT, null, 8);
                        break;
                    }
                    break;
                case 7:
                    if (xrRoomInfo != null) {
                        roomRole = xrRoomInfo.LIZ;
                    }
                    if (roomRole == RoomRole.CALLER) {
                        XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb9b, ToastType.TYPE_END, null, 8);
                        break;
                    } else {
                        XrToast.LIZLLL(XrToast.a, roomId, R.string.__res_0x7f11bb92, ToastType.TYPE_END, null, 8);
                        break;
                    }
            }
        }
    }
}
