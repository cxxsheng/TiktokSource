package X;

import com.ss.android.ugc.aweme.comment.root.GroupDataAccessor;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0dd8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061870dd8 extends GroupDataAccessor<C1061580dcf> {
    public final /* synthetic */ C1061580dcf LIZIZ;

    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public final User getGroupAuthor() {
        return this.LIZIZ.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public final boolean isSelf() {
        return super.isSelf();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1061870dd8(C1061580dcf c1061580dcf) {
        super(c1061580dcf);
        this.LIZIZ = c1061580dcf;
    }

    @Override // com.ss.android.ugc.aweme.comment.root.GroupDataAccessor, com.ss.android.ugc.aweme.comment.root.IGroupDataAccessor
    public final long getCommentCount(long j) {
        return this.LIZIZ.LIZIZ;
    }
}
