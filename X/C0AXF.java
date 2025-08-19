package X;

import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;

/* renamed from: X.0AXF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AXF {
    public static final List<IAnchorLinkUser> LIZ(ILinkerInviteContent iLinkerInviteContent) {
        List<IAnchorLinkUserBridge> inviteeFollowUsers;
        if (iLinkerInviteContent != null && (inviteeFollowUsers = iLinkerInviteContent.getInviteeFollowUsers()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(inviteeFollowUsers, 10));
            Iterator<T> it = inviteeFollowUsers.iterator();
            while (it.hasNext()) {
                arrayList.add(((IAnchorLinkUserBridge) it.next()).castTo(IAnchorLinkUser.class));
            }
            return arrayList;
        }
        return null;
    }

    public static final List<IAnchorLinkUser> LIZIZ(ILinkerInviteContent iLinkerInviteContent) {
        List<IAnchorLinkUserBridge> inviterUsers = iLinkerInviteContent.getInviterUsers();
        if (inviterUsers != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(inviterUsers, 10));
            Iterator<T> it = inviterUsers.iterator();
            while (it.hasNext()) {
                arrayList.add(((IAnchorLinkUserBridge) it.next()).castTo(IAnchorLinkUser.class));
            }
            return arrayList;
        }
        return null;
    }
}
