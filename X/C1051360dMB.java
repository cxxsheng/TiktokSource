package X;

import com.ss.android.ugc.aweme.comment.root.ICommentGroupData;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0dMB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051360dMB implements ICommentGroupData {
    public final String LIZ;
    public final Aweme LIZIZ;

    @Override // com.ss.android.ugc.aweme.comment.root.ICommentGroupData
    public final String getGroupId() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C1051360dMB(String str, Aweme aweme) {
        this.LIZ = str;
        this.LIZIZ = aweme;
    }
}
