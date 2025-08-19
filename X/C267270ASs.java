package X;

import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerInviteContent;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267270ASs {
    public static final String LIZIZ() {
        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        return currentUserIdStr;
    }

    public static final boolean LIZ(LinkerMessage linkerMessage) {
        LinkerInviteContent linkerInviteContent;
        List<IAnchorLinkUserBridge> inviterUsers;
        if (linkerMessage != null) {
            linkerInviteContent = linkerMessage.mInvite;
        } else {
            linkerInviteContent = null;
        }
        if (linkerInviteContent == null || linkerMessage.mInvite.getInviteSource() != 2 || (inviterUsers = linkerMessage.mInvite.getInviterUsers()) == null || inviterUsers.isEmpty()) {
            return false;
        }
        return true;
    }
}
