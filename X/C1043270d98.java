package X;

import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.commentlist.CommentListStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d98, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043270d98 {
    public final CommentListStatus LIZ;
    public CharSequence LIZIZ;
    public boolean LIZJ;
    public CommentRoot<?> LIZLLL;
    public String LJ;

    public C1043270d98() {
        this(0);
    }

    public final int hashCode() {
        int iHashCode;
        int i;
        int iHashCode2;
        int iHashCode3 = this.LIZ.hashCode() * 31;
        CharSequence charSequence = this.LIZIZ;
        int iHashCode4 = 0;
        if (charSequence != null) {
            iHashCode = charSequence.hashCode();
        } else {
            iHashCode = 0;
        }
        int i2 = (iHashCode3 + iHashCode) * 31 * 31;
        if (this.LIZJ) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i3 = (i2 + i) * 31;
        CommentRoot<?> commentRoot = this.LIZLLL;
        if (commentRoot != null) {
            iHashCode2 = commentRoot.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i4 = (i3 + iHashCode2) * 31;
        String str = this.LJ;
        if (str != null) {
            iHashCode4 = str.hashCode();
        }
        return i4 + iHashCode4;
    }

    public /* synthetic */ C1043270d98(int i) {
        this(CommentListStatus.IDLE);
    }

    public C1043270d98(CommentListStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1043270d98)) {
            return false;
        }
        C1043270d98 c1043270d98 = (C1043270d98) obj;
        if (this.LIZ != c1043270d98.LIZ || !Intrinsics.areEqual(this.LIZIZ, c1043270d98.LIZIZ)) {
            return false;
        }
        c1043270d98.getClass();
        if (!Intrinsics.areEqual((Object) null, (Object) null) || this.LIZJ != c1043270d98.LIZJ || !Intrinsics.areEqual(this.LIZLLL, c1043270d98.LIZLLL) || !Intrinsics.areEqual(this.LJ, c1043270d98.LJ)) {
            return false;
        }
        return true;
    }
}
