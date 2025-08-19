package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.06aG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1674106aG {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (C270180Abd.LIZ(linkMode, 4) || C270180Abd.LIZ(linkMode, 64)) {
            return false;
        }
        int iLJIILL = TalkRoomLogUtils.LJIILL();
        if (iLJIILL != 5 && iLJIILL != 8 && iLJIILL != 12 && iLJIILL != 16) {
            return false;
        }
        return true;
    }
}
