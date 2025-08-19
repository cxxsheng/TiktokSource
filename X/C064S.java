package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.064S, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064S {
    public static boolean LIZ(InterfaceC1540405tn containerAbility) {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        Room room = containerAbility.getRoom();
        LiveMode liveMode = containerAbility.getLiveMode();
        if (containerAbility.isPortrait()) {
            if (liveMode != LiveMode.THIRD_PARTY && liveMode != LiveMode.SCREEN_RECORD) {
                return false;
            }
        } else {
            if (room != null && room.isMediaRoom()) {
                return false;
            }
            if (liveMode != LiveMode.THIRD_PARTY && liveMode != LiveMode.SCREEN_RECORD) {
                if (room != null && (roomSpecificSceneTypeInfo = room.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isLandscapeVerticalRoom() == 1) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }
}
