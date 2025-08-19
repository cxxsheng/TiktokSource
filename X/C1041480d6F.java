package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041480d6F implements InterfaceC1043740d9t<Comment> {
    public final Comment LIZ;

    @Override // X.InterfaceC1043740d9t
    public final String key() {
        String cid = this.LIZ.getCid();
        if (cid == null) {
            String fakeId = this.LIZ.getFakeId();
            if (fakeId.length() <= 0) {
                return String.valueOf(this.LIZ.hashCode());
            }
            return fakeId;
        }
        return cid;
    }

    public C1041480d6F(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LIZ = comment;
    }

    @Override // X.InterfaceC1043740d9t
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final void LIZ(Comment target) {
        Intrinsics.checkNotNullParameter(target, "target");
        this.LIZ.setUserDigged(target.getUserDigged());
        this.LIZ.setUserBuried(target.getUserBuried());
        this.LIZ.setDiggCount(target.getDiggCount());
        this.LIZ.setLabelList(target.getLabelList());
    }
}
