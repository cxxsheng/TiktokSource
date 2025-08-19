package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.0C3s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311730C3s {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ() {
        if (!((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().LJIIIZ(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr(), false) && !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkService().W(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr())) {
            return false;
        }
        return true;
    }
}
