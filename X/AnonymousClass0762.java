package X;

import com.bytedance.android.live.commonui.LiveSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0762, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0762 {
    public static final boolean LIZ(IRoom iRoom) {
        if (LiveSettingKeys.LIVE_MULTI_CAMERA_SERVICES.getValue().booleanValue() || iRoom == null || !iRoom.isMergeVSRoom()) {
            return true;
        }
        return false;
    }
}
