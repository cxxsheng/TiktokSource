package X;

import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;

/* renamed from: X.06bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1684106bs {
    public static boolean LIZ() {
        boolean z;
        InterfaceC1162204Zt<Integer> cleanMode;
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(0L, null);
        if (roomContextLIZ != null && (cleanMode = roomContextLIZ.getCleanMode()) != null && cleanMode.getValue().intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        boolean zCanHideMoreInMuitlCase = CleanScreenABUtils.canHideMoreInMuitlCase();
        if (z && zCanHideMoreInMuitlCase) {
            return true;
        }
        return false;
    }
}
