package X;

import com.bytedance.android.live.revlink.impl.pk.feedview.utils.ILiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0Zys, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921590Zys {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(IRoom iRoom, boolean z) {
        if (z) {
            if (iRoom != null && iRoom.getLiveRoomMode() == ILiveRoomMode.ThirdParty.getValue()) {
                return true;
            }
            return false;
        }
        if (iRoom != null && iRoom.isThirdPartyFlex()) {
            return true;
        }
        return false;
    }
}
