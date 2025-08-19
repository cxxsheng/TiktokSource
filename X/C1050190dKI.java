package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dKI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1050190dKI extends C1060600db5 implements InterfaceC1050200dKJ {
    public final Comment LJFF;

    @Override // X.InterfaceC1050200dKJ
    public final Comment LIZIZ() {
        return this.LJFF;
    }

    public final int hashCode() {
        return this.LIZ + this.LJFF.hashCode();
    }

    public C1050190dKI(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.LJFF = comment;
        this.LIZ = 4;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !Intrinsics.areEqual(C1050190dKI.class, obj.getClass())) {
            return false;
        }
        C1050190dKI c1050190dKI = (C1050190dKI) obj;
        if (c1050190dKI.LIZ == this.LIZ && Intrinsics.areEqual(c1050190dKI.LJFF, this.LJFF)) {
            return true;
        }
        return false;
    }
}
