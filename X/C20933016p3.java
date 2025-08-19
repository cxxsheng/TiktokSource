package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IMultiAnchorExtra;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.16p3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20933016p3 {
    public static final boolean LIZIZ(int i) {
        return i == 11 || i == 4 || i == 5 || i == 6;
    }

    public static final String LIZLLL() {
        IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
        if (currentUser != null) {
            return currentUser.getIdString();
        }
        return null;
    }

    public static final boolean LIZJ(IMultiAnchorExtra iMultiAnchorExtra) {
        if (iMultiAnchorExtra != null) {
            if (iMultiAnchorExtra.getMatchType() == 21 || iMultiAnchorExtra.getMatchType() == 20) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZ(ILinkerMessage iLinkerMessage) {
        ILinkerInviteContent invite;
        ILinkerInviteContent invite2;
        List<IAnchorLinkUserBridge> inviterUsers;
        List list;
        ILinkerInviteContent invite3 = null;
        if (iLinkerMessage != null) {
            invite3 = iLinkerMessage.getInvite();
        }
        if (invite3 == null || (invite = iLinkerMessage.getInvite()) == null || invite.getInviteSource() != 2 || (invite2 = iLinkerMessage.getInvite()) == null || (inviterUsers = invite2.getInviterUsers()) == null || (list = CollectionsKt___CollectionsKt.toList(inviterUsers)) == null || list.isEmpty()) {
            return false;
        }
        return true;
    }
}
