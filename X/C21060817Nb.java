package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Nb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21060817Nb {
    public static String LIZ() {
        int currentScene = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene();
        if (currentScene != 4) {
            if (currentScene != 5) {
                if (currentScene != 12) {
                    switch (currentScene) {
                        case 8:
                            return "video_live";
                        case 9:
                        case 10:
                            return "voice_live";
                        default:
                            return "";
                    }
                }
                return "video_live";
            }
            return "voice_live";
        }
        return "video_live";
    }

    public static void LIZJ(Map logMap) {
        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene();
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        logMap.put("live_type", LIZ());
    }

    public static void LIZIZ(Map logMap) {
        IRoom room;
        Integer numValueOf = Integer.valueOf(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene());
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (numValueOf != null) {
            if (numValueOf.intValue() == 5) {
                logMap.put("function_type", "radio");
                InterfaceC15980067j.LJJLIL.getClass();
                InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.getRoom()) != null && ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).ul0(room)) {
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
