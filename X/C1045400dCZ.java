package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dCZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1045400dCZ extends AbstractC1045070dC2 {
    public final List<String> LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommentChangeEvent$RemoveFoldComments:%s", this.LIZIZ);
    }

    public C1045400dCZ(List<String> foldCommentCidList) {
        Intrinsics.checkNotNullParameter(foldCommentCidList, "foldCommentCidList");
        this.LIZIZ = foldCommentCidList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1045400dCZ)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1045400dCZ) obj).LIZIZ}, new Object[]{this.LIZIZ});
    }
}
