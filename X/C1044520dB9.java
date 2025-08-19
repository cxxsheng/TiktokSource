package X;

import com.ss.android.ugc.aweme.comment.commentlist.listcontainer.commentlist.data.CommentChangeEvent;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dB9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1044520dB9 extends CommentChangeEvent {
    public final CommentResponse LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZIZ, Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1044520dB9) {
            return CheckNpe.checkEqual(((C1044520dB9) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$PublishSuccessComment:%s,%s,%s,%s", LIZLLL());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1044520dB9(CommentResponse response, boolean z, boolean z2, boolean z3) {
        super(null);
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZIZ = response;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
    }
}
