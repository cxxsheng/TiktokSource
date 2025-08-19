package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.comment.root.hotspot.HotSpotPageInputGroupData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ddL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062000ddL {
    public static final /* synthetic */ int LIZ = 0;

    public static CommentRoot LIZ(Comment comment, String groupId, String serviceId) {
        String string;
        GroupDataAccessor<HotSpotPageInputGroupData> groupDataAccessorCreateGroupDataAccessor;
        Long groupId2;
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(serviceId, "serviceId");
        if (Intrinsics.areEqual(serviceId, "101")) {
            if (comment == null || (groupId2 = comment.getGroupId()) == null || (string = groupId2.toString()) == null) {
                string = groupId;
            }
            HotSpotPageInputGroupData hotSpotPageInputGroupData = new HotSpotPageInputGroupData(string, "");
            CommentRoot commentRoot = new CommentRoot(groupId, serviceId);
            commentRoot.setGroupData(hotSpotPageInputGroupData);
            if (comment != null) {
                groupDataAccessorCreateGroupDataAccessor = new C1061970ddI<>(hotSpotPageInputGroupData, comment);
            } else {
                groupDataAccessorCreateGroupDataAccessor = hotSpotPageInputGroupData.createGroupDataAccessor();
            }
            commentRoot.setGroupDataAccessor(groupDataAccessorCreateGroupDataAccessor);
            return commentRoot;
        }
        C1062030ddO c1062030ddO = new C1062030ddO(groupId);
        CommentRoot commentRoot2 = new CommentRoot(c1062030ddO.LIZ, serviceId);
        commentRoot2.setGroupData(c1062030ddO);
        commentRoot2.setGroupDataAccessor(new C1061970ddI(c1062030ddO, comment));
        return commentRoot2;
    }
}
