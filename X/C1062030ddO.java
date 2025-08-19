package X;

import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ddO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1062030ddO implements ICommentGroupData {
    public final String LIZ;

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public final String getGroupId() {
        return this.LIZ;
    }

    public C1062030ddO(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        this.LIZ = groupId;
    }
}
