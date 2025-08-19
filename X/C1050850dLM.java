package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dLM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050850dLM extends AbstractC1051800dMt {
    public final Comment LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    @Override // X.AbstractC1051800dMt
    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1051800dMt
    public final String LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC1051800dMt
    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1050850dLM(Comment data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = 307;
        String cid = data.getCid();
        this.LIZJ = cid == null ? "" : cid;
        this.LIZLLL = String.valueOf(data.getGroupId());
        data.getReplyCommentTotal();
    }
}
