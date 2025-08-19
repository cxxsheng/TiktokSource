package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTH, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BTH {
    public static final C0BTH LIZ = new C0BTH();

    @JvmStatic
    public static final int LIZ() {
        return ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
    }

    public static void LIZLLL(Map logMap) {
        IRoom value;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            logMap.put("live_type", C0C7G.LIZ(value.getStreamType()));
        }
    }

    public static void LJ(Map logMap) {
        IRoom value;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            logMap.put("live_type", C0C7G.LIZ(value.getStreamType()));
        }
    }

    @JvmStatic
    public static final void LJFF(Map<String, String> logMap) {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        List<Integer> list;
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null) {
            if (LinkMicPlayMode.haveDynamicLayoutPlayMode(list)) {
                logMap.put("seat_fit_status", "on");
            } else {
                logMap.put("seat_fit_status", "off");
            }
        }
    }

    public static void LIZIZ(Map logMap) {
        IRoom value;
        Integer numValueOf = Integer.valueOf(LIZ());
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (numValueOf != null) {
            if (numValueOf.intValue() == 5) {
                logMap.put("function_type", "radio");
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null && LinkMicPlayMode.isEqualOnVoice(value)) {
                    logMap.put("function_type", "party");
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 8) {
                logMap.put("function_type", "radio");
                return;
            }
            if (numValueOf.intValue() == 9) {
                logMap.put("function_type", "ktv");
                return;
            }
            if (numValueOf.intValue() == 10) {
                logMap.put("function_type", "watch");
            } else if (numValueOf.intValue() == 4) {
                logMap.put("function_type", "audience");
            } else {
                if (numValueOf.intValue() != 12) {
                    return;
                }
                logMap.put("function_type", "party");
            }
        }
    }

    public static void LIZJ(Map logMap) {
        IRoom value;
        Integer numValueOf = Integer.valueOf(LIZ());
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (numValueOf != null) {
            if (numValueOf.intValue() == 5) {
                logMap.put("function_type", "radio");
                InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                if (room != null && (value = room.getValue()) != null && LinkMicPlayMode.isEqualOnVoice(value)) {
                    logMap.put("function_type", "party");
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 8) {
                logMap.put("function_type", "radio");
                return;
            }
            if (numValueOf.intValue() == 9) {
                logMap.put("function_type", "ktv");
                return;
            }
            if (numValueOf.intValue() == 10) {
                logMap.put("function_type", "watch");
            } else if (numValueOf.intValue() == 4) {
                logMap.put("function_type", "audience");
            } else {
                if (numValueOf.intValue() != 12) {
                    return;
                }
                logMap.put("function_type", "party");
            }
        }
    }
}
