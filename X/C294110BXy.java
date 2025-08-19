package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BXy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294110BXy {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(IRoom iRoom) {
        String str;
        Map<String, String> anchorABMap;
        if (iRoom != null && (anchorABMap = iRoom.getAnchorABMap()) != null) {
            str = anchorABMap.get("rank_room_user_score");
        } else {
            str = null;
        }
        boolean zLJ = C07P4.LJ(iRoom, null);
        if (str != null && str.length() > 0) {
            if (Intrinsics.areEqual(str, ProfileManager.VERSION) && !zLJ) {
                return true;
            }
            return false;
        }
        if (((Boolean) C0Q6W.LLJI.getValue(null, C0Q6W.LIZ[131])).booleanValue() && !zLJ) {
            return true;
        }
        return false;
    }
}
